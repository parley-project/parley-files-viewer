/**
 * <PRE>
 * 
 * Copyright Tony Bringarder 1998, 2025 <A href="http://bringardner.com/tony">Tony Bringardner</A>
 * 
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *       <A href="http://www.apache.org/licenses/LICENSE-2.0">http://www.apache.org/licenses/LICENSE-2.0</A>
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 *  </PRE>
 *   
 *   
 *	@author Tony Bringardner   
 *
 *
 * ~version~V000.00.01-V000.00.00-
 */
package us.bringardner.parley.files.viewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.TreeSet;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

import us.bringardner.parley.files.FileSource;
import us.bringardner.parley.files.browse.RecentFile;
import us.bringardner.parley.files.browse.SavedConnections;
import us.bringardner.parley.files.browse.SavedConnections.Asker;
import us.bringardner.parley.files.browse.SavedConnections.Saved;
import us.bringardner.parley.files.credentials.CredentialRef;

/**
 * The folders the user keeps as favorites: the saved connections in the folder fsh's
 * {@code connect -save} uses (see {@link SavedConnections}), listed alphabetically by name. A
 * favorite added here can be connected in fsh with {@code connect NAME}, and one saved in fsh is
 * in Go &gt; Favorites.
 * <p>
 * A favorite keeps its file system's connection settings so a remote favorite can be opened
 * again, and never saves a secret value: a secret is saved as a keychain reference or as
 * {@code @prompt:}, which asks for it when the favorite is opened.
 * <p>
 * Favorites kept by older versions in java.util.prefs are moved into the folder the first time
 * the list is read, and removed from the preferences once every one is written.
 */
public class Favorites {

	/** The preferences node, under the one given, that held the list before the shared folder. */
	static final String NODE = "Favorites";

	private final Preferences node;
	private final SavedConnections store;
	private boolean migrated;

	/** A favorite: its name and how to open it. */
	public static final class Favorite {
		private final String name;
		private final RecentFile entry;

		Favorite(String name, RecentFile entry) {
			this.name = name;
			this.entry = entry;
		}

		/** @return the name it is saved under (and is listed by) */
		public String getName() {
			return name;
		}

		/**
		 * @return what a menu shows: the name, then where it goes: the folder for one on this computer,
		 *         otherwise the file system and its host (when its settings have one)
		 */
		public String getLabel() {
			if( entry.isLocal() ) {
				return name + " \u2014 " + entry.getPath();
			}
			String host = entry.getProperties().getProperty("host", "").trim();
			return name + " \u2014 " + entry.getId() + (host.isEmpty() ? "" : " " + host);
		}

		/** @return the longer form for a tooltip: the file system and folder, with the host if it has one */
		public String getDescription() {
			String host = entry.getProperties().getProperty("host", "").trim();
			// (no folder: the one the file system starts in)
			return (entry.getPath().isEmpty() ? entry.getId() : entry.getLabel()) + (host.isEmpty() || entry.isLocal() ? "" : " (" + host + ")");
		}

		/** @return what a menu opens */
		public RecentFile getEntry() {
			return entry;
		}
	}

	/**
	 * @param legacy where older versions kept the list (a child of this node); read once, to move it
	 * @param store  the folder of saved connections
	 */
	public Favorites(Preferences legacy, SavedConnections store) {
		this.node = legacy.node(NODE);
		this.store = store;
	}

	/** @return the folder of saved connections */
	public SavedConnections getStore() {
		return store;
	}

	/** @return the favorites, alphabetical by name. A saved connection that can't be read is left out. */
	public synchronized List<Favorite> list() {
		migrate();
		List<Favorite> ret = new ArrayList<>();
		try {
			for(Saved s : store.list()) {
				ret.add(new Favorite(s.name, entryOf(s)));
			}
		} catch (IOException e) {
			// the folder can't be read: no favorites
		}
		return ret;
	}

	private static RecentFile entryOf(Saved s) {
		// (fsh's path is where it mounts the file system, not a folder of it: without a folder, the folder
		// the file system starts in, such as a user's home on a server)
		return RecentFile.of(s.factory, s.settings, s.folder == null ? "" : s.folder);
	}

	/** @return the favorite for the folder, or null if it isn't one */
	public Favorite find(FileSource dir) throws IOException {
		String key = keyOf(new RecentFile(dir));
		for(Favorite f : list()) {
			if( keyOf(f.entry).equals(key)) {
				return f;
			}
		}
		return null;
	}

	/** @return true if the folder is a favorite */
	public boolean contains(FileSource dir) throws IOException {
		return find(dir) != null;
	}

