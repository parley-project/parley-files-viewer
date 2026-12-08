# Changelog

## parley-files-viewer 2.0.0 (unreleased)

### Changed (2026-12-08: Favorites are saved connections)

- **Go > Favorites lists the saved connections of fsh** (`~/.parley/fsh/connections`), alphabetical by name, so a favorite
  added here is `connect NAME` in fsh and a connection saved in fsh is in the menu. Adding a favorite asks for its name,
  and for a connection with a secret whether to keep it in the keychain or ask for it each time; a secret is never saved
  as a value.
- Each item shows its name and where it goes: the folder for one on this computer, otherwise the file system and its host
  (`mx1 \u2014 sftp mx1.example.com`), with the file system and folder in the tooltip.
- **A favorite that asks for its password** (saved with "ask each time") now asks in a password dialog; the viewer had
  no way to ask, so opening it failed with "this session has no way to ask".
- The favorites older versions kept in the preferences are moved into the folder the first time the menu is read, with
  names made from their folders, and cleared from the preferences once every one is written.

### Changed (2026-12-04: the application is named Parley Files, and the name is a setting)

- **The application shows the name `Parley Files`** (it was `Parley Files Viewer`) in the macOS application menu, the
  Help > About menu item and the About window, which also shows the name where it showed `parley-files-viewer`.
  Only the name people see changes: the Maven artifact, the repository and the launcher names stay `parley-files-viewer`.
- **The name is the setting `parley.files.viewer.appName`** (environment variable `PARLEY_FILES_VIEWER_APPNAME`,
  then the system property, then a properties file, then the default). parley-build's packaging reads the same
  environment variable to name the installers.

### Added (2026-12-01: the About window shows the commit and build time)

- **The About window has a line under the version with the commit the jar was built from and the time of the build**
  (for example `Build 28bd5da, built 2026-12-01T18:38:46Z`, `-dirty` after the commit when it had changes that were not
  committed). It comes from `BuildInfo` in parley-core and is left out when the jar has no build information.

### Changed (2026-11-27: a remote window's title names the host)

- **The title bar of a remote window starts with the host name** (for example `myhost /home/x`), so windows
  on different hosts can be told apart. A file system with no host (an archive, memory) shows its own title
  there instead. A window on this computer still shows just the path.

### Added (2026-11-21: a macOS application is shown as a file, not a folder)

- **A `.app` folder is an application, not a folder to browse**: in the table it shows as an `App` (with the
  application's own icon and no size), a double-click starts it as Finder does, and it is no longer a place to
  paste or drop files into (that would put them inside the bundle). **Show Package Contents** in its menu browses
  inside it; the tree still lists it as a folder, so that works as it did. Copy, Delete, Rename and Compress
  are as for any folder.
- **The registry says what is an application** (`IRegistry.isApplication`, new): on a Mac a name ending `.app` is
  asked about Launch Services, which has an answer only for a valid bundle, so a folder that is merely named
  `x.app` stays a folder. A name that doesn't end `.app` is never asked, the answers are kept (`AppBundles`),
  and only a folder on this computer can be one. Where the system has no such thing (Windows, Linux) nothing is
  an application and nothing changes.
- **Choosing a program (Open With > Other...)** accepts a `.app` only if it is a valid application (it took any
  folder with that name).

### Added (2026-11-21: the folder in the table refreshes when it changes, D90, D94)

- **A window shows the changes made to the folder in its table**: an entry added, removed or renamed (by
  anyone: another program, another NFS client) refreshes the table and the tree, with no need to choose Refresh.
  `FolderWatcher` watches the one folder shown, with its factory's own watch service (the operating system for local
  folders on Linux and Windows, the change attribute for NFS, a poll every 2 seconds for the others), tells the window
  once for a burst of changes, and a folder that can't be watched is just not watched. The system property
  `parley.files.viewer.watch=false` turns it off. Changes to the content of a file are not watched.
- **A refresh keeps the rows that were selected** in the table (it used to clear the selection).

### Changed (2026-11-16: Java 17, so passwords can be saved to the keychain)

- **The viewer needs Java 17** (was 11). The keychain provider (parley-credentials-keychain, which
  comes with fsh) is built for Java 17; on Java 11 it was left out, so New Remote Session's dialog
  had no "Save to keychain" box for an SFTP (or FTP, JDBC) password. Eclipse ran the viewer on
  Java 11 because the project was Java 11. The Parley libraries stay at Java 11.
