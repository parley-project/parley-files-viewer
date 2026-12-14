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
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import us.bringardner.parley.files.FileSource;
import us.bringardner.parley.files.FileSourceFactory;
import us.bringardner.parley.files.viewer.ScriptFiles;

/**
 * Which files look like shell scripts, where a launcher program is found, and what Fsh Studio is
 * started with.
 */
public class TestScriptFiles {

	@TempDir
	File tmp;

	private static FileSource local(File f) throws Exception {
		return FileSourceFactory.fileProxyFactory.createFileSource(f.getAbsolutePath());
	}

	private FileSource local(String name, String text) throws Exception {
		File f = new File(tmp, name);
		Files.write(f.toPath(), text.getBytes(StandardCharsets.UTF_8));
		return FileSourceFactory.fileProxyFactory.createFileSource(f.getAbsolutePath());
	}

	@Test
	public void namesOfScripts() {
		assertTrue(ScriptFiles.isScriptName("build.fsh"));
		assertTrue(ScriptFiles.isScriptName("run.sh"));
		assertTrue(ScriptFiles.isScriptName("Setup.BASH"));
		assertTrue(ScriptFiles.isScriptName("x.zsh"));
		assertFalse(ScriptFiles.isScriptName("notes.txt"));
		assertFalse(ScriptFiles.isScriptName("sh"));
		assertFalse(ScriptFiles.isScriptName(null));
	}

	@Test
	public void shebangLines() {
		assertTrue(ScriptFiles.isShellShebang("#!/bin/sh"));
		assertTrue(ScriptFiles.isShellShebang("#!/usr/bin/env bash"));
		assertTrue(ScriptFiles.isShellShebang("#! /bin/bash -e"));
		assertTrue(ScriptFiles.isShellShebang("#!/usr/bin/env -S fsh -x"));
		assertTrue(ScriptFiles.isShellShebang("#!/usr/local/bin/fsh"));
		assertFalse(ScriptFiles.isShellShebang("#!/usr/bin/python3"));
		assertFalse(ScriptFiles.isShellShebang("#!/usr/bin/env python"));
		assertFalse(ScriptFiles.isShellShebang("echo hi"));
		assertFalse(ScriptFiles.isShellShebang("#!"));
		assertFalse(ScriptFiles.isShellShebang(null));
	}

	@Test
	public void aLocalFileIsReadForItsFirstLine() throws Exception {
		assertTrue(ScriptFiles.looksLikeScript(local("deploy", "#!/bin/bash\necho hi\n")));
		assertTrue(ScriptFiles.looksLikeScript(local("job", "#!/usr/bin/env sh\r\necho hi\r\n")));
		assertFalse(ScriptFiles.looksLikeScript(local("tool.py", "#!/usr/bin/python3\nprint(1)\n")));
		assertFalse(ScriptFiles.looksLikeScript(local("readme", "echo not a script\n")));
		assertTrue(ScriptFiles.looksLikeScript(local("plain.fsh", "no first line needed")));
		assertFalse(ScriptFiles.looksLikeScript(null));
	}

	@Test
	public void onlyFshScriptsAreRunAndEditedByDefault() throws Exception {
		assertTrue(ScriptFiles.isFshShebang("#!/usr/local/bin/fsh"));
		assertTrue(ScriptFiles.isFshShebang("#!/usr/bin/env fsh"));
		assertFalse(ScriptFiles.isFshShebang("#!/bin/bash"));
		assertFalse(ScriptFiles.isFshShebang("echo fsh"));
		assertTrue(ScriptFiles.isFshScript(local("tool.fsh", "echo hi\n")));
		assertTrue(ScriptFiles.isFshScript(local("runme", "#!/usr/bin/env fsh\necho hi\n")));
		// a shell script for another shell keeps the system's defaults
		assertFalse(ScriptFiles.isFshScript(local("legacy.sh", "#!/bin/bash\necho hi\n")));
		assertFalse(ScriptFiles.isFshScript(local("other", "#!/bin/bash\n")));
		assertFalse(ScriptFiles.isFshScript(null));
	}

	@Test
	public void theProgramsHaveTheParleyIcon() throws Exception {
		assertNotNull(new ScriptFiles.FshApp().getIcon(16, 16));
		assertEquals(16, new ScriptFiles.StudioApp("/usr/local/bin/parley-fsh-studio").getIcon(16, 16).getIconWidth());
	}

	@Test
	public void aFolderIsNotAScript() throws Exception {
		File dir = new File(tmp, "dir");
		assertTrue(dir.mkdirs());
		assertFalse(ScriptFiles.looksLikeScript(FileSourceFactory.fileProxyFactory.createFileSource(dir.getAbsolutePath())));
	}

	@Test
	public void quotingAPath() {
		assertEquals("'/a b/c.fsh'", ScriptFiles.shellQuote("/a b/c.fsh"));
		assertEquals("'it'\\''s'", ScriptFiles.shellQuote("it's"));
	}

	@Test
	public void studioIsStartedByItsOwnCommand() {
		List<String> command = new ScriptFiles.StudioApp("/usr/local/bin/fshstudio").getCommandLine("/work/a b.fsh");
		assertEquals(List.of("/usr/local/bin/fshstudio", "/work/a b.fsh"), command);
	}

	@Test
	public void aProgramAddedUnderAnotherNameIsFoundByItsArtifact() throws Exception {
		File apps = new File(tmp, "apps");
		assertTrue(apps.mkdirs());
		Files.write(new File(apps, "fsh.properties").toPath(), "artifact=us.bringardner:parley-fsh:2.0.0\n".getBytes(StandardCharsets.UTF_8));
		assertNull(ScriptFiles.programNamed("parley-fsh-studio", local(apps)));
		Files.write(new File(apps, "fshide.properties").toPath(), "# runs\nartifact=us.bringardner:parley-fsh-studio:2.0.0-SNAPSHOT\n".getBytes(StandardCharsets.UTF_8));
		assertEquals("fshide", ScriptFiles.programNamed("parley-fsh-studio", local(apps)));
		assertNull(ScriptFiles.programNamed("parley-fsh-studio", local(new File(tmp, "no-apps"))));
	}

	@Test
	public void aProgramIsFoundOnThePath() throws Exception {
		if( System.getProperty("os.name", "").toLowerCase().startsWith("windows") ) {
			return;
		}
		File bin = new File(tmp, "bin");
		assertTrue(bin.mkdirs());
		File studio = new File(bin, "fshstudio");
		Files.write(studio.toPath(), "#!/bin/sh\n".getBytes(StandardCharsets.UTF_8));
		assertTrue(studio.setExecutable(true));
		assertEquals(studio.getAbsolutePath(), ScriptFiles.findProgram("fshstudio", bin.getAbsolutePath(), tmp.getAbsolutePath()));
		// a command that isn't there isn't found (a machine with one in /usr/local/bin has a real one)
		assertFalse(ScriptFiles.findProgram("no-such-parley-program", bin.getAbsolutePath(), tmp.getAbsolutePath()) != null);
	}
}
