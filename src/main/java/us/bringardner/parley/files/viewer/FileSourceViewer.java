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
 * ~version~000000-V000.01.51-V000.01.50-V000.01.48-V000.01.47-V000.01.46-V000.01.45-V000.01.44-V000.01.42-V000.01.41-V000.01.39-V000.01.38-V000.01.37-V000.01.36-V000.01.35-V000.01.34-V000.01.32-V000.01.31-V000.01.30-V000.01.29-V000.01.28-V000.01.27-V000.01.26-V000.01.25-V000.01.24-V000.01.23-V000.01.22-V000.01.21_5-V000.01.21_4-V000.01.21_3-V000.01.21_2-V000.01.21_1-V000.01.21-V000.01.20-V000.01.18-V000.01.17-V000.01.16-V000.01.15-V000.01.14-V000.01.13-V000.01.12-V000.01.11-V000.01.10-V000.01.09-V000.01.07-V000.01.06-V000.01.05-V000.01.04-V000.00.01-V000.00.00-
 */
package us.bringardner.parley.files.viewer;

import us.bringardner.swing.gradient.Theme;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.HeadlessException;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Taskbar;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.desktop.OpenFilesEvent;
import java.awt.desktop.OpenFilesHandler;
import java.awt.desktop.OpenURIEvent;
import java.awt.desktop.OpenURIHandler;
import java.awt.desktop.PrintFilesEvent;
import java.awt.desktop.PrintFilesHandler;
import java.awt.desktop.QuitStrategy;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragSource;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetAdapter;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

import javax.net.ssl.TrustManager;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import us.bringardner.swing.menu.StandardMenus;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.ProgressMonitor;
import javax.swing.RowSorter.SortKey;
import javax.swing.SortOrder;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.TableColumnModelEvent;
import javax.swing.event.TableColumnModelListener;
import javax.swing.event.TreeExpansionEvent;
import javax.swing.event.TreeExpansionListener;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.event.TreeWillExpandListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.ExpandVetoException;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import us.bringardner.parley.brand.ParleyBrand;
import us.bringardner.parley.core.SecureBaseObject;
import us.bringardner.parley.files.FileSource;
import us.bringardner.parley.files.FileSourceCopy;
import us.bringardner.parley.files.swing.FileSourceChooserDialog;
import us.bringardner.parley.files.browse.RecentFile;
import us.bringardner.parley.files.browse.SavedConnections;
import us.bringardner.parley.files.swing.RecentFileMenu;
import us.bringardner.parley.files.swing.FactoryPropertiesDialog;
import us.bringardner.parley.files.FileSourceFactory;
import us.bringardner.parley.files.swing.FileSourceTransferable;
import us.bringardner.parley.files.fileproxy.FileProxy;
import us.bringardner.parley.files.fileproxy.FileProxyFactory;
import us.bringardner.parley.files.memory.MemoryFileSourceFactory;
import us.bringardner.parley.files.viewer.IRegistry.CommandType;
import us.bringardner.parley.files.viewer.IRegistry.RegData;
import us.bringardner.parley.net.client.DynamicTrustManager;
import us.bringardner.parley.net.client.VisualCertificateValidator;
import us.bringardner.fsh.Console;

import us.bringardner.swing.gradient.GradientColors;
import us.bringardner.swing.gradient.GradientLook;
import us.bringardner.swing.dialog.MessageDialog;
import us.bringardner.swing.dialog.MessageDialog.Response;
import us.bringardner.swing.dialog.SettingsDialog;



public class FileSourceViewer extends FileSourceViewerBase implements ClipboardOwner {

	/**
	 * Where the viewer keeps its preferences: the start
	 * folder, hidden files and extensions shown for each kind of file system, the recent files,
	 * and the appearance.
	 * @since 2.0.0
	 */
	public static final String PREFERENCES_NODE = "/us/bringardner/parley/files/viewer";

	private static Preferences pref = Preferences.userRoot().node(PREFERENCES_NODE);

	/** The viewers' preferences ({@link #PREFERENCES_NODE}) */
	public static Preferences preferences() {
		return pref;
	}

	/** {@code ShowHidden.<type id>}: hidden files shown for this kind of file system */
	public static final String PREF_SHOW_HIDDEN = "ShowHidden";
	/** A file from another machine larger than this many MB is asked about before it is downloaded; 0 never asks. */
	public static final String PREF_LARGE_FILE_MB = "LargeFileMb";
	public static final int DEFAULT_LARGE_FILE_MB = 50;
	/** {@code ShowExtensions.<type id>}: extensions shown for this kind of file system (was ShowExtention) */
	public static final String PREF_SHOW_EXTENSIONS = "ShowExtensions";
	/** {@code StartLocation.<type id>}: the folder the viewer starts in, for this kind of file system (was StartLocation_) */
	public static final String PREF_START_LOCATION = "StartLocation";

	/** A preference of one kind of file system: {@code <name>.<type id>} */
	public static String preferenceKey(String name, String typeId) {
		return name + "." + typeId;
	}

	public static final String ICON_LOCATION = "/us/bringardner/parley/files/viewer/icons";
	// the same colors the swing-widgets gradient widgets use
	public static final Color TRANSPARENT   = GradientColors.TRANSPARENT;





	private static Map<Integer,FileSourceViewer> runningViewers = new HashMap<>();
	private static Map<Integer,FileSourceFactory> sessions = new HashMap<Integer,FileSourceFactory>();
	private static Map<FileSourceFactory,Integer> sessionMap = new HashMap<FileSourceFactory,Integer>();

	private static int currentId = 0;
	private static File tmpdir;

	private boolean showHidden = false;
	private boolean showExtention=true;
	private Set<TreePath> expandedSet = new HashSet<>();
	// set some reasonable defaults
	private int columnWidths[] = {40, 409, 277, 54, 105};

	public DefaultTreeModel model;

	private boolean inSetTableModel=false;



	static class ActionContext {
		List<FileSource> files;
		Component source;

		public ActionContext(Component comp, List<FileSource> list) {
			source = comp;
			files = list;
		}

	}

	static class CustomTableHeaderRenderer extends DefaultTableCellRenderer  implements TableCellRenderer{
		private static final long serialVersionUID = 1L;
		final private Icon ascIcon   = UIManager.getIcon("Table.ascendingSortIcon");
		final private Icon descIcon = UIManager.getIcon("Table.descendingSortIcon");
		TableCellRenderer iTableCellRenderer = null;

		public CustomTableHeaderRenderer(TableCellRenderer tableCellRenderer)
		{
			iTableCellRenderer = tableCellRenderer;
		}           


		public Component getTableCellRendererComponent(JTable table,  Object value, boolean isSelected, boolean hasFocus, int row,  int column) {
			JLabel label = (JLabel) iTableCellRenderer.getTableCellRendererComponent( table,   value,  isSelected, hasFocus,  row,   column) ;
			List<? extends SortKey> sortKeys = table.getRowSorter().getSortKeys();
			label.setIcon(null);
			for (SortKey sortKey : sortKeys) {
				if (sortKey.getColumn() == table.convertColumnIndexToModel(column)){
					SortOrder o = sortKey.getSortOrder();
					label.setIcon(o == SortOrder.ASCENDING ? ascIcon : descIcon);
					break;
				}
			}
			System.out.println("return label");
			return label;
		}
	}

	FileSourceTreeNode searchNode(FileSourceTreeNode root, String searchText) {
		if (root.getUserObject().toString().equals(searchText)) {
			return root;
		}
		for (int i = 0; i < root.getChildCount(); i++) {
			FileSourceTreeNode foundNode = searchNode((FileSourceTreeNode) root.getChildAt(i), searchText);
			if (foundNode != null) {
				return foundNode;
			}
		}
		return null;
	}

	private static int nodeId =0;
	private static synchronized int nextNodId() {
		return ++nodeId;
	}

	class FileSourceTreeNode extends DefaultMutableTreeNode {
		private static final long serialVersionUID = 1L;

		FileSource dir;
		String shortName;
		String displayName;
		int id = nextNodId();
		/**
		 * Whether the folder can be opened (isReadable), worked out once, when
		 * the node is made (in the background, by the workers that list the
		 * tree). The tree's renderer used to ask on every paint, for every node
		 * shown: for a remote folder, round trips to the server on the event
		 * thread.
		 */
		final boolean readable;