- **New Remote Session starts with the last session that connected**: its kind of file system and
  settings (`LastConnectionSettings`, in the viewer's preferences under `connections`). The password
  comes back only as a credential reference, such as the `@keychain:parley/sftp/tony@host` that
  "Save to keychain" leaves in the field; a typed password is never written. Before, the form opened
  blank each time, and a keychain entry can't be picked from "From store..." (a keychain can't be
  listed), so a saved password couldn't be used again.

### Removed (2026-11-12: the JavaFX viewer)

- The JavaFX viewer (`us.bringardner.parley.files.viewer.fx`, started by `Launcher`) is no longer
  part of parley-files-viewer, with its tests, its stylesheet and its libraries (JavaFX, RichTextFX,
  fx-widgets, parley-files-fx). The viewer is the Swing one. The tag `javafx-final` is the last
  commit that has the JavaFX viewer, as it was. Entries below that speak of the JavaFX viewer
  describe it as it was then.

### Changed (2026-11-12: the native image's settings redone, To-Do 19.5)

- **Native image**: the recorded `reachability-metadata.json` no longer names the viewer's or
  Parley's classes and files, so a rename can't leave a stale name behind (it still named
  `us.bringardner.parley.core.ParleyLogger` and `us.bringardner.parley.files.Backup`).
  `mvn -Pnative package` lists them from the class path as the image is built
  (`tools/NativeMetadata.java`: every `us.bringardner` class with its members, a proxy for each JNA
  library interface, and the other files of their jars); the recorded file keeps what the JDK (AWT,
  Swing) and the other libraries need, and `tools/record-native-config.sh` takes Parley's part out
  after recording.
- **Native image on Linux**: the X11 entries are recorded (the file had Windows' only), and the image
  was built and run on Linux x86-64: browse, an FTP session, a terminal, Settings, About. macOS (Aqua,
  x86-64) is recorded too, 2026-11-12; its image is still to build and run.

### Faster over FTP (2026-11-04)

- **Remote folders are trusted for 30 seconds** (`RemoteCaching`): both viewers set parley-files-ftp's
  `parley.files.ftp.attributeCacheTtl` to `30s` unless it was given on the command line. Its own default (2 seconds)
  meant going back to a folder, or opening one shown a few seconds earlier, listed it again. Changes made in the viewer
  are seen at once; a change someone else makes shows up within 30 seconds, or at once with Refresh.
- **The JavaFX viewer's Refresh reads the folder from its file system again** before showing it (it showed what was
  already known). The Swing viewer's already did.
- With parley-files-ftp's listing changes, a folder costs two listings instead of one per entry plus one.

### Changed (2026-11-02: preference keys, To-Do 2.19)

- **The Swing and JavaFX viewers keep every preference in one place**, `/us/bringardner/parley/files/viewer`
  (`FileSourceViewer.PREFERENCES_NODE`, `preferences()`), so they share the start folder, hidden files and extensions
  shown, the recent files and the appearance. The JavaFX viewer's own node (`.../viewer/fx`) is no longer used.
- **One spelling and one separator for each key**: `StartLocation.<type id>` (was `StartLocation_<type id>`),
  `ShowHidden.<type id>`, `ShowExtensions.<type id>` (was `ShowExtention.<type id>` in the Swing viewer);
  `FileSourceViewer.PREF_SHOW_EXTENSIONS` (was `PREF_SHOW_EXTENTION`) and `preferenceKey(name, typeId)`. Values saved
  by 1.x under the old keys aren't carried over, and the JavaFX viewer no longer moves its older start folders.

## parley-files-viewer 1.1.0 (unreleased)

Needs parley-files-swing, parley-files-fx, swing-widgets, fx-widgets and fsh 1.1.0.

### Changed

- The JavaFX viewer (`us.bringardner.parley.files.viewer.fx`, started by `Launcher`) is part of this
  project, as the JavaFX IDE is part of fsh-ide. It was the separate parley-files-viewer-fx
  project; it now needs JavaFX 17 LTS and parley-files-fx 1.1.0.
