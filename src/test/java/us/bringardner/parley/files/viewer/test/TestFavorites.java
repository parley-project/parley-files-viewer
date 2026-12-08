/**
 * Copyright Tony Bringardner 1998, 2026 <a href="http://bringardner.com/tony">Tony Bringardner</a>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package us.bringardner.parley.files.viewer.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
import java.util.UUID;
import java.util.prefs.Preferences;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import us.bringardner.parley.files.FileSource;
import us.bringardner.parley.files.FileSourceFactory;
import us.bringardner.parley.files.browse.RecentFile;
import us.bringardner.parley.files.browse.SavedConnections;
import us.bringardner.parley.files.browse.SavedConnections.Asker;
import us.bringardner.parley.files.browse.SavedConnections.SaveRefused;
import us.bringardner.parley.files.browse.SavedConnections.SecretChoice;
import us.bringardner.parley.files.viewer.Favorites;
import us.bringardner.parley.files.viewer.Favorites.Favorite;

/**
 * The Favorites list: add, remove, order, the names, that fsh's saved connections are in it, and
 * that favorites kept in preferences by older versions are moved.
 */
public class TestFavorites {

	@TempDir
	File tmp;

	private Preferences prefs;
	private File connections;
	private Favorites favorites;

	/** Answers yes to everything, and keeps secrets in the keychain. */
	private static final Asker YES = new Asker() {
		public boolean canAsk() {
			return true;
		}
		public SecretChoice askSecret(String setting) {
			return SecretChoice.PROMPT;
		}
		public boolean confirm(String question) {
			return true;
		}
	};

	@BeforeEach
	public void setUp() throws Exception {
		// a node of its own, removed afterwards so nothing is left in the user's preferences
		prefs = Preferences.userRoot().node("us/bringardner/parley/files/viewer/test/favorites-" + UUID.randomUUID());
		connections = new File(tmp, "connections");
		favorites = newFavorites();
	}

	private Favorites newFavorites() throws Exception {
		return new Favorites(prefs, new SavedConnections(FileSourceFactory.fileProxyFactory.createFileSource(connections.getAbsolutePath())));
	}

	@AfterEach
	public void tearDown() throws Exception {
		prefs.removeNode();
		prefs.flush();
	}

	private FileSource folder(String name) throws Exception {
		File f = new File(tmp, name);
		assertTrue(f.mkdirs() || f.isDirectory());
		return FileSourceFactory.fileProxyFactory.createFileSource(f.getAbsolutePath());
	}

	@Test
	public void theListIsAlphabeticalByName() throws Exception {
		FileSource a = folder("a");
		FileSource b = folder("b");
		assertTrue(favorites.list().isEmpty());
		favorites.add("beta", b, YES);
		favorites.add("Alpha", a, YES);
		List<Favorite> list = favorites.list();
		assertEquals(2, list.size());
		assertEquals("Alpha", list.get(0).getName());
		assertEquals(a.getCanonicalPath(), list.get(0).getEntry().getPath());
		assertEquals("beta", list.get(1).getName());
		assertTrue(favorites.contains(a));
		assertTrue(favorites.contains(b));
		assertFalse(favorites.contains(folder("c")));
	}

	@Test
	public void aFavoriteIsAConnectionFshCanUse() throws Exception {
		FileSource a = folder("a");
		favorites.add("docs", a, YES);
		File file = new File(connections, "docs.properties");
		assertTrue(file.isFile());
		String text = Files.readString(file.toPath());
		assertTrue(text.contains(SavedConnections.FACTORY_KEY + "="), text);
		assertTrue(text.contains(SavedConnections.PATH_KEY + "=/docs"), text);
		assertTrue(text.contains(SavedConnections.FOLDER_KEY + "="), text);
		assertEquals(a.getCanonicalPath(), favorites.list().get(0).getEntry().getPath());
	}

	@Test
	public void theFolderOfAFavoriteIsNotWhereFshMountsIt() throws Exception {
		assertTrue(connections.mkdirs());
		Files.writeString(new File(connections, "mx1.properties").toPath(),
				SavedConnections.FACTORY_KEY + "=sftp\n" + SavedConnections.PATH_KEY + "=/mx1\nhost=mx1\n");
		Files.writeString(new File(connections, "docs.properties").toPath(),
				SavedConnections.FACTORY_KEY + "=sftp\n" + SavedConnections.PATH_KEY + "=/docs\n" + SavedConnections.FOLDER_KEY + "=/home/me/docs\nhost=mx1\n");
		for(Favorite f : favorites.list()) {
			assertEquals(f.getName().equals("mx1") ? "" : "/home/me/docs", f.getEntry().getPath(), f.getName());
		}
	}

	@Test
	public void aConnectionSavedInFshIsAFavorite() throws Exception {
		assertTrue(connections.mkdirs());
		Files.writeString(new File(connections, "prod.properties").toPath(),
				SavedConnections.FACTORY_KEY + "=sftp\n" + SavedConnections.PATH_KEY + "=/srv\nhost=h1\npassword=@keychain:parley/prod\n");
		List<Favorite> list = favorites.list();
		assertEquals(1, list.size());
		assertEquals("prod", list.get(0).getName());
		RecentFile e = list.get(0).getEntry();
		assertEquals("sftp", e.getId());
		assertEquals("", e.getPath(), "fsh's path is where it mounts, so the folder the file system starts in is shown");
		assertEquals("h1", e.getProperties().getProperty("host"));
		assertTrue(e.getMissingSecrets().isEmpty(), "a reference is not asked for");
	}