		public FileSourceTreeNode(FileSource dir) {
			super(dir, true);
			this.dir = dir;
			this.readable = isReadable(dir);
			shortName = displayName = dir.getName();
			int idx = shortName.lastIndexOf(".");
			if( idx > 0 ) {
				shortName = shortName.substring(0,idx);
			}
			try {
				FileSource link = dir.getLinkedTo();
				if( link != null ) {
					// once: for a remote file each canonical path is a request per element of the path
					String target = " -> "+link.getCanonicalPath();
					displayName += target;
					shortName += target;
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			//displayName+=id;
		}

		@Override
		public boolean equals(Object obj) {			
			return toString().equals(obj.toString());
		}

		@Override
		public String toString() {				
			return showExtention?displayName:shortName;
		}


		/**
		 * The default implementation will not load children.  This is only used to find a node in the tree 
		 * @return the children after loaded if needed
		 */
		public Vector<TreeNode> getChildren() {
			if( children == null) {
				try {
					addAll(childNodes(this));
				} catch (IOException e) {
					showError("", e);
				}
			}
			return children;
		}

		/** Whether the children have been loaded (getChildren() loads them). */
		boolean childrenLoaded() {
			return children != null;
		}

		/** Adds nodes made by childNodes(), if the children haven't been loaded meanwhile. Event thread. */
		void addAll(List<FileSourceTreeNode> nodes) {
			if( children == null ) {
				for(FileSourceTreeNode n : nodes) {
					add(n);
				}
			}
		}

		@Override
		public boolean isLeaf() {
			//  Only directories are in the tree and none are leafs 
			return false;
		}

		private boolean isTraversable() {
			boolean ret = false;
			if( dir != null ) {
				try {
					if((ret=dir.canRead()) ) {
						FileSource link = dir.getLinkedTo();
						if( link != null) {
							ret = !FileTableCellRenderer.loops(dir, link);
						}
					}
				} catch (IOException e) {
				}
			}
			return ret;
		}


		public FileSource getDir() {
			return dir;
		}

		/**
		 * The paths of the folders under this node now, or null if it has never been listed (it is
		 * listed when it is opened). Event thread.
		 */
		List<String> loadedChildPaths() {
			if( children == null ) {
				return null;
			}
			List<String> ret = new ArrayList<>();
			for(Object kid : children) {
				if( kid instanceof FileSourceTreeNode ) {
					ret.add(((FileSourceTreeNode) kid).dir.getAbsolutePath());
				}
			}
			return ret;
		}

		/**
		 * The folders in this one now (hidden ones only when they are shown), sorted as the tree
		 * sorts them. Lists the folder: not on the event thread.
		 */
		List<FileSource> listFolders() throws IOException {
			dir.refresh();
			List<FileSource> ret = new ArrayList<>();
			FileSource[] kids = dir.listFiles();
			if( kids != null ) {
				for(FileSource f : kids) {
					if( f.isDirectory() && (showHidden || !(f.isHidden() || f.getName().startsWith("."))) ) {
						ret.add(f);
					}
				}
			}
			ret.sort((a, b)->a.getName().compareToIgnoreCase(b.getName()));
			return ret;
		}

		/**
		 * Makes this node's children the folders given, in their order: a folder still here keeps
		 * its node (and what is loaded and open under it), a new one gets its node from added, and
		 * a node whose folder is gone is dropped. Event thread; the caller tells the tree's model.
		 */
		void setFolders(List<FileSource> folders, Map<String, FileSourceTreeNode> added) {
			Map<String, FileSourceTreeNode> old = new HashMap<>();
			if( children != null ) {
				for(Object kid : children) {
					if( kid instanceof FileSourceTreeNode ) {
						FileSourceTreeNode n = (FileSourceTreeNode) kid;
						old.put(n.dir.getAbsolutePath(), n);
					}
				}
			}
			removeAllChildren();
			for(FileSource f : folders) {
				String key = f.getAbsolutePath();
				FileSourceTreeNode n = old.containsKey(key) ? old.get(key) : added.get(key);
				if( n != null ) {
					add(n);
				}
			}
		}
	}

	public class RootFileSourceTreeLoadingWorking extends SwingWorker<Object, Object> {
		private final FileSourceTreeNode wait;
		private List<FileSourceTreeNode> children= new ArrayList<>();
		private FileSource root1;
		/** The table's rows, read from the same listing in the background. */
		private List<FileTableModel.Row> tableRows;
		private Component pane;


		RootFileSourceTreeLoadingWorking() throws IOException {
			wait = new FileSourceTreeNode(factory.createFileSource("Loading ..."));
			DefaultTreeModel model = new DefaultTreeModel(wait);
			getTree().setModel(model);	

			pane = getFrame().getGlassPane();
			pane.setVisible(true);

			pane.setCursor( Cursor.getPredefinedCursor( Cursor.WAIT_CURSOR ) );
			pane.setVisible( true );

		}

		@Override
		protected Object doInBackground() throws Exception {
			try {

				FileSource[] dirs = factory.listRoots();

				root1 = dirs.length==1? dirs[0]:new RootFile(factory);
				if( !root1.canRead()) {
					root1 =  factory.getCurrentDirectory();
				}
				FileSource [] kids =  root1.listFiles();
				tableRows = FileTableModel.load(root1, kids, showHidden);
				if( kids !=null ) {
					Arrays.sort(kids, new Comparator<FileSource>() {
						@Override
						public int compare(FileSource o1, FileSource o2) {
							return o1.getName().compareToIgnoreCase(o2.getName());
						}
					});
					for(FileSource file : kids) {
						if( file.isDirectory()) {
							boolean hide = file.isHidden() || file.getName().startsWith(".");

							if( showHidden || !hide) {
								children.add(new FileSourceTreeNode(file));
							}

						}
					}
				}
			} catch (Exception e) {
				System.out.println("e="+e);
			}
			FileSourceTreeNode rootNode = new FileSourceTreeNode(root1);

			for(FileSourceTreeNode node : children) {
				rootNode.add(node);
			}
			model = new DefaultTreeModel(rootNode);
			return root1;
		}



		@Override
		protected void done() {
			JTree tree = getTree();
			tree.setModel(model);
			TreePath path = new TreePath(model.getRoot());			
			tree.setSelectionPath(path);				
			if( tableRows != null ) {
				setTableModel(new FileTableModel(root1, tableRows, showHidden, showExtention));
			} else {
				setTableModel(root1);
			}
			setStatus(root1);
			pane.setVisible(false);

			String prefId = preferenceKey(PREF_START_LOCATION, factory.getTypeId());			
			String tmp = startAt != null ? startAt.getAbsolutePath() : pref.get(prefId, null);
			if( tmp == null ) {
				if (factory instanceof FileProxyFactory) {
					tmp = System.getProperty("user.home");					
				}
			}

			if( tmp != null ) {
				try {
					FileSource tmpDir = factory.createFileSource(tmp);
					if( tmpDir.exists()) {
						final FileSource homeDir = tmpDir;
						SwingUtilities.invokeLater(()->{
							try {
								// (the window's own start folder: the factory may be shared, and library code
								// never changes the state of a factory it didn't create, To-Do 18.6/18.7)
								startFolder = homeDir;
								findInTree(homeDir, tree::setSelectionPath);
								// Recent Files: the folder a window starts in
								if( recentFiles != null ) {
									recentFiles.addRecent(homeDir);
								}
							} catch (IOException e) {
								showError("Error setting home directory", e);
							}
						});
					}
				}catch (Exception e) {
					// Ignore 
				}
			}

		}
	}

	public class FileSourceTreeLoadingWorking extends SwingWorker<Object, Object> {
		private final FileSourceTreeNode parent;
		List<FileSourceTreeNode> children;
		private TreePath path;
		private JTree tree;
		private Component pane;
		private ProgressMonitor progress;
		/** The table's rows, read from the same listing in the background. */
		private List<FileTableModel.Row> tableRows;

		// Called in AWT Event Thread
		FileSourceTreeLoadingWorking( FileSourceTreeNode lastNode, TreePath path, JTree tree) {
			this.parent = lastNode;
			this.path = path;
			this.tree = tree;

			pane = getFrame().getGlassPane();
			pane.setCursor( Cursor.getPredefinedCursor( Cursor.WAIT_CURSOR ) );
			pane.setVisible( true );
		}

		// called in it's own thread, contains long taking action
		protected Object doInBackground() throws Exception {

			children = new ArrayList<FileSourceTreeNode>();

			try {
				// progress is never created, and ProgressMonitorProgress rejects a null monitor
				FileSource[] kids = parent.dir.listFiles();
				// the table shows the same folder: its rows come from this listing, not another one
				tableRows = FileTableModel.load(parent.dir, kids, showHidden);
				// Create nodes here but do NOT insert into tree model now
				for (FileSource f : kids) {
					if(f.isDirectory()) {
						boolean hide = f.isHidden() || f.getName().startsWith(".");
						boolean show = showHidden;

						if( show || !hide ) {
							FileSourceTreeNode k = new FileSourceTreeNode(f);
							children.add(k);	
						}
					}
				}    
				Collections.sort(children, new Comparator<FileSourceTreeNode>() {

					public int compare(FileSourceTreeNode arg0, FileSourceTreeNode arg1) {
						return arg0.getDir().getName().compareToIgnoreCase(arg1.getDir().getName());
					}
				});
			} catch ( Exception exp ) {
				showError("Loading " + parent.dir, exp);
				return exp;
			}

			return children;
		}

		// Called in AWT Event Thread, may change tree model
		public void done() {

			parent.removeAllChildren();

			for(FileSourceTreeNode node : children) {
				parent.add(node);
			}
			((DefaultTreeModel)tree.getModel()).nodeStructureChanged(parent);
			tree.expandPath(path);
			tree.setSelectionPath(path);
			tree.scrollPathToVisible(path);				
			if( tableRows != null ) {
				setTableModel(new FileTableModel(parent.dir, tableRows, showHidden, showExtention));
			} else {
				setTableModel(parent.dir);
			}

			pane.setVisible( false );
		}




	}

	/**
	 * I can't get Java 9 to compile so I borrowed 
	 * this from ListSelectionModel.
	 * 
	 * @param model
	 * @return
	 */
	public int[] getSelectedIndices(ListSelectionModel model) {
		int iMin = model.getMinSelectionIndex();
		int iMax = model.getMaxSelectionIndex();

		if ((iMin < 0) || (iMax < 0)) {
			return new int[0];
		}

		int[] rvTmp = new int[1+ (iMax - iMin)];
		int n = 0;
		for(int i = iMin; i <= iMax; i++) {
			if (model.isSelectedIndex(i)) {
				rvTmp[n++] = i;
			}
		}
		int[] rv = new int[n];
		System.arraycopy(rvTmp, 0, rv, 0, n);
		return rv;
	}

	/** Counts the models given to the table, so a load that finishes after a newer one is dropped. Event thread only. */
	private int tableGeneration;

	/**
	 * Shows 'dir' in the table. The folder is listed, and its files' details
	 * read, in the background: for a remote folder that's a round trip to the
	 * server or more per file, and it used to be done here, on the event
	 * thread. Until it's done the table is empty, with 'dir' as its folder.
	 */
	public void setTableModel(FileSource dir) {
		setTableModel(new FileTableModel(dir, Collections.emptyList(), showHidden, showExtention));
		loadTable(dir, false);
	}

	/**
	 * Reads the table's folder again, refreshed, in the background (after a
	 * change, or for new row heights); the rows shown stay until it's done.
	 * It used to be read on the event thread (FileTableModel.resetIFile).
	 */
	void reloadTable() {
		// before a folder is opened the table has no FileTableModel yet
		if( getTable().getModel() instanceof FileTableModel ) {
			loadTable(((FileTableModel) getTable().getModel()).getDir(), true);
		}
	}

	/** Loads 'dir' into the table in the background, unless another folder is shown first. Event thread. */
	private void loadTable(FileSource dir, boolean refreshFirst) {
		final int generation = tableGeneration;
		final boolean hidden = showHidden;
		final boolean extention = showExtention;
		new SwingWorker<List<FileTableModel.Row>, Object>() {
			@Override
			protected List<FileTableModel.Row> doInBackground() throws Exception {
				if( refreshFirst ) {
					dir.refresh();
				}
				return FileTableModel.load(dir, null, hidden);
			}

			@Override
			protected void done() {
				if( generation != tableGeneration ) {
					return;   // another folder has been shown since
				}
				try {
					setTableModel(new FileTableModel(dir, get(), hidden, extention));
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				} catch (java.util.concurrent.ExecutionException e) {
					e.getCause().printStackTrace();   // as before: the folder shows no files
				}
			}
		}.execute();
	}

	/** Tells this window that the folder of its table changed; it is shown again. */
	private final FolderWatcher watcher = new FolderWatcher(this::watchedFolderChanged, SwingUtilities::invokeLater);

	/** The folder in the table changed (entries added, removed or renamed, by anyone): show it as it is now. Event thread. */
	private void watchedFolderChanged(FileSource folder) {
		if( getTable().getModel() instanceof FileTableModel && ((FileTableModel) getTable().getModel()).getDir().equals(folder) ) {
			forceRefresh();
		}
	}

	/** The paths of the rows selected in the table, as long as it shows 'dir'; null when it shows another folder. */
	private List<String> selectedPaths(JTable table, FileSource dir) {
		if( !(table.getModel() instanceof FileTableModel) ) {
			return null;
		}
		FileTableModel old = (FileTableModel) table.getModel();
		if( !dir.equals(old.getDir()) ) {
			return null;
		}
		List<String> ret = new ArrayList<>();
		for (int row : table.getSelectedRows()) {
			int index = table.convertRowIndexToModel(row);
			if( index >= 0 && index < old.getRowCount() ) {
				ret.add(old.getFile(index).getAbsolutePath());
			}
		}
		return ret;
	}

	/** Selects the rows of a new model that hold the files that were selected. */
	private static void reselect(JTable table, FileTableModel model, List<String> paths) {
		if( paths == null || paths.isEmpty() ) {
			return;
		}
		for (int i = 0; i < model.getRowCount(); i++) {
			if( paths.contains(model.getFile(i).getAbsolutePath()) ) {
				int view = table.convertRowIndexToView(i);
				if( view >= 0 ) {
					table.addRowSelectionInterval(view, view);
				}
			}
		}
	}

	/** Gives the table a model whose rows are already read. Event thread. */
	public void setTableModel(FileTableModel model) {
		tableGeneration++;
		JTable table = getTable();
		// the same folder shown again (a refresh, a change): what was selected stays selected
		List<String> selected = selectedPaths(table, model.getDir());
		table.setModel(model);
		watcher.watch(model.getDir());
		if( columnWidths!=null ) {
			inSetTableModel = true;
			TableColumnModel cm = table.getColumnModel();
			int [] tmp = columnWidths;
			columnWidths = null;
			for (int idx = 0; idx < tmp.length; idx++) {
				cm.getColumn(idx).setPreferredWidth(tmp[idx]);
			}
			columnWidths = tmp;
			inSetTableModel = false;
			table.updateUI();
		}
		reselect(table, model, selected);
	}

	/**
	 * Copies file (a folder with everything in it) into dir under its own name and adds
	 * it to the tree. Nothing happens if the file doesn't exist or is already directly in
	 * dir; a folder can't be copied into itself or one of its own subfolders (BJL-24:
	 * the check used to be !dir.isChildOfMine(file), which skipped anything anywhere
	 * below dir and let a folder be copied into itself, which never ends).
	 */
	public void copyToCurrentDir(FileSource dir, FileSource file) throws IOException {
		if( file.isDirectory() && file.exists() && file.isChildOfMine(dir)) {
			showError("Can't copy "+file.getName()+" into itself ("+dir+")", null);
			return;
		}
		if( file.exists() && !isDirectlyIn(dir, file)) {

			FileSource newFile = dir.getChild(file.getName());
			if( file.isDirectory()) {

				if(! newFile.mkdirs()) {
					showError("Can't create directory "+newFile.getCanonicalPath(), null);
				} else {
					DefaultTreeModel model = (DefaultTreeModel)getTree().getModel();
					FileSourceTreeNode parent = searchNode((FileSourceTreeNode)model.getRoot(), dir.toString());
					parent.add(new FileSourceTreeNode(newFile));
					FileSource[] kids = file.listFiles();
					if( kids != null ) {
						for(FileSource f : kids) {
							copyToCurrentDir(newFile, f);
						}
						model.nodeStructureChanged(parent);
					}

				}
			} else {
				// both streams closed even if the copy fails, moving what suits the two ends
				FileSourceCopy.copy(file, newFile);
			}

		}
	}

	/** Is file decisions    directly in dir (same file system and same canonical folder)? */
	private static boolean isDirectlyIn(FileSource dir, FileSource file) throws IOException {
		FileSource parent = file.getParentFile();
		return parent != null
				&& parent.getFileSourceFactory().isSameFileSystem(dir.getFileSourceFactory())
				&& parent.getCanonicalPath().equals(dir.getCanonicalPath());
	}

	private class FileSourceDropTargetListener extends DropTargetAdapter {

		@SuppressWarnings("unused")
		private final DropTarget dropTarget;
		@SuppressWarnings("unused")
		private final DropTarget dropTarget2;
		@SuppressWarnings("unused")
		private final JTable table;
		@SuppressWarnings("unused")
		private JTree tree;


		public FileSourceDropTargetListener(JTable table,JTree tree) {
			this.table = table;
			this.tree = tree;
			dropTarget = new DropTarget(table, DnDConstants.ACTION_COPY, this, true, null);
			dropTarget2 = new DropTarget(tree, DnDConstants.ACTION_COPY, this, true, null);
		}


		@SuppressWarnings("unchecked")
		public void drop(DropTargetDropEvent event) {

			System.out.println("Enter drop");
			try {
				Transferable tr = event.getTransferable();
				List<FileSource> newFiles = null;
				@SuppressWarnings("unused")
				DataFlavor[] ok = tr.getTransferDataFlavors();

				if (tr.isDataFlavorSupported(FileSourceTransferable. fileSourceFlavor)) {
					event.acceptDrop(DnDConstants.ACTION_COPY);
					Object obj = tr.getTransferData(FileSourceTransferable.fileSourceFlavor);
					if (obj != null && obj instanceof List) {
						newFiles = (List<FileSource>) obj;
						event.acceptDrop(DnDConstants.ACTION_COPY);
						event.dropComplete(true);
					}					
				} else if( tr.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) {
					event.acceptDrop(DnDConstants.ACTION_COPY);
					Object obj =  tr.getTransferData(DataFlavor.javaFileListFlavor);

					if (obj != null && obj instanceof List) {
						newFiles = new ArrayList<FileSource>();
						List<File> list = (List<File>) obj;
						for(File f : list) {	
							newFiles.add(FileProxyFactory.fileProxyFactory.createFileSource(f.getCanonicalPath()));
						}
						event.acceptDrop(DnDConstants.ACTION_COPY);
						event.dropComplete(true);
					}
				}

				if( newFiles !=null && newFiles.size()>0 ) {
					FileTableModel m = (FileTableModel) getTable().getModel();
					FileSource destination = m.getDir();

					Point location = event.getLocation();
					Component comp = event.getDropTargetContext().getDropTarget().getComponent();
					// this drop target is for the table
					if (comp instanceof JTable) {
						JTable t = (JTable) comp;
						int row = t.rowAtPoint(location);
						if( row < 0 ) {
							destination = m.getDir();
						} else {
							int row2 = t.convertRowIndexToModel(row);
							destination = m.getFile(row2);
							if( !destination.isDirectory() || AppBundles.isAppBundle(destination) ) {
								// (nothing is copied into a file or an application: into the folder shown)
								destination = m.getDir();
							}
						}
					} else if (comp instanceof JTree) {
						JTree t = (JTree)comp;
						TreePath path = t.getPathForLocation(location.x, location.y);
						if( path != null ) {
							Object p1 = path.getLastPathComponent();
							if( p1 != null ) {
								if (p1 instanceof FileSourceTreeNode) {
									FileSourceTreeNode ftn = (FileSourceTreeNode) p1;
									destination = ftn.getDir();
								}				
							}
						}
					}
					// move into the currentDirectory if it's not already there

					if( destination == null ) {
						DefaultTreeModel m2 = (DefaultTreeModel) getTree().getModel();
						FileSourceTreeNode node = (FileSourceTreeNode) m2.getRoot();
						destination = node.dir;
					}

					if( destination != null ) {
						// a click that moved a little is a drop on what was dragged: not a copy
						// (a folder into itself)
						String target = destination.getCanonicalPath();
						List<FileSource> others = new ArrayList<>();
						for(FileSource f : newFiles) {
							if( !f.getCanonicalPath().equals(target) ) {
								others.add(f);
							}
						}
						newFiles = others;
					}

					if( newFiles.size()>0 && destination !=null) {
						getCopyProgressPanel().addCopy(newFiles, destination);
					}

					return;
				}



				event.rejectDrop();
			} catch (Exception e) {

				e.printStackTrace();
				event.rejectDrop();
			}
			System.out.println("Exit drop");
		}

	}


	public static File getTempDir() {
		if( tmpdir == null ) {
			try {
				tmpdir = File.createTempFile("temp", ".tmp").getParentFile();
			} catch (IOException e) {
				// static can't use handle error but this should never happen.
				e.printStackTrace();
			}
		}

		return tmpdir;
	}

	public static synchronized int registerFrame(FileSourceViewer viewer) {
		int ret = ++currentId;
		runningViewers.put(ret,viewer);
		FileSourceFactory factory = viewer.factory;
		if( factory != null ) {			
			sessions.put(ret, factory);
			Integer cnt = sessionMap.get(factory);
			if ( cnt == null ) {
				cnt = 0;
			}
			sessionMap.put(factory, cnt.intValue()+1);
		}
		return ret;
	}


	public static List<FileSourceFactory> getRegisteredSessions() {
		List<FileSourceFactory> ret = new ArrayList<FileSourceFactory>();
		for (FileSourceFactory f : sessionMap.keySet()) {
			ret.add(f);
		}

		return ret;
	}

	public static synchronized void disposeFrame(int id) {

		if( runningViewers.size() == 1) {
			MessageDialog dialog = new MessageDialog();
			Response respone = dialog.showWarningDialog("This will close all of your windows."+
					"\nAre you sure you want to quit?");

			if( respone == Response.Yes) {
				System.exit(0);
			}
		} else {
			boolean ok = true;
			FileSourceFactory factory = sessions.get(id);
			if( factory != null ) {
				Integer cnt = sessionMap.get(factory);
				if( cnt != null ) {
					if( cnt.intValue() == 1) {
						ok = false;
						MessageDialog dialog = new MessageDialog();
						Response respone = dialog.showWarningDialog("Closing this window will close your session with "+factory.getTitle()+".\nAre you sure you want to continue?");
						if( respone == Response.Yes) {
							ok = true;
							sessionMap.remove(factory);
							try{
								factory.disConnect();
							} catch(Throwable e) {
							}
						}									
					} else {
						sessionMap.put(factory, cnt.intValue()-1);
					}
				}
			}
			if( ok ) {
				sessions.remove(id);
				FileSourceViewer v = runningViewers.remove(id);
				v.getFrame().dispose();
				v.getCopyProgressPanel().close();
			}
		}
	}


	public static interface CopyProgressListner {
		public void setDescription(String description);
		public void copyStarted(long bytesExpected);
		public void updateProgress(long bytesCopied);
		public void copyComplete();
		public void error(Exception e);
		public boolean isCanceled();
		public boolean isPaused();
	}



	private ActionContext actionTarget;
	private FileSourceTreeNode currentNode;
	private JPopupMenu popup;
	private Clipboard clipboard;

	private JMenuItem itemPaste;
	private JMenuItem itemDelete;
	private JMenuItem itemCopy;
	private JMenuItem itemOpen;
	private JMenuItem itemOpenWith;
	private JMenuItem itemRename;
	/** Zips what was right-clicked into a new zip beside it (shown when it isn't an archive) */
	private JMenuItem itemCompress;
	/** Expands the archive right-clicked into a new folder beside it (shown when it is one) */
	private JMenuItem itemExpand;
	/**
	 * The rows selected when the table's menu was opened. With several rows the menu is the
	 * folder's (actionTarget is the folder), but Compress zips the rows.
	 */
	private ActionContext popupSelection;
	private JMenuItem itemRefresh;
	private JMenuItem itemOpenTerminal;
	/** Show Package Contents: browses inside an application, which a double-click starts */
	private JMenuItem itemShowPackage;
	private JMenuItem itemNewFolder;
	private JMenuItem itemFind;
	private JMenuItem itemEdit;
	private JMenuItem itemEditWith;
	private JMenuItem itemPrint;

	List<JMenuItem> allMenus =  new ArrayList<>();
	List<JMenuItem> fileReadMenus = new ArrayList<>();
	List<JMenuItem> fileWriteMenus= new ArrayList<>();

	List<JMenuItem> dirReadMenus  = new ArrayList<>();
	List<JMenuItem> dirWriteMenus = new ArrayList<>();

	/** what an application (a macOS .app) gets: it is a file to open, copy or delete, not a folder to paste into */
	List<JMenuItem> appReadMenus  = new ArrayList<>();
	List<JMenuItem> appWriteMenus = new ArrayList<>();

	//private Session factory;
	private FileSourceFactory factory;
	protected int id;
	protected TreePath capturedPath;

	/**
	 * This is to prevent the bug, "unwanted drop event" that occurs the first time a tree node is selected
	 *
	 */
	protected boolean importok;
	@SuppressWarnings("unused")
	private FileSourceDropTargetListener dropTargetListener;

	protected Component popupComponent;


	/*
	 * 
Tree.foreground
Tree.background


Tree.textForeground

Tree.selectionInactiveBackground

Tree.textBackground

Tree.selectionInactiveForeground
Tree.selectionBackground
Tree.selectionForeground
Tree.selectionBorderColor





Tree.paintLines





Tree.line
Tree.dropLineColor
Tree.font



Tree.collapsedIcon
Tree.expandedIcon
Tree.openIcon
Tree.leafIcon
Tree.closedIcon

	 */

	/*

Table.focusCellBackground
TableHeader.font
TableHeader.ancestorInputMap
Table.sortIconColor
Table.scrollPaneBorder
Table.focusCellHighlightBorder
TableUI
Table.font
Table.ancestorInputMap
Table.foreground
Table.gridColor
Table.selectionInactiveForeground
Table.cellFocusRing

TableHeader.background
Table.descendingSortIcon
Table.focusCellForeground
Table.dropLineShortColor
TableHeader.cellBorder
Table.dropLineColor
Table.ascendingSortIcon
Table.ancestorInputMap.RightToLeft
TableHeaderUI
Table.background
TableHeader.foreground
Table.selectionInactiveBackground
TableHeader.focusCellBackground
Table.selectionBackground
Table.selectionForeground

	 */

	/*

ScrollPane.ancestorInputMap
ScrollPane.font
ScrollPane.background
ScrollPane.foreground
ScrollBarUI

ScrollPaneUI

ScrollBar.ancestorInputMap.RightToLeft
ScrollPane.ancestorInputMap.RightToLeft
ScrollBar.focusInputMap
ScrollBar.maximumThumbSize
ScrollBar.minimumThumbSize
ScrollPane.border
ScrollBar.width
ScrollBar.focusInputMap.RightToLeft
ScrollBar.ancestorInputMap

ScrollBar.trackHighlight
ScrollBar.thumbHighlight
ScrollBar.thumbDarkShadow
ScrollBar.thumbShadow

ScrollBar.background
ScrollBar.track
ScrollBar.thumb
ScrollBar.foreground




Panel.foreground = javax.swing.plaf.ColorUIResource
PanelUI = java.lang.String
Panel.background = javax.swing.plaf.ColorUIResource
Panel.font = javax.swing.plaf.FontUIResource
	 */
	public static Icon upArrow = new ImageIcon(FileSourceViewer.class.getResource(FileSourceViewer.ICON_LOCATION+"/UpArrow20x20.png"));
	public static Icon dnArrow = new ImageIcon(FileSourceViewer.class.getResource(FileSourceViewer.ICON_LOCATION+"/DnArrow20x20.png"));



	/**
	 * Opens the appearance settings (the font and colors, shared with the other Parley applications
	 * through swing-widgets). They are saved in the viewer's preferences, and a new font is given to
	 * every open viewer's table and tree.
	 *
	 * @param owner the window the settings belong to, or null
	 */
	static void actionAppearance(java.awt.Window owner) {
		if( SettingsDialog.showDialog(owner, pref) ) {
			for(FileSourceViewer v : runningViewers.values()) {
				v.appearanceChanged();
			}
		}
	}

	/** Gives the table and tree the font now in effect, and rows to fit it. */
	private void appearanceChanged() {
		Font f = UIManager.getFont("Table.font");
		if( f == null ) {
			f = UIManager.getFont("Label.font");
		}
		getTable().setFont(f);
		getTree().setFont(f);
		setRowSize();
		// before a folder is opened the table has no FileTableModel yet
		reloadTable();
		getTableScrollPane().getColumnHeader().setBackground(Theme.current().getHeader());
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		// remote folders are trusted for a while, so going back to one doesn't list it again
		RemoteCaching.install();
		// on macOS each window's menus at the top of the screen, under the application's name
		StandardMenus.useScreenMenuBar(APP_NAME);
		// A GraalVM native image has no java.home, and AWT needs one (font configuration): use the
		// folder of the executable, where the image keeps the AWT libraries.
		if( System.getProperty("java.home") == null ) {
			ProcessHandle.current().info().command().ifPresent(c->{
				java.io.File dir = new java.io.File(c).getParentFile();
				if( dir != null ) {
					System.setProperty("java.home", dir.getAbsolutePath());
				}
			});
		}
		/*
		 * Load the registry
		 */
		new Thread(()->{
			try {
				IRegistry r = IRegistry.getRegistry();
				r.getRegisteredHandler("file.txt",CommandType.Any);
			} catch (Exception e) {
			}


		}).start();

		// The gradient look (gradient panels and scroll bars, see-through trees and tables, the gold
		// arrows), shared with the other Parley applications through swing-widgets, with the font
		// and colors the user chose in the appearance settings
		GradientLook.install(pref);

		TrustManager[] mgr = { new DynamicTrustManager(null,new VisualCertificateValidator())};
		SecureBaseObject.setDefaultTrustManagers(mgr);

		if( java.awt.Desktop.isDesktopSupported()) {
			try {
				Desktop.getDesktop().setOpenFileHandler(new OpenFilesHandler() {

					@Override
					public void openFiles(OpenFilesEvent e) {
						System.out.println("In file handler");						
					}
				});

				Desktop.getDesktop().setOpenURIHandler(new OpenURIHandler() {

					@Override
					public void openURI(OpenURIEvent e) {
						System.out.println("In URI handler");
					}
				});
				Desktop.getDesktop().setPrintFileHandler(new PrintFilesHandler() {

					@Override
					public void printFiles(PrintFilesEvent e) {
						System.out.println("In print handler");
					}
				});

			} catch (Exception e) {
				// Ignore
			}
			try {
				final Taskbar taskbar = Taskbar.getTaskbar();
				// The Dock / taskbar shows the app icon large, so use the biggest one
				final Image image = ParleyBrand.icon(512, "files");

				try {
					taskbar.setIconImage(image);
				} catch (Throwable e) {
				}
				// About, Settings and Quit in the application menu: StandardMenus (installStandardMenus)
				try {
					java.awt.Desktop.getDesktop().setQuitStrategy(QuitStrategy.CLOSE_ALL_WINDOWS);
				} catch (Throwable e) {
				}

			} catch (Throwable e) {
			}
		}
		final FileSourceViewer viewer = new FileSourceViewer();

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					viewer.setup(FileSourceFactory.getDefaultFactory(),true);
					viewer.show();
					SwingUtilities.invokeLater(()->{
						viewer.getTableScrollPane().getColumnHeader().setBackground(Theme.current().getHeader());
						viewer.getTableScrollPane().getColumnHeader().setOpaque(false);
					});
					//dotest(viewer);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	/**
	 * Create the application.
	 */
	public FileSourceViewer() {
		super();
		// a favorite that asks for its password (@prompt:) needs someone to ask
		SwingPrompter.install();

	}


	public void newFolder(ActionEvent evt) {

		if(actionTarget != null && actionTarget.files.size() == 1) {
			FileSource dir = actionTarget.files.get(0);
			String s = MessageDialog.showInputDialog("Type new directory name","New Directory",null);
			if( s != null ) {
				s = s.trim();
				if( s.length() > 0 ) {
					try {
						FileSource newDir = dir.getChild(s);
						if( newDir.mkdirs()) {
							JTree tree = (JTree) getTree();
							TreePath path = tree.getSelectionPath();
							FileSourceTreeNode parent = (FileSourceTreeNode) path.getLastPathComponent();
							parent.add(new FileSourceTreeNode(newDir));
							((DefaultTreeModel)tree.getModel()).nodeStructureChanged(parent);
							reloadTable();

						} else {
							showError("Could not create "+s+" in "+dir.getAbsolutePath(), null);
						}
					} catch (Throwable e) {
						showError("Could not create "+s+" in "+dir.getAbsolutePath(), e);
					} 
				}
			}

		}
	}

	/** Compress: zips the items right-clicked into a new zip in the folder they are in. */
	public void compressActionSet() {
		if( actionTarget == null || actionTarget.files.isEmpty()) {
			return;
		}
		// several rows selected in the table: those, not the folder they are in
		ActionContext target = popupSelection != null && popupSelection.files.size() > 1
				&& actionTarget.files.size() == 1 && popupSelection.source == actionTarget.source
				? popupSelection : actionTarget;
		final List<FileSource> files = new ArrayList<>(target.files);
		String what = files.size() == 1 ? "\u201c"+files.get(0).getName()+"\u201d" : files.size()+" items";
		runArchiveAction("Compressing "+what+"\u2026", "Could not compress", progress->{
			FileSource folder = files.get(0).getParentFile();
			for(FileSource f : files) {
				FileSource p = f.getParentFile();
				if( p == null || !p.getAbsolutePath().equals(folder.getAbsolutePath())) {
					throw new IOException("To compress several items together, select them in one folder");
				}
			}
			return ArchiveActions.compress(folder, files, progress);
		});
	}

	/** Expand: each archive right-clicked is expanded into a new folder beside it. */
	public void expandActionSet() {
		if( actionTarget == null || actionTarget.files.isEmpty()) {
			return;
		}
		for(final FileSource archive : new ArrayList<>(actionTarget.files)) {
			if( us.bringardner.parley.files.archive.format.ArchiveFormats.forFileName(archive.getName()) == null ) {
				continue;   // (several selected in the tree: only the archives among them)
			}
			runArchiveAction("Expanding \u201c"+archive.getName()+"\u201d\u2026", "Could not expand "+archive.getName(),
					progress->ArchiveActions.expand(archive, progress));
		}
	}

	/** Work that makes a file or folder (an archive, an archive's folder). */
	private interface ArchiveWork {
		/** @return what it made, or null */
		FileSource run(ArchiveActions.Progress progress) throws IOException;
	}

	/** How long archive work runs before its progress window shows, so quick work doesn't flash one. */
	static final int ARCHIVE_PROGRESS_DELAY_MS = 400;

	/**
	 * Does the work in the background (a big folder, or an archive on a remote file system, can take
	 * a while), with the wait cursor and, once it has run {@link #ARCHIVE_PROGRESS_DELAY_MS}, a small
	 * window saying what is being done and how far it has got ({@link ArchiveProgressWindow}); then refreshes the tree's folder and the table to show
	 * what it made, or shows the error.
	 */
	private void runArchiveAction(final String message, final String errorTitle, final ArchiveWork work) {
		runProgressAction("Archive", message, errorTitle, work);
	}

	/** As {@link #runArchiveAction}, with the progress window's title (Delete uses it too). */
	private void runProgressAction(final String title, final String message, final String errorTitle, final ArchiveWork work) {
		final Component pane = getFrame().getGlassPane();
		pane.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
		pane.setVisible(true);
		final ArchiveProgressWindow progress = new ArchiveProgressWindow(getFrame(), title, message);
		final javax.swing.Timer showProgress = new javax.swing.Timer(ARCHIVE_PROGRESS_DELAY_MS, e->progress.setVisible(true));
		showProgress.setRepeats(false);
		showProgress.start();
		new SwingWorker<FileSource, Object>() {
			@Override
			protected FileSource doInBackground() throws Exception {
				return work.run(progress);
			}

			@Override
			protected void done() {
				showProgress.stop();
				progress.dispose();
				pane.setCursor(Cursor.getDefaultCursor());
				pane.setVisible(false);
				try {
					get();
					// the tree's folder (a new folder in it gets its node as a listing makes them) and the table
					forceRefresh();
				} catch (java.util.concurrent.ExecutionException e) {
					showError(errorTitle, e.getCause());
					forceRefresh();
				} catch (Exception e) {
					showError(errorTitle, e);
				}
			}
		}.execute();
	}

	public void renameActionSet() {
		if( actionTarget != null && actionTarget.files.size()>0) {
			for (FileSource f : actionTarget.files) {
				String name = f.getName();
				String s = MessageDialog.showInputDialog("Type new name for "+name, "Rename", null);


				//If a string was returned, say so.
				if ((s != null) && (s.trim().length() > 0) && !name.equals(s.trim())) {
					try {
						// in the file's own folder (it was moved to the factory's current folder)
						FileRename.rename(f, s);
					} catch (HeadlessException | IOException e) {
						showError("Could not rename "+name+" to "+s, e);					
					}
				}
			}
		}
		forceRefresh();
		actionTarget = null;
	}



	/** "3.2 GB", "512 KB" */
	static String formatSize(long bytes) {
		String [] units = {"bytes", "KB", "MB", "GB", "TB"};
		double v = bytes;
		int i = 0;
		while( v >= 1024 && i < units.length-1 ) {
			v /= 1024;
			i++;
		}
		return i == 0 ? bytes+" bytes" : String.format("%.1f %s", v, units[i]);
	}

	/**
	 * Asks whether to download a large file, which an application can only open as a local copy.
	 * Overridden by a test, which can't answer a dialog.
	 *
	 * @return true to go on
	 */
	protected boolean askLargeDownload(String message) {
		int[] answer = new int[1];
		Runnable ask = ()->{
			answer[0] = javax.swing.JOptionPane.showConfirmDialog(getFrame(), message, "Large file",
					javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.WARNING_MESSAGE);
		};
		try {
			if( SwingUtilities.isEventDispatchThread() ) {
				ask.run();
			} else {
				SwingUtilities.invokeAndWait(ask);
			}
		} catch (Exception e) {
			return false;
		}
		return answer[0] == javax.swing.JOptionPane.YES_OPTION;
	}

	/**
	 * A file on another machine is downloaded before an application can open it, so a large one
	 * is asked about first (the limit is the preference PREF_LARGE_FILE_MB, 50 MB unless set; 0
	 * never asks). A local file is never asked about.
	 *
	 * @param sendsBack the file is edited, and what is changed is sent back whole
	 * @return true to go on with the download
	 */
	boolean confirmLargeDownload(FileSource f, boolean sendsBack) {
		if( f instanceof FileProxy ) {
			return true;
		}
		long limit = pref.getInt(PREF_LARGE_FILE_MB, DEFAULT_LARGE_FILE_MB) * 1024L * 1024L;
		if( limit <= 0 ) {
			return true;
		}
		long size;
		try {
			size = f.contentLength();
		} catch (IOException e) {
			// (the download fails in its own way, with its own message)
			return true;
		}
		if( size < limit ) {
			return true;
		}
		String message = f.getName()+" is "+formatSize(size)+" and is not on this computer.\n"
				+ "It is downloaded to a temporary folder before it can be opened.\n"
				+ (sendsBack ? "If you change it, the whole file is sent back.\n" : "")
				+ "\nDownload it?";
		return askLargeDownload(message);
	}
	/** the copies made of files that are not on this machine, by file and version */
	private static final Map<String,File> downloads = new HashMap<>();

	/**
	 * A file on this machine for an application to open. A local file is itself; any other is
	 * copied to the temporary folder (once for each version of it) under its own name, so the
	 * application chooses by its extension and shows the right title.
	 * <p>
	 * It waits for the copy, with a progress dialog that appears after two seconds, so it must not
	 * be called on the event dispatch thread (see {@link #withLocalFile}).
	 *
	 * @return the file, or null if the copy was canceled or failed
	 */
	public File getLocalFileDownloadIfNeeded(FileSource f) {
		if (f instanceof FileProxy) {
			return ((FileProxy) f).getTarget();
		}
		if (SwingUtilities.isEventDispatchThread()) {
			throw new IllegalStateException("A file is downloaded off the event thread: see withLocalFile");
		}

		try {
			// (the host is part of the answer: two servers can have the same path)
			String key = System.identityHashCode(f.getFileSourceFactory())+"|"+f.getAbsolutePath()+"|"+f.contentLastModified()+"|"+f.contentLength();
			synchronized (downloads) {
				File have = downloads.get(key);
				if (have != null && have.isFile()) {
					return have;
				}
			}

			// (a copy already made is used without asking: that was returned above)
			if( !confirmLargeDownload(f, false) ) {
				return null;
			}

			File dir = new File(getTempDir(), "open-"+System.currentTimeMillis()+"-"+System.nanoTime());
			if (!dir.mkdirs()) {
				throw new IOException("Can't create "+dir);
			}
			File temp = new File(dir, f.getName());
			// (a folder is removed after what is in it)
			dir.deleteOnExit();
			temp.deleteOnExit();

			FileSource local = FileSourceFactory.getDefaultFactory().createFileSource(temp.getAbsolutePath());
			CopySingleDialog dialog = new CopySingleDialog();
			dialog.setTitle("Download ");
			EditMonitorThread.download(new CopyThread(f, local, dialog), dialog);
			if (dialog.isCanceled() || !temp.isFile()) {
				temp.delete();
				dir.delete();
				return null;
			}
			// (what an application changes in its copy is not sent back: it is a read-only open)
			temp.setReadOnly();
			synchronized (downloads) {
				downloads.put(key, temp);
			}
			return temp;
		} catch (IOException e) {
			showError("Can't download "+f.getName(), e);
			return null;
		}
	}

	/**
	 * Runs an action with a file on this machine for a file source: at once for a local file, and
	 * for any other after it has been downloaded, which is done off the event thread so the
	 * progress dialog is shown. The action is not run if the download is canceled or fails.
	 */
	public void withLocalFile(FileSource f, java.util.function.Consumer<File> action) {
		if (f instanceof FileProxy) {
			action.accept(((FileProxy) f).getTarget());
			return;
		}
		Thread t = new Thread(()->{
			File local = getLocalFileDownloadIfNeeded(f);
			if (local != null) {
				action.accept(local);
			}
		}, "Download "+f.getName());
		t.setDaemon(true);
		t.start();
	}

	/** a program the user named, to be started with a file */
	private static class ProgramRegData extends RegData {

		ProgramRegData(String path) {
			super(new File(path).getName(), path);
		}

		@Override
		public List<Icon> getIcons() throws IOException {
			return new ArrayList<>();
		}

		@Override
		public Icon getIcon(int width, int height) throws IOException {
			return null;
		}

		@Override
		public String getCommand() {
			return path;
		}

		@Override
		public List<String> getCommandLine(String file) {
			List<String> ret = new ArrayList<>();
			if (System.getProperty("os.name").toLowerCase().startsWith("mac") && path.endsWith(".app")) {
				ret.add("open");
				ret.add("-a");
			}
			ret.add(path);
			ret.add(file);
			return ret;
		}
	}

	public void edit(FileSource file) {
		// an fsh script is edited in Fsh Studio, where it is added
		if( ScriptFiles.isFshScript(file) ) {
			String studio = ScriptFiles.findStudio();
			if( studio != null ) {
				ScriptFiles.StudioApp app = new ScriptFiles.StudioApp(studio);
				launchWith(file, app, app.path);
				return;
			}
		}
		if (file instanceof FileProxy) {
			File local = ((FileProxy) file).getTarget();								
			try {
				Desktop.getDesktop().edit(local);
			} catch (IOException e) {
				MessageDialog.showErrorDialog(e.getMessage(),"Can't edit "+local+"\n"+e);
			}
		} else {
			IRegistry reg = IRegistry.getRegistry();
			List<RegData> list = reg.getRegisteredHandler(file.getAbsolutePath(),CommandType.Editor);
			if( list == null || list.size()==0) {
				MessageDialog.showMessageDialog("There are no editors registered for "+file, "");
			} else {

				RegData editor = list.get(0); 
				File local1 = new File(getTempDir(),""+System.currentTimeMillis()+file.getName());
				FileSource local;
				try {
					local = FileSourceFactory.getDefaultFactory().createFileSource(local1.getAbsolutePath());
					local1.deleteOnExit();
					if( confirmLargeDownload(file, true) ) { new EditMonitorThread(this, file,local, editor).start(); }					
				} catch (IOException e) {
					showError("", e);
				}

			}
		}

	}

	/**
	 * Edit With...: an application chosen from those registered as editors of the file (or any
	 * other), as Open With... does; a remote file is edited as a copy, whose changes are offered to be
	 * sent back.
	 */
	public void editWith(FileSource file) {
		chooseApplication(file, CommandType.Editor);
	}

	public void print(FileSource file) {
		withLocalFile(file, local->{
			try {
				Printing.print(local);
			} catch (IOException e) {
				MessageDialog.showErrorDialog(e.getMessage(),"Can't print "+local+"\n"+e);
			}
		});
	}


	public void open1(FileSource file) {
		withLocalFile(file, this::open1Local);
	}

	private void open1Local(File local) {
		try {
			if( AppBundles.isAppBundle(FileProxyFactory.fileProxyFactory.createFileSource(local.getAbsolutePath())) && startApplication(local) ) {
				return;
			}
			Desktop.getDesktop().open(local);
		} catch (IOException e1) {
			IRegistry reg = IRegistry.getRegistry();
			List<IRegistry.RegData> list = reg.getRegisteredHandler(local.getAbsolutePath(),CommandType.Any);
			String path = local.getAbsolutePath();
			Process proc=null;

			for (IRegistry.RegData exe : list) {
				try {
					proc = (new ProcessBuilder().command(exe.getCommandLine(path))).start();
					break;
				} catch (IOException e) {
					System.out.println("Error executing "+exe+e);
				}
			}
			if( proc == null ) {
				MessageDialog.showErrorDialog("","Can't open "+local+"\n"+e1);
			} else {
				try {
					int exit = proc.waitFor();
					System.out.println("Exit code = "+exit);
					try(InputStream in = proc.getErrorStream()) {
						String tmp = new String(in.readAllBytes());
						System.out.println("err: "+tmp);
					}
					try(InputStream in = proc.getInputStream()) {
						String tmp = new String(in.readAllBytes());
						System.out.println("out: "+tmp);
					}


				} catch (InterruptedException | IOException e) {
					showError("", e);
				}

			}
		}

	}



	public void setup(FileSourceFactory factory1, boolean registerFrame) {
		if( factory1 == null ) {
			factory1 = FileSourceFactory.getDefaultFactory();
		}
		this.factory = factory1;

		// Dialogs (open remote, new folder...) get the app icon too, not the Java cup
		ParleyBrand.installDefaultWindowIcons("files");
		getFrame().setIconImages(null);
		// The menus every Parley application has (swing-widgets' StandardMenus): in the window's menu
		// bar, which on macOS is at the top of the screen
		installStandardMenus();


		showHidden    = pref.getBoolean(preferenceKey(PREF_SHOW_HIDDEN, factory1.getTypeId()), showHidden);
		showExtention = pref.getBoolean(preferenceKey(PREF_SHOW_EXTENSIONS, factory1.getTypeId()), showExtention);


		final JFrame frame = getFrame();
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		if( registerFrame ) {
			id = registerFrame(this);
			setupMenu();
			frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
			frame.addWindowListener(new WindowAdapter(){
				public void windowClosing(WindowEvent e){
					FileSourceViewer.disposeFrame(id);
				}
			});
		}
		frame.addWindowListener(new WindowAdapter(){
			@Override
			public void windowClosed(WindowEvent e){
				watcher.close();
			}
		});

		// The Parley app icon with the folder badge, in every size; the OS picks the one each place needs
		frame.setIconImages(ParleyBrand.appIcons("files"));

		frame.setLocationRelativeTo(null);
		popup = new JPopupMenu("Options");
		itemDelete = new JMenuItem("Delete");
		itemDelete.addActionListener(new ActionListener() {


			
//336-360-3289
//sabra 

			public void actionPerformed(ActionEvent evt) {
				if (popupComponent instanceof JTree) {
					actionTarget = getSelectedFromTree();					
				} else if (popupComponent instanceof JTable) {
					actionTarget = getSelectedFromTable();
				}
				deletActionSet();
			}
		});
		popup.add(itemDelete);

		// (Backup, which was here when no Backup class could be found, did what Copy does: gone)
		itemFind = new JMenuItem("Find...");
		itemFind.addActionListener(e->getMntmSearch().doClick());
		popup.add(itemFind);

		itemCopy = new JMenuItem("Copy");
		itemCopy.addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent evt) {
				copyActionSet();
			}
		});
		popup.add(itemCopy);