- The JavaFX viewer looks like the Swing viewer: the gradient look in the theme and font chosen in
  Settings… (fx-widgets' SettingsDialog, shared with the Swing viewer), the Parley icon, and the
  standard menus. Connect to... is now File > New Remote Session..., Search... is Edit > Find...,
  and there are About, Settings…, Window and Quit; Quit asks while files are being copied.
- The JavaFX viewer has the Swing viewer's Open With... (the applications registered for a file,
  with their icons, or any other) and terminal (File > New Terminal, ⌥⌘T, and New Terminal Here:
  an fsh shell in a folder of any file system). The pom gains RichTextFX for the terminal.
- The Swing and JavaFX viewers have the same menus. The Swing viewer gains File > New Folder... (⇧⌘N,
  so New Remote Session... no longer has a shortcut), Open, Open With..., Edit, Edit With..., Print,
  Recent Files and Start Here Next Time, and Edit > Copy, Paste, Rename... and Delete; its file
  menu's items are named as the JavaFX viewer's (New Terminal Here, Rename..., New Folder...,
  Edit With...) and it has Find.... The JavaFX viewer gains Edit With..., Print and Set Start
  Directory..., New Folder... moves to File, and its file menu's Search... is Find....
- Edit With... works: it chose nothing before. Backup, which did what Copy does, is gone.
- In a text field, Edit > Copy, Paste and Delete act on the text, not the files.
- The Swing viewer's globe button, and its menu of Show Hidden Files and Show File Extensions, is
  gone: the View menu has them.
- Folders are in the theme's colors in both viewers (the theme's light color with its accent
  around), not the fixed yellow (Swing) and blue (JavaFX) ones; they change with the theme.
- Both viewers start in the same folder: Start Here Next Time and Set Start Directory... in either
  set it for both (the JavaFX viewer's own setting, if any, is moved over once).

- The menus follow the standard Parley layout (swing-widgets' `StandardMenus`), the same as
  fsh-ide: File (New Window ⌘N, New Remote Session… ⇧⌘N, New Terminal ⌥⌘T, Close ⌘W, Set Start
  Directory…), Edit (Find… ⌘F), View (Show Hidden Files, Show File Extensions, Refresh ⌘R),
  Window and Help. Appearance… is now Settings… (⌘,). Each window has its own menu bar, at the top
  of the screen on macOS, so the shortcuts work in the focused window.
- Options > Font is now Options > Appearance... (also the Preferences item on macOS): the font and a
  color scheme, from named schemes or any one color, with a preview. It is saved and comes back at
  the next start, and changes the open windows at once. The look and the settings are shared with
  the other Parley applications through swing-widgets.
- Themes: Gold (as before), Dark, Light and the color themes, or one made from any color, in
  Options > Appearance... The table, tree, selection, header and search window colors come from the
  theme, so a dark theme reads as well as a light one; selected rows use the theme's selection color.

### Fixed

- Rename in the Swing viewer moved the file to the folder the viewer started in (the name was
  taken as relative to the file system's current folder, not the file's): the file now stays in
  its own folder, as in the JavaFX viewer, and a name with a separator or one already taken is
  refused.
- Copying over an existing file no longer loses it when the copy fails or is canceled: the copy is
  written to a hidden name next to it (`.<name>.<hex>.copying`) and replaces it only once complete.

## parley-files-viewer 1.0.0 (2026-10-21)

First release under the Parley name. The viewer was `com.bringardner:bjl_file_system_viewer`
(BjlFileSystemViewer) in the Bringardner Java Library.

### Changed (needs a code change)

- Package: `us.bringardner.io.filesource.viewer` is now `us.bringardner.parley.files.viewer`.
- Built on the Parley modules parley-core, parley-io, parley-net, parley-files,
  parley-files-swing, parley-files-sftp and parley-files-jdbc, and on
  [swing-widgets](https://github.com/parley-project/swing-widgets). The gradient buttons,
  dialogs and fields that were the viewer's own `us.bringardner.swing` package now come from
  swing-widgets.

### Changed (no code change needed)

- The window and Dock icons are the Parley app icon with a folder badge, from
  [parley-brand](https://github.com/parley-project/parley-brand), in every size from 16 to 512 px.
- The viewer is an example application built on Parley, not part of the library, so it is no longer
  listed in parley-bom.
- "Open terminal" uses [fsh](https://github.com/parley-project/parley-fsh).
- On macOS the applications that can open a file come from Launch Services through JNA, so there
  is no native library to build or to put on `java.library.path`.

### Requirements

- Java 11 or later, like the other Parley modules.
