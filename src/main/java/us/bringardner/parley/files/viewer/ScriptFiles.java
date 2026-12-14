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

import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import us.bringardner.parley.brand.ParleyBrand;
import us.bringardner.parley.files.FileSource;
import us.bringardner.parley.files.FileSourceFactory;
import us.bringardner.parley.files.fileproxy.FileProxy;
import us.bringardner.parley.files.fileproxy.FileProxyFactory;
import us.bringardner.parley.files.viewer.IRegistry.RegData;

/**
 * Files that look like shell scripts, and the two Parley programs offered for them: fsh, to run
 * one (Open With...), and Fsh Studio, to edit one (Edit With...).
 * <p>
 * A file looks like a script by its name (.fsh, .sh, .bash, .zsh, .ksh) or, for a file on this
 * computer, by a first line that starts #! and names a shell.
 */
public final class ScriptFiles {

	private static final Set<String> EXTENSIONS = Set.of(".fsh", ".sh", ".bash", ".zsh", ".ksh");
	private static final Set<String> SHELLS = Set.of("sh", "bash", "zsh", "ksh", "dash", "fsh");
	/** How much of a file is read to see its first line. */
	private static final int FIRST_LINE_BYTES = 256;

	private ScriptFiles() {
	}

	/** @return true if a file name ends as a shell script's does */
	public static boolean isScriptName(String name) {
		String lower = name == null ? "" : name.toLowerCase(Locale.ROOT);
		for(String ext : EXTENSIONS) {
			if( lower.endsWith(ext) ) {
				return true;
			}
		}
		return false;
	}

	/**
	 * @param line a file's first line
	 * @return true if it is a #! line that names a shell, directly (#!/bin/bash) or through env
	 *         (#!/usr/bin/env bash)
	 */
	public static boolean isShellShebang(String line) {
		String program = shebangProgram(line);
		return program != null && SHELLS.contains(program);
	}

	/** @return true if the line is a #! line for fsh itself (#!/usr/local/bin/fsh, #!/usr/bin/env fsh) */
	public static boolean isFshShebang(String line) {
		return "fsh".equals(shebangProgram(line));
	}

	/** @return the program a #! line starts, looking through env, or null if it isn't a #! line */
	private static String shebangProgram(String line) {
		if( line == null || !line.startsWith("#!") ) {
			return null;
		}
		String[] words = line.substring(2).trim().split("\\s+");
		if( words.length == 0 || words[0].isEmpty() ) {
			return null;
		}
		String program = baseName(words[0]);
		if( program.equals("env") ) {
			// env's own options (-S, -i, NAME=value) come before the program
			for(int idx = 1; idx < words.length; idx++) {
				if( !words[idx].startsWith("-") && words[idx].indexOf('=') < 0 ) {
					program = baseName(words[idx]);
					break;
				}
			}
		}
		return program;
	}

	private static String baseName(String path) {
		return path.substring(path.lastIndexOf('/') + 1);
	}

	/**
	 * @return true if the file looks like a shell script: by its name, or (only for a file on this
	 *         computer, so nothing is downloaded) by its first line
	 */
	public static boolean looksLikeScript(FileSource file) {
		if( file == null ) {
			return false;
		}
		if( isScriptName(file.getName()) ) {
			return true;
		}
		return isShellShebang(firstLine(file));
	}

	/**
	 * @return true if the file is an fsh script: its name ends .fsh, or (for a file on this
	 *         computer) its first line is a #! line for fsh. Other shell scripts are not: they
	 *         may be written for bash.
	 */
	public static boolean isFshScript(FileSource file) {
		if( file == null ) {
			return false;
		}
		if( file.getName().toLowerCase(Locale.ROOT).endsWith(".fsh") ) {
			return true;
		}
		return isFshShebang(firstLine(file));
	}

	/** @return the first line of a file on this computer, or null (not a local file, not a file, or unreadable) */
	private static String firstLine(FileSource file) {
		if( !(file instanceof FileProxy) ) {
			return null;
		}
		try {
			if( !file.isFile() ) {
				return null;
			}
			try (InputStream in = file.getInputStream()) {
				byte[] buf = in.readNBytes(FIRST_LINE_BYTES);
				String text = new String(buf, StandardCharsets.ISO_8859_1);
				int end = text.indexOf('\n');
				return (end < 0 ? text : text.substring(0, end)).trim();
			}
		} catch (IOException e) {
			return null;
		}
	}

	/**
	 * Finds a program the launcher added (parley add NAME makes a command of that name): on the
	 * PATH, else where the launcher's installer puts its commands (a program started from the
	 * desktop often has no /usr/local/bin on its PATH).
	 *
	 * @param program the program's name, such as fshstudio
	 * @return the command's full path, or null if it isn't installed
	 */
	public static String findProgram(String program) {
		return findProgram(program, System.getenv("PATH"), System.getProperty("user.home"));
	}