	@Test
	public void theLabelSaysWhereAFavoriteGoes() throws Exception {
		FileSource a = folder("a");
		favorites.add("docs", a, YES);
		assertTrue(connections.isDirectory() || connections.mkdirs());
		Files.writeString(new File(connections, "mx1.properties").toPath(),
				SavedConnections.FACTORY_KEY + "=sftp\n" + SavedConnections.PATH_KEY + "=/mx1\nhost=mx1.example.com\n");
		Files.writeString(new File(connections, "bare.properties").toPath(),
				SavedConnections.FACTORY_KEY + "=sftp\n" + SavedConnections.PATH_KEY + "=/bare\n");
		for(Favorite f : favorites.list()) {
			switch( f.getName() ) {
			case "docs":
				assertEquals("docs \u2014 " + a.getCanonicalPath(), f.getLabel());
				break;
			case "mx1":
				assertEquals("mx1 \u2014 sftp mx1.example.com", f.getLabel());
				assertEquals("sftp (mx1.example.com)", f.getDescription());
				break;
			default:
				assertEquals("bare \u2014 sftp", f.getLabel());
			}
		}
	}

	@Test
	public void removeTakesOnlyThatFolder() throws Exception {
		FileSource a = folder("a");
		FileSource b = folder("b");
		favorites.add("a", a, YES);
		favorites.add("b", b, YES);
		favorites.remove(a);
		assertFalse(favorites.contains(a));
		assertTrue(favorites.contains(b));
		assertEquals(1, favorites.list().size());
		// removing what isn't there changes nothing
		favorites.remove(a);
		assertEquals(1, favorites.list().size());
		favorites.remove(favorites.list().get(0));
		assertTrue(favorites.list().isEmpty());
	}

	@Test
	public void theListIsKeptForTheNextRun() throws Exception {
		FileSource a = folder("a");
		favorites.add("a", a, YES);
		Favorites next = newFavorites();
		assertTrue(next.contains(a));
		assertEquals(1, next.list().size());
	}

	@Test
	public void aNameIsSuggestedFromTheFolderAndNeverClashes() throws Exception {
		FileSource docs = folder("my docs");
		assertEquals("my-docs", favorites.suggestName(docs));
		favorites.add("my-docs", docs, YES);
		assertEquals("my-docs-2", favorites.suggestName(docs));
		// a name that is a file system's id would be taken for the file system
		assertEquals("memory-2", favorites.suggestName(folder("memory")));
	}

	@Test
	public void aBadNameIsRefused() throws Exception {
		assertThrows(java.io.IOException.class, () -> favorites.add("a/b", folder("a"), YES));
		assertTrue(favorites.list().isEmpty());
	}

	@Test
	public void aNameThatIsTakenIsReplacedOnlyWhenAsked() throws Exception {
		favorites.add("x", folder("a"), YES);
		Asker no = new Asker() {
			public boolean canAsk() {
				return true;
			}
			public SecretChoice askSecret(String setting) {
				return null;
			}
			public boolean confirm(String question) {
				return false;
			}
		};
		assertThrows(SaveRefused.class, () -> favorites.add("x", folder("b"), no));
		assertTrue(favorites.contains(folder("a")));
		assertFalse(favorites.contains(folder("b")));
	}

	@Test
	public void favoritesKeptInPreferencesAreMovedOnce() throws Exception {
		FileSource a = folder("a");
		FileSource b = folder("b");
		Preferences old = prefs.node(Favorites_NODE);
		old.put("f0", new RecentFile(b).toString());
		old.put("f1", "not an entry");
		old.put("f2", new RecentFile(a).toString());
		old.put("f3", "sftp|host=h1,password|/srv");
		old.flush();

		List<Favorite> list = favorites.list();
		assertEquals(3, list.size(), "the entry that can't be read is dropped");
		assertTrue(favorites.contains(a));
		assertTrue(favorites.contains(b));
		Favorite remote = null;
		for(Favorite f : list) {
			if( "sftp".equals(f.getEntry().getId())) {
				remote = f;
			}
		}
		assertNotNull(remote);
		assertEquals("srv", remote.getName());
		assertEquals("@prompt:", remote.getEntry().getProperties().getProperty("password"), "a secret that was asked for is still asked for");
		assertEquals(0, old.keys().length, "the old list is cleared once every one is written");

		// and it is not done again
		favorites.remove(a);
		assertEquals(2, newFavorites().list().size());
	}

	@Test
	public void nothingIsMovedTwice() throws Exception {
		FileSource a = folder("a");
		favorites.add("mine", a, YES);
		Preferences old = prefs.node(Favorites_NODE);
		old.put("f0", new RecentFile(a).toString());
		old.flush();
		assertEquals(1, favorites.list().size(), "already there under another name");
		assertNull(old.get("f0", null));
	}

	private static final String Favorites_NODE = "Favorites";
}