		itemPaste = new JMenuItem("Paste");
		itemPaste.addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent evt) {
				System.out.println("itemPaste");
				pasteToActionSet();
			}
		});

		popup.add(itemPaste);


		itemEdit = new JMenuItem("Edit");
		itemPrint = new JMenuItem("Print");
		if( Desktop.isDesktopSupported() ) {
			Desktop destop = Desktop.getDesktop();

			if(destop.isSupported(Action.OPEN)) {
				itemOpen = new JMenuItem("Open");
				itemOpen.addActionListener(new ActionListener() {


					public void actionPerformed(ActionEvent evt) {
						ActionContext sel = getSelectedFromTable();
						if( sel != null ) {
							try {
								for (FileSource f : sel.files) {
									if(f.isDirectory() && !AppBundles.isAppBundle(f)) {
										selectInTree(f);
									} else {
										open(f);
									}
								}
							} catch (Exception e) {
								showError("Error opening file",e);
							}
						}
					}
				});
				popup.add(itemOpen);


				itemOpenWith = new JMenuItem("Open With...");
				itemOpenWith.addActionListener(new ActionListener() {


					public void actionPerformed(ActionEvent evt) {
						ActionContext sel = getSelectedFromTable();
						if( sel != null ) {
							try {
								for (FileSource f : sel.files) {
									if(f.isDirectory()) {
										selectInTree(f);
									} else {
										openWith(f);
									}
								}
							} catch (Exception e) {
								showError("Error opening file",e);
							}
						}
					}
				});
				popup.add(itemOpenWith);

			}

			if(destop.isSupported(Action.EDIT)) {

				itemEdit.addActionListener(new ActionListener() {


					public void actionPerformed(ActionEvent evt) {
						ActionContext sel = getSelectedFromTable();
						if( sel != null ) {
							try {
								for (FileSource f : sel.files) {
									if(!f.isDirectory()) {
										edit(f);
									}
								}
							} catch (Exception e) {
								showError("Error editing file",e);
							}
						}

					}
				});
				popup.add(itemEdit);
				itemEditWith = new JMenuItem("Edit With...");
				itemEditWith.addActionListener(new ActionListener() {


					public void actionPerformed(ActionEvent evt) {
						ActionContext sel = getSelectedFromTable();
						if( sel != null ) {
							try {
								for (FileSource f : sel.files) {
									if(!f.isDirectory()) {
										editWith(f);
									}
								}
							} catch (Exception e) {
								showError("Error editing file",e);
							}
						}

					}
				});
				popup.add(itemEditWith);

			}

			if( Printing.isAvailable() ) {

				itemPrint = new JMenuItem("Print");
				itemPrint.addActionListener(new ActionListener() {


					public void actionPerformed(ActionEvent evt) {
						ActionContext sel = getSelectedFromTable();
						if( sel != null ) {
							try {
								for (FileSource f : sel.files) {
									if(!f.isDirectory()) {
										print(f);
									}
								}
							} catch (Exception e) {
								showError("Error printing file",e);
							}
						}
					}
				});
				popup.add(itemPrint);
			}
		} // is desktop supported 

		itemRename = new JMenuItem("Rename...");
		itemRename.addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent evt) {
				renameActionSet();
			}
		});
		popup.add(itemRename);

		itemCompress = new JMenuItem("Compress to Zip");
		itemCompress.addActionListener((e)->compressActionSet());
		itemExpand = new JMenuItem("Expand Archive");
		itemExpand.addActionListener((e)->expandActionSet());

		itemNewFolder = new JMenuItem("New Folder...");
		itemNewFolder.addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent evt) {
				newFolder(evt);
			}
		});
		popup.add(itemNewFolder);


		itemOpenTerminal = new JMenuItem("New Terminal Here");
		itemOpenTerminal.addActionListener((e)->{
			if( actionTarget !=null ) {
				if( actionTarget.files.size()>0) {
					actionOpenTerminal(actionTarget.files.get(0));
				}
			}
		});

		if( factory != null ) {
			setTitle(factory.getTitle());
			itemRefresh = new JMenuItem("Refresh");
			itemRefresh.addActionListener(new ActionListener() {


				public void actionPerformed(ActionEvent evt) {
					forceRefresh();
				}
			});
			popup.add(itemRefresh);

		} 

		setupTree();
		setupTable();
		setRowSize();
		//System.out.println("Setup 01");





		//System.out.println("Setup 01.2");
		setKeys(getTree(),getTable());

		//System.out.println("Setup 03");
		final JPanel status = getStatusPanel();
		status.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent arg0) {
				if(currentNode != null ) {
					final FileSourceTreeNode mynode = currentNode;
					status.removeAll();
					final String editText = currentNode.getDir().getAbsolutePath();
					final JTextField fld = new JTextField(editText);
					fld.selectAll();
					fld.addKeyListener(new KeyListener() {


						public void keyTyped(KeyEvent e) {
							if(((int)e.getKeyChar()) == KeyEvent.VK_ESCAPE) {
								SwingUtilities.invokeLater(new Runnable() {


									public void run() {
										currentNode = mynode;
										setStatus(currentNode.getDir());
									}
								});
							}
						}


						public void keyReleased(KeyEvent e) {
						}


						public void keyPressed(KeyEvent e) {
						}
					});
					fld.addActionListener(new ActionListener() {


						public void actionPerformed(ActionEvent e) {
							String txt = fld.getText().trim();
							if(!txt.equals(editText)) {
								try {
									FileSource newDir = factory.createFileSource(txt); 
									if( newDir != null && newDir.isDirectory()) {
										selectInTree(newDir);
									}
								} catch (IOException er) {
									showError("", er);
								}
							} else {
								setStatus( currentNode.getDir());
							}
						}

					});

					fld.setSize(status.getSize());
					status.add(fld);
					fld.setVisible(true);
					fld.requestFocus();
					status.repaint();
				}
			}
		});


		dropTargetListener= new FileSourceDropTargetListener(getTable(),getTree());



		//System.out.println("Setup 06");
		//scroll.setTransferHandler(handler);
		//  start here
		DragSource source = DragSource.getDefaultDragSource();
		source.createDefaultDragGestureRecognizer(getTable(), DnDConstants.ACTION_COPY, new DragGestureListener() {


			public void dragGestureRecognized(DragGestureEvent dge) {
				//grab the selected files from the table model
				ActionContext files = getSelectedFromTable();
				if(files.files.size() > 0 ) {
					Transferable transferable = createTransferable(files.files);
					//and this is the magic right here
					dge.startDrag(null,transferable);
				}
			}
		});
		source.createDefaultDragGestureRecognizer(getTree(), DnDConstants.ACTION_COPY, new DragGestureListener() {


			public void dragGestureRecognized(DragGestureEvent dge) {
				//grab the selected files from the table model
				ActionContext files = getSelectedFromTree();
				if(files.files.size() > 0 ) {
					Transferable transferable = createTransferable(files.files);
					//and this is the magic right here
					dge.startDrag(null,transferable);
				}
			}
		});

		allMenus =      Arrays.asList(itemOpenTerminal,itemPaste,itemDelete,itemCopy,itemOpen,itemOpenWith,itemRename,itemRefresh,itemEdit,itemEditWith,itemPrint,itemNewFolder,itemFind);
		fileReadMenus = Arrays.asList(itemCopy,itemOpen,itemOpenWith,itemPrint,itemFind);

		fileWriteMenus= Arrays.asList(itemDelete,itemRename,itemEdit,itemEditWith);

		dirReadMenus  = Arrays.asList(itemOpenTerminal,itemCopy,itemOpen,itemRefresh,itemFind);
		dirWriteMenus = Arrays.asList(itemOpenTerminal,itemDelete,itemRename,itemNewFolder);

		itemShowPackage = new JMenuItem("Show Package Contents");
		itemShowPackage.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent evt) {
				ActionContext sel = getSelectedFromTable();
				if( sel != null ) {
					try {
						for (FileSource f : sel.files) {
							if( AppBundles.isAppBundle(f) ) {
								selectInTree(f);
								return;
							}
						}
					} catch (Exception e) {
						showError("Error showing the package contents",e);
					}
				}
			}
		});
		appReadMenus  = Arrays.asList(itemOpen,itemShowPackage,itemCopy);
		appWriteMenus = Arrays.asList(itemDelete,itemRename);

		new Thread(()-> {
			try {
				RootFileSourceTreeLoadingWorking worker = new RootFileSourceTreeLoadingWorking();
				worker.execute();				
			} catch (Exception e) {
				showError("", e);
			}

		}).start();
		getCopyProgressPanel().setViewer(this);
		getCopyProgressPanel().setVisible(false);

	}



	protected void openWith(FileSource f) {
		chooseApplication(f, CommandType.Any);
	}

	/** Open With... and Edit With...: the applications of a kind for a file, one chosen, the file opened with it. */
	private void chooseApplication(FileSource f, CommandType type) {
		IRegistry reg = IRegistry.getRegistry();
		List<RegData> list = reg.getRegisteredHandler(f.getName(), type);
		if( (list == null || list.isEmpty()) && type != CommandType.Any ) {
			// no editors registered as such: any application that opens it
			list = reg.getRegisteredHandler(f.getName(), CommandType.Any);
		}
		list = withScriptApps(f, type, list);
		if( list == null || list.size()==0) {
			MessageDialog.showMessageDialog("No application availible to open "+f, "");
			return;
		}

		String exe = OptionSelectDialog.showDialog(list);
		if( exe == null || exe.isEmpty()) {
			return;
		}

		// (the application the user picked from the list knows how it is started; text typed in the
		// dialog is a program's path)
		RegData chosen = null;
		for(RegData d : list) {
			if( exe.equals(d.path) ) {
				chosen = d;
				break;
			}
		}

		launchWith(f, chosen, exe);
	}

	/**
	 * Opens a file with an application: fsh runs a script in a terminal window; another is started on
	 * the file (a file on another machine goes to it as a copy that is downloaded, and what it
	 * changes is offered to be sent back when it ends, as Edit does).
	 *
	 * @param chosen the application, or null for a program the user typed
	 * @param exe the application's path
	 */
	private void launchWith(FileSource f, RegData chosen, String exe) {
		if( chosen instanceof ScriptFiles.FshApp ) {
			runInFsh(f);
			return;
		}

		if( f instanceof FileProxy ) {
			executeExternal(exe,chosen,f);
		} else {
			// A file on another machine: the application gets a copy that is downloaded, and what
			// it changes is offered to be sent back when it ends (as Edit does).
			RegData app = chosen != null ? chosen : new ProgramRegData(exe);
			File copy = new File(getTempDir(),""+System.currentTimeMillis()+f.getName());
			try {
				FileSource local = FileSourceFactory.getDefaultFactory().createFileSource(copy.getAbsolutePath());
				copy.deleteOnExit();
				if( confirmLargeDownload(f, true) ) { new EditMonitorThread(this, f, local, app).start(); }
			} catch (IOException e) {
				showError("", e);
			}
		}

	}

	/**
	 * For a file that looks like a shell script, the Parley programs that suit the kind of
	 * request: fsh to open a script on this computer, Fsh Studio to edit one (where its command,
	 * fshstudio, is installed). They come first in the list.
	 */
	private List<RegData> withScriptApps(FileSource f, CommandType type, List<RegData> found) {
		List<RegData> ret = found == null ? new ArrayList<>() : new ArrayList<>(found);
		if( ScriptFiles.looksLikeScript(f) ) {
			if( type == CommandType.Any && f instanceof FileProxy ) {
				ret.add(0, new ScriptFiles.FshApp());
			}
			if( type == CommandType.Editor ) {
				String studio = ScriptFiles.findStudio();
				if( studio != null ) {
					ret.add(0, new ScriptFiles.StudioApp(studio));
				}
			}
		}
		return ret;
	}

	/**
	 * Open With > fsh: a terminal window in the script's folder that runs the script, in a
	 * subshell so an exit in the script ends the script and not the shell. When it ends the window
	 * stays, with its output and the script's exit status, and reads no more commands.
	 */
	private void runInFsh(FileSource script) {
		// "exit" in the terminal must close the terminal, not end the viewer's JVM
		Console.exitJvm = false;
		Console console = new Console();
		try {
			FileSource dir = script.getParentFile();
			if( dir != null ) {
				console.startIn(dir);
			}
			us.bringardner.fsh.KeyboardReader window = console.getKeyboadReader(true);
			if( window instanceof java.awt.Window ) {
				// the Parley icon with the terminal badge, as fsh's own windows have it (not the viewer's folder)
				((java.awt.Window) window).setIconImages(ParleyBrand.appIcons("terminal"));
			}
			String line = "( . " + ScriptFiles.shellQuote(script.getAbsolutePath()) + " )";
			console.setKeyboardReader(new RunOneLineReader(window, line, script.getName()));
			console.start();
		} catch (IOException e) {
			showError("Can't run " + script.getName() + " in fsh", e);
		}
	}

	/**
	 * A terminal window's keyboard that types one line (and shows it, as if typed) and then ends
	 * the input: the shell leaves when the line is done, but the window, which only the shell's
	 * own end would close, stays for the person to read and close.
	 */
	private static final class RunOneLineReader implements us.bringardner.fsh.KeyboardReader {
		private final us.bringardner.fsh.KeyboardReader window;
		private final String line;
		private final String name;
		private boolean typed;

		RunOneLineReader(us.bringardner.fsh.KeyboardReader window, String line, String name) {
			this.window = window;
			this.line = line;
			this.name = name;
		}

		@Override
		public String readLine(Console console) throws IOException {
			if( !typed ) {
				typed = true;
				window.getStdOut().println("$ " + line);
				return line;
			}
			window.getStdOut().println();
			window.getStdOut().println("[" + name + " ended with exit status " + console.getLastExitCode()
					+ ". Close this window when you are done.]");
			// the end of the input: the shell leaves
			return null;
		}

		@Override
		public void setPrompt(String prompt) {
			// (no prompt: nothing more is typed)
		}

		@Override
		public void setEditLineText(String text) {
		}

		@Override
		public java.io.PrintStream getStdErr() {
			return window.getStdErr();
		}

		@Override
		public java.io.PrintStream getStdOut() {
			return window.getStdOut();
		}

		@Override
		public java.io.InputStream getStdIn() {
			return window.getStdIn();
		}
	}

	private void executeExternal(String exe, RegData handler, FileSource f) {
		try {
			String path = f.getAbsolutePath();
			if( f instanceof FileProxy ) {
				path = ((FileProxy)f).getTarget().getAbsolutePath();
			}

			// One argument to a string: a ProcessBuilder takes a single string as the name of the
			// program, so "C:\Program Files\App\app.exe C:\file.txt" is a program that is not found.
			List<String> command;
			if( handler != null ) {
				command = handler.getCommandLine(path);
			} else {
				command = new ArrayList<>();
				if( System.getProperty("os.name").toLowerCase().startsWith("mac") && exe.endsWith(".app") ) {
					command.add("open");
					command.add("-a");
				}
				command.add(exe);
				command.add(path);
			}

			ProcessBuilder b = new ProcessBuilder().command(command);
			Process proc = b.start();
			if( proc == null ) {
				MessageDialog.showErrorDialog("Could not execute "+exe, "");
				return;
			}

			new Thread(()->{
				try {
					int exitCode = proc.waitFor();
					if( exitCode != 0) {
						SwingUtilities.invokeLater(()->{
							MessageDialog.showErrorDialog(exe+" existed with err code "+exitCode, "");
						});
					}
				} catch (InterruptedException e) {
				}
			}).start();

		} catch (IOException e) {
			MessageDialog.showErrorDialog(e.getMessage(), "");
		}



	}

	private void setupTable() {
		final JTable table = getTable();
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		table.setFillsViewportHeight(true);

		//System.out.println("Setup 01.1");
		table.getSelectionModel().addListSelectionListener((e)->{			
			if( !e.getValueIsAdjusting()) {
				ListSelectionModel lsm = (ListSelectionModel)e.getSource();
				int idxs [] =  getSelectedIndices(lsm);
				if( idxs !=null && idxs.length>0) {
					FileTableModel tm = (FileTableModel) table.getModel();
					for(int row : idxs) {
						if( row >= table.getRowCount() ) {
							continue;   // a selection left from the folder shown before
						}
						// the selection's rows are the table's, which differ from the model's once sorted
						int modelRow = table.convertRowIndexToModel(row);
						// readable as the row shows it, read when the folder was loaded: no server round trip
						if( tm.isDirectory(modelRow) && !tm.isReadable(modelRow) ) {
							lsm.removeSelectionInterval(row, row);
						}
					}					
				}
			}
		});

		table.setAutoCreateRowSorter(true);
		table.setDragEnabled(true);
		// the theme's header colors: the look and feel's header ignores the theme's background
		table.getTableHeader().setDefaultRenderer(new ThemedHeaderRenderer());


		table.setDefaultRenderer(Date.class, new FileTableCellRenderer());
		table.setDefaultRenderer(Long.class, new FileTableCellRenderer());
		table.setDefaultRenderer(String.class, new FileTableCellRenderer());
		table.setDefaultRenderer(Icon.class, new FileTableCellRenderer());

		table.addMouseListener(new MouseAdapter() {


			public void mouseReleased(MouseEvent evt) {				
				if( evt.getButton() == 3) {
					int [] rows = table.getSelectedRows();
					int touched = table.rowAtPoint(evt.getPoint());
					boolean all = false;
					for(int idx=0; idx<rows.length; idx++) {
						if( rows[idx] == touched) {
							all = true;
							break;
						}
					}
					if( !all && touched >=0 ) {
						table.setRowSelectionInterval(touched, touched);
						Thread.yield();
					}
					actionTarget = getSelectedFromTable();
					popupSelection = actionTarget;
					try {
						FileSource file = null;

						if( actionTarget.files.size() == 1 ) {
							file = actionTarget.files.get(0);
						} else {
							TableModel model = table.getModel();
							if (model instanceof FileTableModel) {
								file = ((FileTableModel)model).getDir();
								actionTarget = new ActionContext(table,  Arrays.asList(file));
							}
						}

						if( file !=null && file.exists()) {
							popup.removeAll();

							//checkForClipboardContent sets itemPaste based on clipBoard content 
							checkForClipboardContent();
							if(itemPaste.isEnabled() && file.canWrite() && file.isDirectory() && !AppBundles.isAppBundle(file)) {
								popup.add(itemPaste);								 
							} 

							buildPopupFor(file);							
							popupComponent = evt.getComponent();
							popup.show(evt.getComponent(),evt.getX(),evt.getY());
						}

					} catch (Exception e) {
						showError("Error building menu",e);
					}

				} else if( evt.getClickCount() == 2) {
					ActionContext list = getSelectedFromTable();
					for (FileSource f : list.files) {
						try {
							// (an application is started, as it is in Finder; Show Package Contents browses it)
							if( f.isDirectory() && !AppBundles.isAppBundle(f) ) {
								findInTree(f, tp->{
									setSelectionPath(tp);
									capturedPath = tp;
								});
							} else {
								open(f);
							}
						} catch (Exception e) {
							showError("Error opening file",e);
						}
					}
				}
			}

		});

		table.getColumnModel().addColumnModelListener(new TableColumnModelListener() {

			@Override
			public void columnSelectionChanged(ListSelectionEvent e) {		
			}

			@Override
			public void columnRemoved(TableColumnModelEvent e) {				
			}

			@Override
			public void columnMoved(TableColumnModelEvent e) {				
			}

			@Override
			public void columnMarginChanged(ChangeEvent e) {
				if( !inSetTableModel) {
					Object source = e.getSource();
					if (source instanceof DefaultTableColumnModel) {
						DefaultTableColumnModel model = (DefaultTableColumnModel) source;
						columnWidths = new int[model.getColumnCount()];
						for (int idx = 0; idx < columnWidths.length; idx++) {
							TableColumn nc = model.getColumn(idx);
							columnWidths[idx] = nc.getPreferredWidth();
						}
					}
				}
			}

			@Override
			public void columnAdded(TableColumnModelEvent e) {

			}
		});


	}

	TreePath test ;

	private void setupTree() {
		final JTree tree = getTree();
		tree.setPreferredSize(null);
		tree.setExpandsSelectedPaths(true);

		tree.addTreeExpansionListener(new TreeExpansionListener() {
			//  Keep a running list of expended node so 
			// we can re-expand when the model is rebuilt.
			@Override
			public void treeExpanded(TreeExpansionEvent event) {
				TreePath path = event.getPath();
				if( path != null) {
					expandedSet.add(path);
					if( test == null ) {
						test = path;
					}
				}

			}


			@Override
			public void treeCollapsed(TreeExpansionEvent event) {
				TreePath path = event.getPath();
				if( path != null) {
					expandedSet.remove(path);
				}

			}
		});



		tree.addTreeWillExpandListener(new TreeWillExpandListener() {
			public void treeWillCollapse(TreeExpansionEvent event)	throws ExpandVetoException {

			}


			public void treeWillExpand(final TreeExpansionEvent event) throws ExpandVetoException {
				TreePath path = event.getPath();
				Object lastNode = path.getLastPathComponent();

				// already has children ?
				if ( ((FileSourceTreeNode)lastNode).getChildCount()>0  ) {
					return;
				}

				FileSourceTreeLoadingWorking worker = new FileSourceTreeLoadingWorking(( FileSourceTreeNode )lastNode, path, (JTree) event.getSource());
				worker.execute();


			}
		});

		tree.addTreeSelectionListener(new TreeSelectionListener() {

			public void valueChanged(TreeSelectionEvent event) {

				final TreePath sel = tree.getSelectionPath();
				if( sel != null ) {
					Object obj = sel.getLastPathComponent();
					if( obj != null ) {
						if( obj instanceof FileSourceTreeNode) {

							currentNode = ((FileSourceTreeNode)obj);

							if( !tree.isExpanded(sel)) {
								tree.expandPath(sel);
								tree.scrollPathToVisible(sel);
								importok = true;

							} else {
								setTableModel(currentNode.dir);
							}
							FileSource currentDir = currentNode.getDir();
							try {
								setTitle(currentDir.getTitle());
							} catch (IOException e) {
								setTitle(e.getMessage());
							}
							setStatus(currentDir);
							recordVisit(currentDir);

						}						
					}
				}

			}
		});

		tree.setCellRenderer(new DefaultTreeCellRenderer() {
			private static final long serialVersionUID = 1L;
			// folders in the theme's colors
			private Icon closedIcon = FileTableModel.dirIcon;
			private Icon notReadableIcon = FileTableModel.dirIconNoRead;
			private Icon openIcon = new us.bringardner.swing.gradient.FolderIcon(20, us.bringardner.swing.gradient.FolderIcon.Kind.OPEN);
			private Icon emptyIcon = closedIcon;


			public Component getTreeCellRendererComponent(JTree tree,Object value, boolean selected, boolean expanded,boolean isLeaf, int row, boolean focused) {
				Component c = super.getTreeCellRendererComponent(tree, value,selected, expanded, isLeaf, row, focused);
				boolean readable = true;
				if (value instanceof FileSourceTreeNode) {
					FileSourceTreeNode node = (FileSourceTreeNode) value;
					readable = node.readable;
					if( !readable) {
						this.setEnabled(false);
					} else {
						this.setEnabled(true);
					}					
				}

				if (expanded) {
					setIcon(openIcon);
				} else {
					if( !isLeaf) {
						setIcon(readable? closedIcon:notReadableIcon);
					} else {
						setIcon(readable? emptyIcon:notReadableIcon);
					}
				}
				return c;
			}
		});

		TreeSelectionModel tsm = tree.getSelectionModel();

		tree.getSelectionModel().addTreeSelectionListener((e)->{

			TreePath[] paths =tsm.getSelectionPaths();
			if( paths !=null && paths.length>0) {
				for(TreePath path : paths) {
					Object comp = path.getLastPathComponent();
					if (comp instanceof FileSourceTreeNode) {
						FileSourceTreeNode file = (FileSourceTreeNode) comp;
						if(! file.readable) {
							tsm.removeSelectionPath(path);
						}
					}
				}
			}			
		});

		tree.setExpandsSelectedPaths(true);
		//tree.setDragEnabled(true);
		//tree.setTransferHandler(handler);
		tree.addMouseListener(new MouseAdapter() {


			public void mouseClicked(MouseEvent evt) {
				try {


					if( evt.getButton() == 3) {
						TreePath[] sel = tree.getSelectionPaths();
						TreePath touched = tree.getPathForLocation(evt.getX(), evt.getY());
						boolean all = false;
						if( sel != null && touched !=null) {
							for(int idx=0; idx< sel.length; idx++ ) {
								if( touched.equals(sel[idx])) {
									all = true;
									break;
								}
							}
						}
						if( !all ) {
							setSelectionPath(touched);
						}
						actionTarget = getSelectedFromTree();
						if( actionTarget.files.size() > 0 ) {
							popup.removeAll();
							checkForClipboardContent();

							for(FileSource file : actionTarget.files) {
								if(itemPaste.isEnabled() && file.canWrite() ) {
									popup.add(itemPaste);								 
								} 
								try {
									buildPopupFor(file);
								} catch (IOException e) {
									e.printStackTrace();
								}
							}
							popupComponent = evt.getComponent();
							popup.show(evt.getComponent(), evt.getX(), evt.getY());
						}
					} 

				} catch (Exception e) {
					showError("", e);
				}
			}
		});
		tree.setSelectionRow(0);
	}

	private void setRowSize() {
		JTable table = getTable();
		Font font = table.getFont();
		FontMetrics m = table.getFontMetrics(font);
		int h = (int)(m.getHeight());
		table.setRowHeight(h);
		JTree tree = getTree();
		tree.setRowHeight(h);
		getCopyProgressPanel().setRowSize(h);
	}

	protected void buildPopupFor(FileSource file) throws IOException {
		// assume removeAll and set paste is done ahead of time
		List<JMenuItem> tmp = new ArrayList<>();
		if( AppBundles.isAppBundle(file) ) {
			// an application: opened, copied or deleted as a file is, and not a folder to make a folder in
			if( file.canRead()) {
				tmp.addAll(appReadMenus);
			}
			if( file.canWrite()) {
				tmp.addAll(appWriteMenus);
			}
		} else if( file.isFile()) {
			if( file.canRead()) {
				tmp.addAll(fileReadMenus);
			}
			if( file.canWrite()) {
				tmp.addAll(fileWriteMenus);
			}
		} else {
			// every dir gets this because I don't know how to tell 
			// if the user has mkdir rights
			tmp.add(itemNewFolder);
			if( file.canRead()) {
				tmp.addAll(dirReadMenus);
			}
			if( file.canWrite()) {
				tmp.addAll(dirWriteMenus);
			} 
			tmp.add(favoriteItemFor(file));
		}
		// Expand for an archive, Compress for anything else (not a root: there is nowhere beside it to put the result)
		if( file.canRead() && file.getParentFile() != null ) {
			boolean several = popupSelection != null && popupSelection.files.size() > 1
					&& actionTarget != null && popupSelection.source == actionTarget.source;
			itemCompress.setText(several ? "Compress "+popupSelection.files.size()+" Items to Zip" : "Compress to Zip");
			tmp.add(ArchiveActions.isArchive(file) ? itemExpand : itemCompress);
		}
		for(JMenuItem mi : tmp) {
			if( mi == null ) {
				continue;   // (Open With, Edit, Print... are only made where the desktop supports them)
			}
			// just in case it's already there so we don't have two of a menu
			popup.remove(mi);
			popup.add(mi);
		}
	}

	protected boolean isRoot(FileSource file) throws IOException {
		String path = file.getAbsolutePath();
		for(FileSource root : factory.listRoots()) {
			if( root.getAbsolutePath().equals(path)) {
				return true;
			}
		}
		return false;
	}

	protected boolean isReadable(FileSource dir) {
		boolean ret = true;
		try {
			ret = dir.canRead();
			if( ret) {
				FileSource link = dir.getLinkedTo();
				if( link != null) {
					ret = !FileTableCellRenderer.loops(dir, link);
				}
			}
		} catch (Throwable e) {
		}

		return ret;
	}

	/** The host in a factory title such as sftp://user@host:22: after "://", past any user name, up to a port, path or space. */
	private static final java.util.regex.Pattern HOST_IN_TITLE = java.util.regex.Pattern.compile("://(?:[^@/\\s]*@)?([^:/\\s]+)");

	/**
	 * The window title: the current path, and for a remote window (any factory but the local default) the
	 * host first (e.g. myhost), so windows on different hosts can be told apart. A factory whose title names
	 * no host (an archive, memory) puts its own title first instead.
	 */
	protected String titleFor(FileSource dir) {
		String path = dir.getAbsolutePath();
		FileSourceFactory f = factory;
		if( f == null || f.equals(FileSourceFactory.getDefaultFactory()) ) {
			return path;
		}
		String title = f.getTitle();
		if( title == null || title.isEmpty() ) {
			return path;
		}
		java.util.regex.Matcher m = HOST_IN_TITLE.matcher(title);
		return (m.find() ? m.group(1) : title)+" "+path;
	}

	protected void setStatus( FileSource dir) {
		JPanel status = getStatusPanel();
		status.removeAll();
		setTitle(titleFor(dir));
		ActionListener goTo = new ActionListener() {


			public void actionPerformed(ActionEvent e) {
				Object obj = e.getSource();
				if (obj != null && obj instanceof FileSource) {
					goToFolder((FileSource) obj);
				}				
			}
		};

		// One click up to the enclosing folder (the drop-downs below pick any folder on the path)
		JButton up = new JButton("\u2191");
		up.setToolTipText("Up one folder");
		up.setFocusable(false);
		FileSource parent = null;
		try {
			parent = dir.getParentFile();
		} catch (IOException e) {
		}
		final FileSource upTo = parent;
		up.setEnabled(upTo != null);
		up.addActionListener(e->goTo.actionPerformed(new ActionEvent(upTo, ActionEvent.ACTION_PERFORMED, "up")));
		status.add(up);
		status.add(new FileComboBoxPanel(dir,goTo));
		status.updateUI();

	}

	/** Shows a folder: finds it in the tree, selects it and loads it. */
	private void goToFolder(FileSource f) {
		findInTree(f, path->{
			if( path != null ) {
				FileSourceTreeNode lastNode = (FileSourceTreeNode) path.getLastPathComponent();
				FileSourceTreeLoadingWorking worker = new FileSourceTreeLoadingWorking(lastNode, path, getTree());
				worker.execute();
			}
		});
	}

	/** The folders this window has shown, oldest first, and which of them is shown now. */
	private final List<FileSource> history = new ArrayList<>();
	private int historyAt = -1;
	private static final int HISTORY_SIZE = 100;

	/**
	 * Notes that a folder is shown. Going back or forward has already moved historyAt to the
	 * folder, so arriving there changes nothing; any other folder drops what was ahead of the
	 * one shown and goes on the end.
	 */
	private void recordVisit(FileSource dir) {
		if( dir == null || (historyAt >= 0 && dir.equals(history.get(historyAt))) ) {
			return;
		}
		while( history.size() > historyAt + 1 ) {
			history.remove(history.size() - 1);
		}
		history.add(dir);
		if( history.size() > HISTORY_SIZE ) {
			history.remove(0);
		}
		historyAt = history.size() - 1;
	}

	/** Go > Back (by) steps: the folder shown before (negative) or after (positive) this one. */
	private void goInHistory(int by) {
		int to = historyAt + by;
		if( to >= 0 && to < history.size() ) {
			historyAt = to;
			goToFolder(history.get(to));
		}
	}

	/** The folders kept in Go > Favorites (shared by every window). */
	private final Favorites favorites = new Favorites(pref, new SavedConnections(savedConnectionsFolder()));

	/** The folder of saved connections, which fsh's connect -save shares (see SavedConnections). */
	private static FileSource savedConnectionsFolder() {
		try {
			return FileSourceFactory.fileProxyFactory.createFileSource(SavedConnections.folderPath(null));
		} catch (IOException e) {
			throw new IllegalStateException("Can't reach the folder of saved connections", e);
		}
	}

	/**
	 * Go > Favorites: shows a favorite. A folder on this computer, in a window on this computer, is
	 * shown in the window; any other opens in a new window, as Recent Files does.
	 */
	private void openFavorite(Favorites.Favorite favorite) {
		RecentFile entry = favorite.getEntry();
		try {
			FileSource dir = recentFiles != null ? recentFiles.openEntry(entry) : entry.open((e, name)->null);
			if( dir == null ) {
				return;   // a password wasn't given
			}
			if( !dir.isDirectory() ) {
				MessageDialog.showErrorDialog(entry.getLabel() + " is no longer a folder.", "Favorites");
			} else if( entry.isLocal() && factory instanceof FileProxyFactory ) {
				goToFolder(dir);
			} else {
				openRecent(dir);
			}
		} catch (IOException e) {
			showError("Can't open " + entry.getLabel(), e);
		}
	}

	/**
	 * Adds a folder to Favorites: asks for the name (suggesting one), then what to do with a secret
	 * the connection holds, and nothing is saved if either is cancelled.
	 */
	private void addFavorite(FileSource dir) {
		try {
			String name = favorites.suggestName(dir);
			do {
				Object answer = javax.swing.JOptionPane.showInputDialog(getFrame(),
						"Name this favorite (fsh connects it with \"connect NAME\"):", "Add to Favorites",
						javax.swing.JOptionPane.QUESTION_MESSAGE, null, null, name);
				if( answer == null ) {
					return;
				}
				name = answer.toString().trim();
				String problem = SavedConnections.checkName(name);
				if( problem == null ) {
					break;
				}
				javax.swing.JOptionPane.showMessageDialog(getFrame(), problem, "Add to Favorites", javax.swing.JOptionPane.WARNING_MESSAGE);
			} while( true );
			favorites.add(name, dir, new FavoritesAsker(this::getFrame));
		} catch (SavedConnections.SaveRefused e) {
			if( !"nothing was saved".equals(e.getMessage())) {
				showError("Can't add the favorite", e);
			}
		} catch (IOException e) {
			showError("Can't save the favorites", e);
		}
	}

	/** The right-click item that adds a folder to Favorites, or takes it out if it is there. */
	private JMenuItem favoriteItemFor(FileSource dir) {
		boolean isFavorite = false;
		try {
			isFavorite = favorites.contains(dir);
		} catch (IOException e) {
			// offered as an add
		}
		final boolean remove = isFavorite;
		JMenuItem item = new JMenuItem(remove ? "Remove from Favorites" : "Add to Favorites");
		item.addActionListener(e->{
			if( remove ) {
				try {
					favorites.remove(dir);
				} catch (IOException ex) {
					showError("Can't save the favorites", ex);
				}
			} else {
				addFavorite(dir);
			}
		});
		return item;
	}

	/** Go > Home: your home folder on this computer; on a remote session, the folder it signs in to. */
	private void actionGoHome() {
		try {
			FileSource home = factory instanceof FileProxyFactory
					? factory.createFileSource(System.getProperty("user.home"))
					: factory.getCurrentDirectory();
			if( home != null ) {
				goToFolder(home);
			}
		} catch (IOException e) {
			showError("Can't go to the home folder", e);
		}
	}

	/** Go > Go to Folder...: asks for a path and shows that folder. */
	private void actionGoToFolder() {
		String start = currentNode == null || currentNode.getDir() == null ? "" : currentNode.getDir().getAbsolutePath();
		String path = MessageDialog.showInputDialog("Type the folder to go to", "Go to Folder", start);
		if( path == null || path.trim().isEmpty() ) {
			return;
		}
		try {
			FileSource dir = factory.createFileSource(path.trim());
			if( dir != null && dir.isDirectory() ) {
				goToFolder(dir);
			} else {
				MessageDialog.showErrorDialog("Not a folder: " + path.trim(), "Go to Folder");
			}
		} catch (IOException e) {
			showError("Can't go to " + path.trim(), e);
		}
	}

	/** The folder that holds the one shown, or null at the top. */
	private FileSource enclosingFolder() {
		try {
			return currentNode == null || currentNode.getDir() == null ? null : currentNode.getDir().getParentFile();
		} catch (IOException e) {
			return null;
		}
	}

	public static TreePath getPath(TreeNode treeNode) {
		List<Object> nodes = new ArrayList<Object>();
		if (treeNode != null) {
			nodes.add(treeNode);
			treeNode = treeNode.getParent();
			while (treeNode != null) {
				nodes.add(0, treeNode);
				treeNode = treeNode.getParent();
			}
		}

		return nodes.isEmpty() ? null : new TreePath(nodes.toArray());
	}

	/**
	 * The nodes for a folder's sub folders, sorted, without the hidden ones
	 * unless they're shown; none if it can't be opened. Lists the folder: it
	 * may be slow and can run on any thread. It doesn't touch the tree.
	 */
	List<FileSourceTreeNode> childNodes(FileSourceTreeNode node) throws IOException {
		List<FileSourceTreeNode> ret = new ArrayList<>();
		if( !node.isTraversable() ) {
			return ret;
		}
		FileSource[] kids = node.dir.listFiles();
		if( kids != null) {
			Arrays.sort(kids, new Comparator<FileSource>() {
				@Override
				public int compare(FileSource o1, FileSource o2) {
					return o1.getName().compareToIgnoreCase(o2.getName());
				}
			});
			for(FileSource kid : kids) {
				if( kid.isDirectory()) {
					boolean hide = kid.isHidden() || kid.getName().startsWith(".");
					if( showHidden || !hide) {
						ret.add(new FileSourceTreeNode(kid));
					}
				}
			}
		}
		return ret;
	}

	/** Selects (and opens) folder f in the tree, once its path has been found; see findInTree. */
	public void selectInTree(FileSource f) {
		findInTree(f, this::setSelectionPath);
	}

	/**
	 * Finds the tree path of folder f, loading the folders on the way that
	 * haven't been opened yet, and gives it to 'then' on the event thread
	 * (null if f isn't under the tree's root). The folders are listed in the
	 * background: buildTreePath lists them on the calling thread, which on the
	 * event thread froze the window for each folder on a remote path.
	 */
	public void findInTree(FileSource f, java.util.function.Consumer<TreePath> then) {
		new SwingWorker<Object, Object>() {
			/** f and its parents, the top one first. */
			private final List<FileSource> chain = new ArrayList<>();
			/** The nodes loaded here, by the folder they belong to. */
			private final Map<FileSourceTreeNode, List<FileSourceTreeNode>> loaded = new HashMap<>();

			@Override
			protected Object doInBackground() throws Exception {
				for(FileSource p = f; p != null; p = p.getParentFile()) {
					chain.add(0, p);
				}
				FileSourceTreeNode[] from = new FileSourceTreeNode[1];
				int[] at = new int[1];
				SwingUtilities.invokeAndWait(()->{
					at[0] = walk(chain, null, from);
				});
				// load each folder on the way that hasn't been opened, down to f
				FileSourceTreeNode node = from[0];
				for(int idx = at[0]; node != null && idx < chain.size()-1; idx++) {
					List<FileSourceTreeNode> kids = childNodes(node);
					loaded.put(node, kids);
					node = null;
					for(FileSourceTreeNode k : kids) {
						if( k.dir.equals(chain.get(idx+1))) {
							node = k;
						}
					}
				}
				return null;
			}

			@Override
			protected void done() {
				TreePath path = null;
				try {
					get();
					FileSourceTreeNode[] found = new FileSourceTreeNode[1];
					if( walk(chain, loaded, found) == chain.size()-1 && found[0] != null ) {
						path = getPath(found[0]);
					}
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				} catch (java.util.concurrent.ExecutionException e) {
					showError("Finding "+f.getAbsolutePath(), e.getCause());
				}
				then.accept(path);
			}
		}.execute();
	}

	/**
	 * Follows 'chain' (a folder and its parents, the top one first) down the
	 * tree from its root, through the nodes already loaded; with 'loaded',
	 * adds those nodes to the folders that haven't been loaded first. Event
	 * thread; never lists a folder.
	 *
	 * @param last set to the last node reached (null if the root isn't on the chain)
	 * @return the index in 'chain' of that node
	 */
	private int walk(List<FileSource> chain, Map<FileSourceTreeNode, List<FileSourceTreeNode>> loaded, FileSourceTreeNode[] last) {
		FileSourceTreeNode node = (FileSourceTreeNode) getTree().getModel().getRoot();
		last[0] = null;
		int idx = chain.indexOf(node.dir);
		if( idx < 0 ) {
			return -1;
		}
		last[0] = node;
		while( idx < chain.size()-1 ) {
			if( !node.childrenLoaded() ) {
				List<FileSourceTreeNode> kids = loaded == null ? null : loaded.get(node);
				if( kids == null ) {
					return idx;
				}
				node.addAll(kids);
				((DefaultTreeModel) getTree().getModel()).nodeStructureChanged(node);
			}
			FileSourceTreeNode next = null;
			for(int k = 0; k < node.getChildCount(); k++) {
				TreeNode t = node.getChildAt(k);
				if( t instanceof FileSourceTreeNode && ((FileSourceTreeNode) t).dir.equals(chain.get(idx+1))) {
					next = (FileSourceTreeNode) t;
					break;
				}
			}
			if( next == null ) {
				return idx;
			}
			node = next;
			last[0] = node;
			idx++;
		}
		return idx;
	}

	public FileSourceTreeNode findNode(FileSource file) throws IOException {
		FileSource parent = file.getParentFile();
		if( parent == null ) {
			FileSourceTreeNode tmp = (FileSourceTreeNode) getTree().getModel().getRoot();
			if( tmp.dir.equals(file)) {
				return tmp;
			}
			return null;   // above the tree's root
		}
		//  this is my parent node so my node MUST be a child of it
		FileSourceTreeNode pnode = findNode(parent);
		if( pnode !=null ) {
			Vector<TreeNode> e = pnode.getChildren();
			if( e != null ) {
				for(TreeNode node : e) {
					if (node instanceof FileSourceTreeNode) {
						FileSourceTreeNode tn = (FileSourceTreeNode) node;
						if( tn.dir.equals(file)) {
							return tn;
						}		
					}
				}
			}
		}


		return null;
	}

	public TreePath  buildTreePath(FileSource f) throws IOException {
		FileSourceTreeNode node= findNode(f);
		if( node !=null ) {
			return getPath(node);
		}

		return null;
	}

	private void setupMenu() {

		getTestButton().addActionListener((e)->{
			if( test !=null ) {
				TreePath path = test;
				Object last = path.getLastPathComponent();
				System.out.println("cls="+last.getClass());
				setSelectionPath(test);
			}
		});
		getTestButton().setVisible(false);

		getShowHidden().setSelected(showHidden);
		getShowHidden().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				JCheckBoxMenuItem src = (JCheckBoxMenuItem) e.getSource();
				showHidden = src.isSelected();

				refreshAll();
			}
		});

		getShowExtention().setSelected(showExtention);
		getShowExtention().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				JCheckBoxMenuItem src = (JCheckBoxMenuItem) e.getSource();
				showExtention = src.isSelected();
				refreshAll();
			}
		});

		getMntmLocalBrowser().addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						try {
							FileSourceViewer window = new FileSourceViewer();
							window.setup(FileSourceFactory.getDefaultFactory(),true);
							window.cascadeFrom(FileSourceViewer.this);
							window.show();
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				});				
			}
		});

		if( FileSourceFactory.getRegisterdFactories().length > 1 ) {
			getMntmRemoteBrowser().addActionListener(new ActionListener() {


				public void actionPerformed(ActionEvent arg0) {
					FactoryPropertiesDialog dialog = new FactoryPropertiesDialog();
					// starts with the last session that connected (its password only as an @keychain: name)
					LastConnectionSettings last = new LastConnectionSettings();
					FileSourceFactory start = last.restore();
					dialog.showDialog(start != null ? start : new MemoryFileSourceFactory());
					if( !dialog.isCancel() ) {
						FileSourceFactory f = dialog.getFactory();
						FileSourceViewer b = new FileSourceViewer();
						try {
							b.setup(f,true);
							last.remember(f);
							b.cascadeFrom(FileSourceViewer.this);
							b.show();
						}catch(Exception ex) {
							MessageDialog.showErrorDialog( ex.getMessage(), f.getTitle());
							try {
								f.disConnect();
							} catch (Exception e) {
							}
						}
					}
				}
			});
		} else {
			// only 1 factory means there are no remote factories
			getMntmRemoteBrowser().setEnabled(false);
		}

		getMntmExit().addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				MessageDialog dialog = new MessageDialog();
				Response respone = dialog.showWarningDialog("Are you sure you want to close all windows and quit?");

				if( respone == Response.Yes) {
					System.exit(0);
				}
			}
		});

		// Help > About (the Desktop about handler exists only on macOS)
		getMntmAbout().addActionListener((e)->{
			AboutFrame frame = new AboutFrame();
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
		});

		JMenuItem terminal = getMntmTerminal();
		//getMnNew().remove(terminal);
		terminal.addActionListener((e)->{
			actionOpenTerminal(null);
		});

		getMntmClose().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				FileSourceViewer.disposeFrame(id);
			}
		});

		// Options > Appearance...: the font and colors (on macOS, Preferences opens it too)
		getMntmFont().addActionListener((e)->actionAppearance(getFrame()));

		getMntmSearch().addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				if (currentNode == null || currentNode.getDir() instanceof RootFile ) {
					MessageDialog.showMessageDialog("Please select a directory to search", "");
					return;
				}
				FileSource dir = currentNode.getDir();
				SearchFrame ff = new SearchFrame(dir, FileSourceViewer.this);
				ff.setVisible(true);
			}
		});


		getMntmStartLocation().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {				
				actionSetStartLocation();
			}
		});


	}

	/** The application's name: the macOS application menu and Help > About show it. */
	static final String APP_NAME = AppName.get();

	/**
	 * The standard menus (File, Edit, View, Window, Help, and About, Settings and Quit where the
	 * platform has them), made of the viewer's own items:
	 * <ul>
	 * <li>File: New Window, New Remote Session..., New Terminal, Close, Set Start Directory...
	 * <li>Edit: Find...
	 * <li>View: Show Hidden Files, Show File Extensions (the same settings as the toolbar's menu),
	 * Refresh
	 * <li>Go: Back, Forward, Up, Home, Favorites, Recent Files, Go to Folder...
	 * </ul>
	 */
	private void installStandardMenus() {
		JMenuBar old = getMenuBar();
		java.awt.Container parent = old.getParent();
		if( parent != null ) {
			parent.remove(old);
			parent.revalidate();
		}
		StandardMenus menus = new StandardMenus(APP_NAME).about(FileSourceViewer::showAbout)
				.settings(()->actionAppearance(getFrame())).quit(FileSourceViewer::okToQuit);

		menus.file.add(menuItem(getMntmLocalBrowser(), "New Window", StandardMenus.keys(KeyEvent.VK_N, 0)));
		// (no shortcut: Shift-Shortcut-N is New Folder, as in Finder)
		menus.file.add(menuItem(getMntmRemoteBrowser(), "New Remote Session...", null));
		menus.file.add(menuItem(getMntmTerminal(), "New Terminal", StandardMenus.keys(KeyEvent.VK_T, StandardMenus.ALT)));
		menus.file.add(StandardMenus.item("New Folder...", StandardMenus.keys(KeyEvent.VK_N, StandardMenus.SHIFT),
				()->{
					actionTarget = currentFolder();
					newFolder(null);
				}));
		menus.file.addSeparator();
		menus.file.add(StandardMenus.item("Open", StandardMenus.keys(KeyEvent.VK_O, 0), ()->forSelectedFiles(true, this::open)));
		menus.file.add(StandardMenus.item("Open With...", ()->forSelectedFiles(false, this::openWith)));
		menus.file.add(StandardMenus.item("Edit", StandardMenus.keys(KeyEvent.VK_E, 0), ()->forSelectedFiles(false, this::edit)));
		menus.file.add(StandardMenus.item("Edit With...", ()->forSelectedFiles(false, this::editWith)));
		if( Printing.isAvailable() ) {
			menus.file.add(StandardMenus.item("Print", ()->forSelectedFiles(false, this::print)));
		}
		menus.file.addSeparator();
		menus.file.add(StandardMenus.item("Start Here Next Time", this::startHereNextTime));
		menus.file.add(menuItem(getMntmStartLocation(), "Set Start Directory...", null));
		menus.file.addSeparator();
		menus.file.add(menuItem(getMntmClose(), "Close", StandardMenus.keys(KeyEvent.VK_W, 0)));

		// Edit: on the files selected in the list (or the tree, if it has the
		// focus); Paste into the folder selected, or the one shown
		// (in a text field, Copy, Paste and Delete are the field's: on macOS the menu bar sees the keys first)
		menus.edit.add(StandardMenus.item("Copy", StandardMenus.keys(KeyEvent.VK_C, 0), ()->{
			if( focusedText() != null ) {
				focusedText().copy();
				return;
			}
			actionTarget = menuSelection();
			copyActionSet();
		}));
		menus.edit.add(StandardMenus.item("Paste", StandardMenus.keys(KeyEvent.VK_V, 0), ()->{
			if( focusedText() != null ) {
				focusedText().paste();
				return;
			}
			actionTarget = pasteTarget();
			pasteToActionSet();
		}));
		menus.edit.addSeparator();
		menus.edit.add(StandardMenus.item("Rename...", javax.swing.KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0), ()->{
			actionTarget = menuSelection();
			renameActionSet();
		}));
		menus.edit.add(StandardMenus.item("Delete", javax.swing.KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0), ()->{
			javax.swing.text.JTextComponent text = focusedText();
			if( text != null ) {
				javax.swing.Action a = text.getActionMap().get(javax.swing.text.DefaultEditorKit.deleteNextCharAction);
				if( a != null ) {
					a.actionPerformed(new ActionEvent(text, ActionEvent.ACTION_PERFORMED, "delete"));
				}
				return;
			}
			actionTarget = menuSelection();
			deletActionSet();
		}));
		menus.edit.addSeparator();
		menus.edit.add(menuItem(getMntmSearch(), "Find...", StandardMenus.keys(KeyEvent.VK_F, 0)));

		// the toolbar's menu has these too: the same settings, so either changes both
		JCheckBoxMenuItem hidden = new JCheckBoxMenuItem("Show Hidden Files");
		hidden.setModel(getShowHidden().getModel());
		JCheckBoxMenuItem extensions = new JCheckBoxMenuItem("Show File Extensions");
		extensions.setModel(getShowExtention().getModel());
		menus.view.add(hidden);
		menus.view.add(extensions);
		menus.view.addSeparator();
		menus.view.add(StandardMenus.item("Refresh", KeyEvent.VK_R, this::refreshAll));

		// Go: where to go from here, as in Finder
		JMenu go = new JMenu("Go");
		JMenuItem up = StandardMenus.item("Up", StandardMenus.keys(KeyEvent.VK_UP, 0), ()->{
			FileSource above = enclosingFolder();
			if( above != null ) {
				goToFolder(above);
			}
		});
		JMenuItem back = StandardMenus.item("Back", StandardMenus.keys(KeyEvent.VK_OPEN_BRACKET, 0), ()->goInHistory(-1));
		JMenuItem forward = StandardMenus.item("Forward", StandardMenus.keys(KeyEvent.VK_CLOSE_BRACKET, 0), ()->goInHistory(1));
		go.add(back);
		go.add(forward);
		go.add(up);
		go.add(StandardMenus.item("Home", StandardMenus.keys(KeyEvent.VK_H, StandardMenus.SHIFT), this::actionGoHome));
		go.addSeparator();
		go.add(new FavoritesMenu(favorites, ()->currentNode == null ? null : currentNode.getDir(),
				this::openFavorite, this::addFavorite, e->showError("Can't save the favorites", e)));
		try {
			recentFiles = new RecentFileMenu(pref);
			recentFiles.addActionListener(e->openRecent(e.getSource()));
			go.add(recentFiles);
		} catch (IOException e) {
			// the menu is a convenience: the viewer works without it
		}
		go.addSeparator();
		go.add(StandardMenus.item("Go to Folder...", StandardMenus.keys(KeyEvent.VK_G, StandardMenus.SHIFT), this::actionGoToFolder));
		go.addMenuListener(new javax.swing.event.MenuListener() {
			public void menuSelected(javax.swing.event.MenuEvent e) {
				back.setEnabled(historyAt > 0);
				forward.setEnabled(historyAt >= 0 && historyAt < history.size() - 1);
				up.setEnabled(enclosingFolder() != null);
			}
			public void menuDeselected(javax.swing.event.MenuEvent e) {
			}
			public void menuCanceled(javax.swing.event.MenuEvent e) {
			}
		});

		menus.install(getFrame(), go);
	}

	private RecentFileMenu recentFiles;
	/** The folder a window opened from Recent Files starts in, instead of the saved start folder. */
	private FileSource startAt;
	/** The folder this window started in (its home or saved start location), once the tree has loaded */
	private volatile FileSource startFolder;

	/** The text field with the focus, if one has it. */
	private static javax.swing.text.JTextComponent focusedText() {
		java.awt.Component f = java.awt.KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();
		return f instanceof javax.swing.text.JTextComponent ? (javax.swing.text.JTextComponent) f : null;
	}

	/** The files selected: in the tree if it has the focus, otherwise in the list. */
	private ActionContext menuSelection() {
		java.awt.Component focus = java.awt.KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();
		if( focus != null && SwingUtilities.isDescendingFrom(focus, getTree()) ) {
			return getSelectedFromTree();
		}
		return getSelectedFromTable();
	}

	/** The folder shown. */
	private ActionContext currentFolder() {
		List<FileSource> list = new ArrayList<>();
		if( currentNode != null && currentNode.getDir() != null ) {
			list.add(currentNode.getDir());
		}
		return new ActionContext(getTable(), list);
	}

	/** Where Paste puts the files: the one folder selected, or the folder shown. */
	private ActionContext pasteTarget() {
		ActionContext sel = menuSelection();
		try {
			if( sel.files.size() == 1 && sel.files.get(0).isDirectory() && !AppBundles.isAppBundle(sel.files.get(0)) ) {
				return sel;
			}
		} catch (IOException e) {
			// the folder shown, then
		}
		return currentFolder();
	}

	/** Runs an action on each file selected in the list (and, if asked, opens a folder selected). */
	private void forSelectedFiles(boolean foldersToo, java.util.function.Consumer<FileSource> action) {
		try {
			for(FileSource f : getSelectedFromTable().files) {
				if( f.isDirectory() ) {
					if( foldersToo ) {
						selectInTree(f);
						return;
					}
				} else {
					action.accept(f);
				}
			}
		} catch (Exception e) {
			showError("", e);
		}
	}

	/** File > Start Here Next Time: the folder shown is where the viewer starts, for this kind of file system. */
	private void startHereNextTime() {
		if( currentNode != null && currentNode.getDir() != null && !(currentNode.getDir() instanceof RootFile) ) {
			pref.put(preferenceKey(PREF_START_LOCATION, factory.getTypeId()), currentNode.getDir().getAbsolutePath());
		}
	}

	/** Recent Files: a folder opens in a new window; a file, in a new window on its folder. */
	private void openRecent(Object opened) {
		if( !(opened instanceof FileSource) ) {
			return;
		}
		FileSource file = (FileSource) opened;
		try {
			FileSource dir = file.isDirectory() ? file : file.getParentFile();
			FileSourceViewer window = new FileSourceViewer();
			window.startAt = dir;
			window.setup(file.getFileSourceFactory(), true);
			window.cascadeFrom(this);
			window.show();
		} catch (IOException e) {
			showError("Can't open "+file.getAbsolutePath(), e);
		}
	}

	/** How far down and to the right a new window sits from the window that opened it. */
	private static final int WINDOW_OFFSET = 30;

	/**
	 * Puts this window the same size as the window that opened it, down and to the right of it,
	 * so the opener's title bar stays visible. A window that would run off the screen goes back
	 * to the screen's top left corner instead.
	 */
	private void cascadeFrom(FileSourceViewer opener) {
		JFrame parent = opener.getFrame();
		JFrame frame = getFrame();
		frame.setSize(parent.getSize());
		GraphicsConfiguration screen = parent.getGraphicsConfiguration();
		Rectangle area = screen.getBounds();
		Insets insets = Toolkit.getDefaultToolkit().getScreenInsets(screen);
		int minX = area.x + insets.left;
		int minY = area.y + insets.top;
		int maxX = area.x + area.width - insets.right;
		int maxY = area.y + area.height - insets.bottom;
		Point at = parent.getLocation();
		int x = at.x + WINDOW_OFFSET;
		int y = at.y + WINDOW_OFFSET;
		if( x + frame.getWidth() > maxX ) {
			x = minX;
		}
		if( y + frame.getHeight() > maxY ) {
			y = minY;
		}
		frame.setLocation(x, y);
	}

	/** One of the viewer's own items, under its standard name and shortcut. */
	private static JMenuItem menuItem(JMenuItem item, String text, javax.swing.KeyStroke keys) {
		item.setText(text);
		item.setAccelerator(keys);
		return item;
	}

	/** Help > About (on macOS, the application menu's About). */
	static void showAbout() {
		AboutFrame frame = new AboutFrame();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	/** Quit (Exit): asks first, as the viewer always has; true to quit. */
	static boolean okToQuit() {
		String question = runningViewers.size() > 1
				? "This will close all of your windows.\nAre you sure you want to quit?"
				: "Are you sure you want to quit?";
		return new MessageDialog().showWarningDialog(question) == Response.Yes;
	}

	protected void actionSetStartLocation() {
		try {
			FileSource dir = currentNode.getDir();
			String prefId = preferenceKey(PREF_START_LOCATION, factory.getTypeId());
			String tmp = pref.get(prefId, null);
			if( tmp != null ) {
				FileSource tmpDir = factory.createFileSource(tmp);
				if( tmpDir.exists() && dir.isDirectory()) {
					dir = tmpDir;
				}
			}


			FileSourceChooserDialog fc = new FileSourceChooserDialog(getFrame());

			if( dir !=null) {
				fc.setSelectedFile(dir);
			}

			fc.setFileSelectionMode(FileSourceChooserDialog.DIRECTORIES_ONLY);
			JFrame frame = getFrame();
			fc.setLocationRelativeTo(frame);
			if( fc.showDialog(frame, "Select") == FileSourceChooserDialog.APPROVE_OPTION) {

				dir = fc.getSelectedFile();
				if( dir != null ) {
					if( dir.exists()) {
						pref.put(prefId, dir.getAbsolutePath());					
					}
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
			showError("", e);
		}
	}

	private void actionOpenTerminal(FileSource cwd) {
		// "exit" in the terminal must close the terminal, not end the viewer's JVM
		Console.exitJvm = false;
		Console console = new Console();

		try {
			if( cwd == null ) {
				// the folder this window started in, else the factory's current one
				cwd = startFolder != null ? startFolder : factory.getCurrentDirectory();
			}
			
			console.startIn(cwd);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		console.start();


	}

	protected void refreshAll()  {
		new Thread(()->{
			String id = preferenceKey(PREF_SHOW_HIDDEN, factory.getTypeId());
			pref.putBoolean(id, showHidden);
			try {
				pref.flush();
			} catch (BackingStoreException e1) {
			}

		}).start();
		try {
			new RootFileSourceTreeLoadingWorking().execute();
		} catch (IOException e) {
			showError("", e);
		}
	}



	private void setKeys(JTree tree, JTable table) {
		clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();

		KeyStroke copy = KeyStroke.getKeyStroke(KeyEvent.VK_C,ActionEvent.CTRL_MASK,false);
		KeyStroke copy2 = KeyStroke.getKeyStroke(KeyEvent.VK_C,ActionEvent.META_MASK,false);
		// Identifying the copy KeyStroke user can modify this
		// to copy on some other Key combination.
		KeyStroke paste = KeyStroke.getKeyStroke(KeyEvent.VK_V,ActionEvent.CTRL_MASK,false);
		KeyStroke paste2 = KeyStroke.getKeyStroke(KeyEvent.VK_V,ActionEvent.META_MASK,false);
		// Identifying the Paste KeyStroke user can modify this
		//to copy on some other Key combination.
		table.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				System.out.println("Table copy");
				copyFromTable();
			}
		},"Copy",copy,JComponent.WHEN_FOCUSED);

		table.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				System.out.println("Table copy2");
				copyFromTable();
			}
		},"Copy2",copy2,JComponent.WHEN_FOCUSED);

		table.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				pasteToTable();
			}
		},"Paste",paste,JComponent.WHEN_FOCUSED);
		table.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				pasteToTable();
			}
		},"Paste2",paste2,JComponent.WHEN_FOCUSED);


		tree.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				copyFromTree();
			}
		},"Copy",copy,JComponent.WHEN_FOCUSED);

		tree.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				copyFromTree();
			}
		},"Copy2",copy2,JComponent.WHEN_FOCUSED);

		tree.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				pasteToTree();
			}
		},"Paste",paste,JComponent.WHEN_FOCUSED);

		tree.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				pasteToTree();
			}
		},"Paste2",paste2,JComponent.WHEN_FOCUSED);


		KeyStroke del = KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0,false);

		table.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				actionTarget = getSelectedFromTable();
				deletActionSet();
			}
		},"Delete",del,JComponent.WHEN_FOCUSED);

		tree.registerKeyboardAction(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				actionTarget = getSelectedFromTree();
				deletActionSet();
			}
		},"Delete",del,JComponent.WHEN_FOCUSED);



	}

	protected void checkForClipboardContent() {
		Transferable t = clipboard.getContents(this);

		if( t != null ) {
			List<FileSource> list = getTransferData(t);
			if( list != null && list.size() > 0) {
				itemPaste.setEnabled(true);
			} else {
				itemPaste.setEnabled(false);
			}

		}
	}



	protected void pasteToActionSet() {
		System.out.println("pasteToActionSet");
		if( actionTarget == null || actionTarget.files.size() == 0 ) {
			System.out.println("no place to paste");
		} else if( actionTarget.files.size() > 1 ) {
			System.out.println("too many paste destination files sz="+actionTarget.files.size());
		} else {
			Transferable t = clipboard.getContents(this);
			if( t != null ) {
				List<FileSource> list = getTransferData(t);
				if( list != null && list.size() > 0) {
					FileSource dst = actionTarget.files.get(0);
					getCopyProgressPanel().setVisible(true);
					getCopyProgressPanel().addCopy(list, dst);

					clipboard.setContents(new Transferable() {
						public DataFlavor[] getTransferDataFlavors() {
							return new DataFlavor[0];
						}

						public boolean isDataFlavorSupported(DataFlavor flavor) {
							return false;
						}

						public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
							throw new UnsupportedFlavorException(flavor);
						}
					},this);

				} else {
					System.out.println("pasteToActionSet No data to paste");
				}
			}
		}
		actionTarget = null;
	}

	@SuppressWarnings("unchecked")
	public List<FileSource> getTransferData(Transferable t) {
		java.util.List<FileSource> files = null;
		try {
			files = (java.util.List<FileSource>)t.getTransferData(FileSourceTransferable.fileSourceFlavor);
		} catch (UnsupportedFlavorException | IOException e) {
		}
		if( files == null) {
			try {
				List<File> l = (java.util.List<File>)t.getTransferData(DataFlavor.javaFileListFlavor);
				if( l != null && l.size() > 0 ) {
					files = new ArrayList<FileSource>();
					for (File f : l) {						
						files.add(FileProxyFactory.fileProxyFactory.createFileSource(f.getCanonicalPath()));
					}
				}
			} catch (UnsupportedFlavorException | IOException e1) {
			}			
		}


		return files;
	}

	protected void copyActionSet() {

		if( actionTarget != null ) {
			if( actionTarget.files.size() > 0 ) {
				clipboard.setContents(createTransferable(actionTarget.files),this);
			}
		}

		actionTarget = null;
	}

	protected void pasteToTree() {
		System.out.println("pasteToTree");
		actionTarget = getSelectedFromTree();
		pasteToActionSet();
	}

	protected void copyFromTree() {
		System.out.println("copyToTree");
		actionTarget = getSelectedFromTree();
		copyActionSet();
	}

	protected void pasteToTable() {
		System.out.println("pasteToTable");
		actionTarget = getSelectedFromTable();
		pasteToActionSet();

	}

	protected void copyFromTable() {
		actionTarget = getSelectedFromTable();
		copyActionSet();
	}

	protected void deletActionSet() {
		if( actionTarget == null || actionTarget.files.isEmpty() ) {
			actionTarget = null;
			return;
		}
		// asked here, one at a time (or for all at once); the deleting is done in the background
		List<FileSource> confirmed = new ArrayList<>();
		try {
			MessageDialog dialog = new MessageDialog();
			boolean doAll = false;
			boolean yes = false;
			boolean multi = actionTarget.files.size()>1;
			for(FileSource f : actionTarget.files) {
				if( !doAll ) {
					String msg = null;
					if( f.isDirectory()) {
						msg = "Are you sure you want to delete this directory\nand all of it's children\n\n"+f.getAbsolutePath();
					} else {
						msg = "Are you sure you want to delete this file?\n\n"+f.getAbsolutePath();
					}
					dialog.setShowAppliesToAll(multi);
					yes = dialog.showWarningDialog(msg)==MessageDialog.Response.Yes;
					doAll = dialog.applyToAll();
				}
				if( yes) {
					confirmed.add(f);
				}
			}
		} catch (IOException e) {
			showError( "Error in delete",e);
		}
		actionTarget = null;
		if( confirmed.isEmpty() ) {
			return;
		}
		String what = confirmed.size() == 1 ? "\u201c"+confirmed.get(0).getName()+"\u201d" : confirmed.size()+" items";
		final int workers = DeleteActions.workersFor(factory);
		runProgressAction("Delete", "Deleting "+what+"\u2026", "Error in delete", progress->{
			DeleteActions.delete(DeleteActions.plan(confirmed), workers, progress);
			return null;
		});
	}

	/** One folder of the tree that Refresh reads again. */
	private static class RefreshedNode {
		final TreePath path;
		final FileSourceTreeNode node;
		/** the folders under it before, or null if it was never listed (nothing to bring up to date) */
		final List<String> known;
		boolean exists;
		List<FileSource> folders;
		/** nodes for the folders that weren't under it before, made in the background */
		final Map<String, FileSourceTreeNode> added = new HashMap<>();

		RefreshedNode(TreePath path, FileSourceTreeNode node) {
			this.path = path;
			this.node = node;
			this.known = node.loadedChildPaths();
		}
	}

	/**
	 * Refresh: reads the folders selected in the tree again, and the table's folder. The folders
	 * are listed in the background (they used to be listed here, on the event thread, which also
	 * failed: making the node of a folder new to the tree waits for the event thread); then the
	 * tree is brought up to date in place: new folders are added, gone ones removed, and what is
	 * open stays open.
	 */
	public void forceRefresh() {
		final JTree tree = getTree();
		final TreePath [] paths = tree.getSelectionPaths();
		final List<RefreshedNode> nodes = new ArrayList<>();
		if( paths != null ) {
			for (TreePath tp : paths) {
				if( tp.getLastPathComponent() instanceof FileSourceTreeNode ) {
					nodes.add(new RefreshedNode(tp, (FileSourceTreeNode) tp.getLastPathComponent()));
				}
			}
		}
		new SwingWorker<Object, Object>() {
			@Override
			protected Object doInBackground() throws Exception {
				for(RefreshedNode r : nodes) {
					r.node.getDir().refresh();
					r.exists = r.node.getDir().exists();
					if( r.exists && r.known != null ) {
						r.folders = r.node.listFolders();
						for(FileSource f : r.folders) {
							String key = f.getAbsolutePath();
							if( !r.known.contains(key) ) {
								r.added.put(key, new FileSourceTreeNode(f));
							}
						}
					}
				}
				return null;
			}

			@Override
			protected void done() {
				try {
					get();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				} catch (java.util.concurrent.ExecutionException e) {
					showError("Error in refresh", e.getCause());
					return;
				}
				DefaultTreeModel model = (DefaultTreeModel) tree.getModel();
				for(RefreshedNode r : nodes) {
					if( !r.exists ) {
						if( r.node.getParent() != null ) {
							model.removeNodeFromParent(r.node);
						}
					} else if( r.folders != null ) {
						// what is open under it stays open: its nodes are kept
						List<TreePath> open = new ArrayList<>();
						java.util.Enumeration<TreePath> e = tree.getExpandedDescendants(r.path);
						if( e != null ) {
							open.addAll(Collections.list(e));
						}
						r.node.setFolders(r.folders, r.added);
						model.nodeStructureChanged(r.node);
						for(TreePath tp : open) {
							tree.expandPath(tp);
						}
					}
				}
				// the selection, of the folders still there; a deleted one's folder in its place
				List<TreePath> still = new ArrayList<>();
				for(RefreshedNode r : nodes) {
					TreePath p = r.exists ? r.path : r.path.getParentPath();
					if( p != null && !still.contains(p) ) {
						still.add(p);
					}
				}
				if( !still.isEmpty() ) {
					tree.setSelectionPaths(still.toArray(new TreePath[0]));
				}
			}
		}.execute();
		reloadTable();
	}

	public void setSelectionPath(TreePath treePath ) {
		if( treePath != null ) {
			JTree tree = getTree();
			tree.setSelectionPath(treePath);
			tree.expandPath(treePath);
			tree.scrollPathToVisible(treePath);			
		}
	}

	protected Transferable createTransferable(List<FileSource> files) {

		Transferable ret = new FileSourceTransferable(files);

		return ret;
	}

	public ActionContext getSelectedFromTable() {
		ArrayList<FileSource> files = new ArrayList<FileSource>();
		JTable table = getTable();
		TableModel m1 = table.getModel();
		if( m1 instanceof FileTableModel) {
			FileTableModel m = (FileTableModel)m1;
			for (int row : table.getSelectedRows()) {
				files.add(m.getFile(table.convertRowIndexToModel(row)));
			}
		}
		return new ActionContext(table,files);
	}

	public ActionContext getSelectedFromTree() {
		ArrayList<FileSource> files = new ArrayList<FileSource>();
		JTree tree = getTree();
		TreePath [] path = tree.getSelectionPaths();
		if( path != null) {
			for (TreePath tp : path) {
				Object node = tp.getLastPathComponent();
				if (node instanceof FileSourceTreeNode) {
					FileSourceTreeNode tn = (FileSourceTreeNode) node;
					files.add(tn.getDir());
				}
			}
		}
		return new ActionContext(tree,files);
	}



	public void showError(final String title, final Throwable e) {
		if( SwingUtilities.isEventDispatchThread()) {

			String msg = "";
			if( e != null ) {
				msg = e.getMessage();
			}
			String t2 = title;
			if( t2 == null ) {
				t2 = "";
			}
			MessageDialog.showErrorDialog(msg, t2);
		} else {
			SwingUtilities.invokeLater(()->showError(title, e));
		}
	}


	public void lostOwnership(Clipboard arg0, Transferable arg1) {
		//Nothing to do...

	}

	public void refreshTableIfNeeded(FileSource file) {
		FileSource target = file;
		try {
			if(target.isFile()) {
				target = file.getParentFile();
			}
			FileTableModel model =  (FileTableModel) getTable().getModel();
			if( model.getDir().equals(target)) {
				final FileSource t2 = target;
				SwingUtilities.invokeLater(()->{
					getTable().setModel(new FileTableModel(t2, showHidden, showExtention));
				});
			}
		} catch (IOException e) {
			showError("", e);
		}
	}

	List<FileSource> getDirList(FileSource dir) throws IOException {
		List<FileSource> ret = new ArrayList<>();
		for(FileSource kid: dir.listFiles()) {
			if( kid.isDirectory()) {
				ret.add(kid);
			}
		}
		return ret;
	}

	/**
	 *   
	 *   
	 * @param dir
	 */
	public FileSourceTreeNode addTreeNode(FileSource dir) {

		try {
			// check if it already exists
			DefaultTreeModel model = (DefaultTreeModel) getTree().getModel();
			FileSourceTreeNode ret = findNode(dir);
			if( ret == null) {
				// not find or create the parent node
				FileSource pdir = dir.getParentFile();
				FileSourceTreeNode pnode = findNode(pdir);

				if( pnode == null ) {
					pnode = addTreeNode(pdir);
				}


				ret = new FileSourceTreeNode(dir);

				FileSource [] kids = dir.listFiles();
				if( kids != null) {
					for(FileSource kid : dir.listFiles()) {
						if( kid.isDirectory()) {
							ret.add(new FileSourceTreeNode(kid));
						}
					}
				}
				final FileSourceTreeNode parent = pnode;
				final FileSourceTreeNode newChild = ret;
				SwingUtilities.invokeAndWait(()->{
					model.insertNodeInto(newChild, parent, parent.getChildCount());
					model.reload(parent);
				});
				// if the parent is the current directory, update it
				FileTableModel m = (FileTableModel) getTable().getModel();
				FileSource cwd = m.getDir();
				if( cwd.equals(pdir)) {
					SwingUtilities.invokeAndWait(()->{
						getTable().setModel(new FileTableModel(pdir, showHidden, showExtention));
					});					
				}				
			} else {
				model.reload(ret.getParent());
			}

			return ret;
		} catch (IOException e) {
			showError("addTreeNode", e);
		} catch (InvocationTargetException e) {
		} catch (InterruptedException e) {
		}


		return null;
	}

	public void updateModelFor(FileSource file)  {
		if( SwingUtilities.isEventDispatchThread()) {
			try {
				if( file.isDirectory()) {
					addTreeNode(file);
				}
				FileTableModel m = (FileTableModel) getTable().getModel();
				FileSource cwd = m.getDir();
				if( cwd.equals(cwd) || cwd.equals(file.getParentFile())) {
					SwingUtilities.invokeLater(()->{
						m.fireTableDataChanged();
					});					
				} 
			} catch (Exception e) {
				showError("", e);
			}
		} else {
			SwingUtilities.invokeLater(()->{
				updateModelFor(file);
			});
		}
	}

	/**
	 * Starts a macOS application: the registry says which application is to be used for it, and the
	 * open command starts that one (open /path/X.app), as Finder does and where Desktop.open() does
	 * not work. The command's own error is shown if it fails.
	 *
	 * @return true if the application was handed to open (false: the command could not be started,
	 *         and the caller opens it another way)
	 */
	private boolean startApplication(File app) {
		String exe = app.getAbsolutePath();
		List<RegData> handlers = IRegistry.getRegistry().getRegisteredHandler(exe, CommandType.Any);
		if( handlers != null && !handlers.isEmpty() && handlers.get(0).path != null ) {
			exe = handlers.get(0).path;
		}
		Process proc;
		try {
			proc = new ProcessBuilder("open", exe).redirectErrorStream(true).start();
		} catch (IOException e) {
			return false;
		}
		Thread t = new Thread(()->{
			try (InputStream in = proc.getInputStream()) {
				String out = new String(in.readAllBytes()).trim();
				int exit = proc.waitFor();
				if( exit != 0 ) {
					SwingUtilities.invokeLater(()->
						MessageDialog.showErrorDialog("Can't open "+app, out.isEmpty() ? "open exited with code "+exit : out));
				}
			} catch (InterruptedException e) {
				proc.destroy();
				Thread.currentThread().interrupt();
			} catch (IOException e) {
				proc.destroy();
			}
		}, "Open "+app.getName());
		t.setDaemon(true);
		t.start();
		return true;
	}

	public void open(FileSource file) {
		// an fsh script on this computer is run by fsh
		if( file instanceof FileProxy && ScriptFiles.isFshScript(file) ) {
			runInFsh(file);
			return;
		}
		if (file instanceof FileProxy) {
			File local = ((FileProxy) file).getTarget();								
			// an application is started by the system's own open command: Desktop.open() fails
			// for it ("Error code -1") where the command works
			if( AppBundles.isAppBundle(file) && startApplication(local) ) {
				return;
			}
			try {
				Desktop.getDesktop().open(local);
			} catch (IOException e) {
				MessageDialog.showErrorDialog(e.getMessage(),"Can't open "+local+"\n"+e);
			}
		} else {
			IRegistry reg = IRegistry.getRegistry();
			List<RegData> list = reg.getRegisteredHandler(file.getAbsolutePath(),CommandType.Viewer);
			if( list == null || list.size()==0) {
				MessageDialog.showMessageDialog("There are no applications registered for "+file, "");
			} else {

				RegData editor = list.get(0); 
				File local1 = new File(getTempDir(),""+System.currentTimeMillis()+file.getName());
				FileSource local;
				try {
					local = FileSourceFactory.getDefaultFactory().createFileSource(local1.getAbsolutePath());					
					if( confirmLargeDownload(file, true) ) { new EditMonitorThread(this, file,local, editor).start(); }					
				} catch (IOException e) {
					showError("", e);
				}

			}
		}

	}



}