	/**
	 * A name for a folder that isn't a favorite's yet: its last name (or its file system's id for
	 * a root), cleaned to what a saved connection's name may hold, with a number if it is taken.
	 */
	public String suggestName(FileSource dir) throws IOException {
		RecentFile entry = new RecentFile(dir);
		return uniqueName(entry.getPath(), entry.getId());
	}

	private String uniqueName(String path, String id) throws IOException {
		String last = path == null ? "" : path;
		while( last.endsWith("/") || last.endsWith("\\") ) {
			last = last.substring(0, last.length()-1);
		}
		int cut = Math.max(last.lastIndexOf('/'), last.lastIndexOf('\\'));
		last = last.substring(cut+1).replaceAll("[^A-Za-z0-9_.-]", "-").replaceAll("^[-.]+", "");
		if( last.isEmpty() ) {
			last = id == null || id.isBlank() ? "favorite" : id;
		}
		String name = last;
		for(int n = 2; SavedConnections.checkName(name) != null || store.exists(name); n++) {
			name = last+"-"+n;
		}
		return name;
	}

	/**
	 * Adds a folder as a favorite.
	 *
	 * @param name  the name to save it under (see {@link SavedConnections#checkName})
	 * @param asker asked what to do with a secret the connection holds, and whether to replace a name
	 * @throws SavedConnections.SaveRefused if the person gave up or it was refused; nothing is saved
	 */
	public synchronized void add(String name, FileSource dir, Asker asker) throws IOException {
		String problem = SavedConnections.checkName(name);
		if( problem != null ) {
			throw new IOException(problem);
		}
		// (fsh mounts it at /NAME, as the folder is a place inside the file system)
		store.save(name, dir, "/"+name, dir.getCanonicalPath(), null, "A favorite saved by the files viewer: connect "+name, asker);
	}

	/** Removes a favorite. */
	public synchronized void remove(Favorite favorite) throws IOException {
		store.remove(favorite.name);
	}

	/** Removes a folder from the favorites, if it is one. */
	public synchronized void remove(FileSource dir) throws IOException {
		Favorite f = find(dir);
		if( f != null ) {
			remove(f);
		}
	}

	/**
	 * What makes two entries the same favorite: the file system, the path and the settings that
	 * aren't secrets (the same path on two servers is two favorites).
	 */
	private static String keyOf(RecentFile entry) {
		StringBuilder buf = new StringBuilder(entry.getId()).append('|').append(entry.getPath());
		Properties p = entry.getProperties();
		for(String name : new TreeSet<>(p.stringPropertyNames())) {
			if( !entry.isSecret(name)) {
				buf.append('|').append(name).append('=').append(p.getProperty(name));
			}
		}
		return buf.toString();
	}

	/**
	 * Moves the favorites older versions kept in java.util.prefs into the folder, once. The old
	 * entries are cleared only after each is written (or is already there), so a failure loses
	 * nothing and the next read tries again.
	 */
	private void migrate() {
		if( migrated ) {
			return;
		}
		try {
			List<RecentFile> old = new ArrayList<>();
			for(int idx = 0; ; idx++) {
				String line = node.get("f"+idx, null);
				if( line == null ) {
					break;
				}
				try {
					old.add(new RecentFile(line));
				} catch (IllegalArgumentException e) {
					// not an entry: dropped
				}
			}
			if( old.isEmpty() ) {
				migrated = true;
				return;
			}
			List<String> have = new ArrayList<>();
			for(Saved s : store.list()) {
				have.add(keyOf(entryOf(s)));
			}
			for(RecentFile entry : old) {
				if( have.contains(keyOf(entry))) {
					continue;
				}
				Properties settings = new Properties();
				Properties all = entry.getProperties();
				for(String k : all.stringPropertyNames()) {
					// (a reference was saved as it is; a secret value never was)
					if( !entry.isSecret(k) || CredentialRef.isReference(all.getProperty(k))) {
						settings.setProperty(k, all.getProperty(k));
					}
				}
				for(String k : entry.getMissingSecrets()) {
					settings.setProperty(k, "@prompt:");
				}
				String name = uniqueName(entry.getPath(), entry.getId());
				store.write(name, entry.getId(), settings, "/"+name, entry.getPath(), "A favorite moved from the files viewer's old list");
				have.add(keyOf(entry));
			}
			node.clear();
			node.flush();
			migrated = true;
		} catch (IOException | BackingStoreException e) {
			// tried again the next time the list is read
		}
	}
}