	public static String findProgram(String program, String path, String home) {
		// these are programs on this computer: its file system, FileProxy
		FileSourceFactory local = FileProxyFactory.fileProxyFactory;
		List<String> dirs = new ArrayList<>();
		if( path != null ) {
			for(String dir : path.split(java.util.regex.Pattern.quote(String.valueOf(local.getPathSeparatorChar())))) {
				if( !dir.isEmpty() ) {
					dirs.add(dir);
				}
			}
		}
		dirs.add("/usr/local/bin");
		dirs.add("/opt/homebrew/bin");
		if( home != null ) {
			try {
				dirs.add(local.createFileSource(home).getChild(".local/bin").getAbsolutePath());
			} catch (IOException e) {
				// (no home folder to look in)
			}
		}
		boolean windows = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows");
		String[] names = windows ? new String[] {program + ".cmd", program + ".exe", program + ".bat"} : new String[] {program};
		for(String dir : dirs) {
			for(String name : names) {
				try {
					FileSource f = local.createFileSource(dir).getChild(name);
					if( f.isFile() && f.canExecute() ) {
						return f.getAbsolutePath();
					}
				} catch (IOException | RuntimeException e) {
					// (a folder on the path that can't be read has no program)
				}
			}
		}
		return null;
	}

	/** A program that starts nothing outside Parley: no icon and no command of its own. */
	private abstract static class ParleyApp extends RegData {
		ParleyApp(String name, String id) {
			super(name, id);
		}

		@Override
		public List<Icon> getIcons() throws IOException {
			return new ArrayList<>();
		}

		/** The Parley icon with the terminal badge, as these programs' own windows have it. */
		@Override
		public Icon getIcon(int width, int height) throws IOException {
			Image image = ParleyBrand.icon(Math.max(width, height), "terminal");
			return new ImageIcon(image.getScaledInstance(width, height, Image.SCALE_SMOOTH));
		}
	}

	/** fsh, offered by Open With... for a script: runs it in a terminal window (a file on this computer). */
	public static final class FshApp extends ParleyApp {
		public FshApp() {
			super("fsh", "parley:fsh");
		}

		@Override
		public String getCommand() {
			return "fsh";
		}
	}

	/** The name the launcher knows Fsh Studio by (parley add fshstudio), unless it was added under another. */
	public static final String STUDIO = "fshstudio";
	/** Fsh Studio's artifact, which names its app file whatever the command is called. */
	private static final String STUDIO_ARTIFACT = "parley-fsh-studio";

	/**
	 * Finds Fsh Studio's command. The launcher keeps each program it added as an app file
	 * (PREFIX/apps/NAME.properties, which names the artifact) with a command of that name, so the
	 * app file of Fsh Studio's artifact gives the command's name even if the program was added under
	 * another; without the launcher's files, the usual name.
	 *
	 * @return the command's full path, or null if Fsh Studio isn't added
	 */
	public static String findStudio() {
		String path = System.getenv("PATH");
		String home = System.getProperty("user.home");
		String parley = findProgram("parley", path, home);
		String added = null;
		if( parley != null ) {
			try {
				FileSourceFactory local = FileProxyFactory.fileProxyFactory;
				FileSource prefix = local.createFileSource(parley).getCanonicalFile().getParentFile().getParentFile();
				added = programNamed(STUDIO_ARTIFACT, prefix.getChild("apps"));
				// (the commands the launcher makes are in its own bin folder too)
				path = (path == null ? "" : path + local.getPathSeparatorChar()) + prefix.getChild("bin").getAbsolutePath();
			} catch (IOException | RuntimeException e) {
				// (not an installation we can read: the usual names, on the usual paths)
			}
		}
		// the name it was added under, else the catalog's name, else the artifact's (what an older
		// launcher, which doesn't know the catalog's name, makes it)
		for(String name : new String[] {added, STUDIO, STUDIO_ARTIFACT}) {
			String found = name == null ? null : findProgram(name, path, home);
			if( found != null ) {
				return found;
			}
		}
		return null;
	}

	/**
	 * @param artifact an artifact's id, such as parley-fsh-studio
	 * @param apps the launcher's folder of app files (NAME.properties, holding artifact=group:artifact:version)
	 * @return the name of the program added for that artifact, or null
	 */
	public static String programNamed(String artifact, FileSource apps) {
		try {
			if( !apps.isDirectory() ) {
				return null;
			}
			FileSource[] files = apps.listFiles();
			for(FileSource file : files == null ? new FileSource[0] : files) {
				String fileName = file.getName();
				if( !fileName.endsWith(".properties") ) {
					continue;
				}
				Properties props = new Properties();
				try (InputStream in = file.getInputStream()) {
					props.load(in);
				}
				for(String part : props.getProperty("artifact", "").trim().split(":")) {
					if( part.equals(artifact) ) {
						return fileName.substring(0, fileName.length() - ".properties".length());
					}
				}
			}
		} catch (IOException e) {
			// (an app file that can't be read: no program)
		}
		return null;
	}

	/** Fsh Studio, offered by Edit With... for a script: its own command, which opens the script. */
	public static final class StudioApp extends ParleyApp {
		private final String command;

		/** @param command the fshstudio command's path (see {@link ScriptFiles#findProgram(String)}) */
		public StudioApp(String command) {
			super("Fsh Studio", "parley:" + STUDIO);
			this.command = command;
		}

		@Override
		public String getCommand() {
			return command;
		}

		@Override
		public List<String> getCommandLine(String file) {
			List<String> ret = new ArrayList<>();
			ret.add(command);
			ret.add(file);
			return ret;
		}
	}

	/** A path as one word of an fsh command line: in single quotes. */
	public static String shellQuote(String text) {
		return "'" + text.replace("'", "'\\''") + "'";
	}
}
