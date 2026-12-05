package fqlite.base;

import fqlite.util.SVGLoader;

import java.awt.AWTException;
import java.awt.SystemTray;
import java.awt.Taskbar;
import java.awt.TrayIcon;
import java.io.*;
import java.net.URL;
import java.nio.file.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import javax.swing.*;

import fqlite.descriptor.TableDescriptor;
import fqlite.export.SQLiteDatabaseCreator;
import fqlite.importer.EtsiXmlImportDialog;
import fqlite.sqlcipher.*;
import fqlite.timemap.LocationWindow;
import fqlite.erm.MermaidHTMLGenerator;
import fqlite.erm.SchemaRetriever;
import fqlite.erm.SchemaToMermaidConverter;
import fqlite.fts.SearchDialog;
import fqlite.location.GPSParser;
import fqlite.location.GeoCoordinate;
import fqlite.nodeql.NodeQlBuilderWindow;
import fqlite.rag.*;
import fqlite.sql.DBManager;
import fqlite.sql.InMemoryDatabase;
import fqlite.sql.QueryableDatabase;
import fqlite.sql.ReadOnlySqliteDatabase;
import fqlite.types.*;
import fqlite.ui.*;
import fqlite.hex.HexViewManager;
import fqlite.viewer.parser.FormatDetector;

/**
 * Main GUI class for FQLite - SQLite Forensic Toolkit.
 * 
 * @author Dirk Pawlaszczyk
 */
public class GUI extends Application {

	/** The single instance of the application. */
	public static GUI instance;

	private Stage stage;
	private Scene scene;
	private SplitPane splitPane;
	private BorderPane rootPane;
	private TreeView<NodeObject> tree;
	private MenuBar menuBar;

	// Menu items - 菜单项（汉化版）
	private MenuItem mntopen;
	private MenuItem cmExport;
	private MenuItem mntmExportDB;
	private MenuItem mntmHTML;
	private MenuItem mntmSchema;
	private MenuItem mntLighthouse;
	private MenuItem mntclose;
	private MenuItem mntmExit;
	private MenuItem mntAbout;
	private MenuItem mntmLog;
	private MenuItem mntmProp;
	private MenuItem mntmSQL;
	private MenuItem mntmHex;
	private MenuItem mntmBinViewer;

	// Database management - 数据库管理
	private DBManager dbManager;
	private Map<String, QueryableDatabase> openDatabases = new ConcurrentHashMap<>();

	// Tree - 树形视图
	private Map<String, NodeObject> nodeMap = new ConcurrentHashMap<>();

	// Hex viewer - 十六进制查看器
	private HexViewManager hexViewManager;

	// LLM/RAG - 大语言模型/检索增强生成
	private LLMWindow llmWindow;

	// Settings - 设置
	private SettingsDialog settingsDialog;

	// Log window - 日志窗口
	private AppLogWindow logWindow;

	// Forensics window - 取证分析窗口
	private ForensicsWindow forensicsWindow;

	// Audit window - 审计窗口
	private AuditWindow auditWindow;

	// Row history window - 行历史窗口
	private RowHistoryWindow rowHistoryWindow;

	// Schema browser - 模式浏览器
	private SchemaBrowser schemaBrowser;

	// Timeline window - 时间线窗口
	private TimelineWindow timelineWindow;

	// Trigger window - 触发器窗口
	private TriggerWindow triggerWindow;

	// Case window - 案件窗口
	private CaseWindow caseWindow;

	// Search dialog - 搜索对话框
	private SearchDialog searchDialog;

	// SQL window - SQL窗口
	private SQLWindow sqlWindow;

	// WAL property panel - WAL属性面板
	private WALPropertyPanel walPropertyPanel;

	// DB property panel - 数据库属性面板
	private DBPropertyPanel dbPropertyPanel;

	// Location window - 位置窗口
	private LocationWindow locationWindow;

	// BinViewer - 二进制查看器
	private BinViewer binViewer;

	// Recent files - 最近文件
	private List<String> recentFiles = new ArrayList<>();

	// Icon size - 图标大小
	private int icon_size_in_pixels = 24;

	// Theme manager - 主题管理器
	private ThemeManager themeManager;

	/**
	 * Main entry point for the application.
	 */
	public static void main(String[] args) {
		launch(args);
	}

	/**
	 * Called when the FXML document has been loaded.
	 */
	@Override
	public void start(Stage primaryStage) {
		instance = this;
		stage = primaryStage;

		// Initialize theme manager - 初始化主题管理器
		themeManager = new ThemeManager();

		// Initialize database manager - 初始化数据库管理器
		dbManager = new DBManager();

		// Initialize hex view manager - 初始化十六进制查看器管理器
		hexViewManager = new HexViewManager();

		// Create main scene - 创建主场景
		rootPane = new BorderPane();
		createMenuBar();
		createToolBar();
		createContentArea();

		scene = new Scene(rootPane, 1200, 800);
		stage.setScene(scene);
		stage.setTitle("FQLite - SQLite 取证工具");
		stage.show();

		// Load recent files - 加载最近文件
		loadRecentFiles();
	}

	/**
	 * Create the menu bar - 创建菜单栏（汉化版）
	 */
	private void createMenuBar() {
		// File menu items - 文件菜单项
		mntopen = new MenuItem("打开数据库...");
		mntopen.setOnAction(e -> open_db(null));

		cmExport = new MenuItem("导出节点为 CSV...");
		cmExport.setOnAction(e -> exportNodeToCSV());

		mntmExportDB = new MenuItem("导出为新的 SQLite 数据库");
		mntmExportDB.setOnAction(e -> exportToNewDatabase());

		mntmHTML = new MenuItem("HTML 导出...");
		mntmHTML.setOnAction(e -> exportToHTML());

		mntmSchema = new MenuItem("模式分析器...");
		mntmSchema.setOnAction(e -> showSchemaAnalyzer());

		mntLighthouse = new MenuItem("在 Lighthouse 中打开（只读，大型数据库）...");
		mntLighthouse.setOnAction(e -> openInLighthouse());

		mntclose = new MenuItem("关闭全部");
		mntclose.setOnAction(e -> closeAll());

		mntmExit = new MenuItem("退出");
		mntmExit.setOnAction(e -> stop());

		mntAbout = new MenuItem("关于...");
		mntAbout.setOnAction(e -> showAboutDialog());

		mntmLog = new MenuItem("查看日志...");
		mntmLog.setOnAction(e -> showLogWindow());

		mntmProp = new MenuItem("设置...");
		mntmProp.setOnAction(e -> showSettingsDialog());

		mntmSQL = new MenuItem("SQL 分析器...");
		mntmSQL.setOnAction(e -> showSQLWindow());

		mntmHex = new MenuItem("十六进制查看器...");
		mntmHex.setOnAction(e -> openHexViewer());

		mntmBinViewer = new MenuItem("二进制查看器...");
		mntmBinViewer.setOnAction(e -> openBinViewer());

		MenuItem mntmHelp = new MenuItem("帮助");
		mntmHelp.setOnAction(e -> showHelp());

		SeparatorMenuItem sep = new SeparatorMenuItem();
		SeparatorMenuItem sep2 = new SeparatorMenuItem();

		// Create menus - 创建菜单（汉化版）
		Menu mnFiles = new Menu("文件");
		Menu mnExport = new Menu("导出");
		Menu mnAnalyze = new Menu("分析");
		Menu mnInfo = new Menu("信息");

		Menu mnRecent = new Menu("最近打开");
		fillRecentMenu(mnRecent);
		RecentFiles.addListener(() -> {
			if (Platform.isFxApplicationThread()) fillRecentMenu(mnRecent);
			else Platform.runLater(() -> fillRecentMenu(mnRecent));
		});
		mnFiles.setOnShowing(e -> fillRecentMenu(mnRecent));
		mnFiles.getItems().addAll(mntopen, mntLighthouse, mnRecent, sep, mntclose, sep2, mntmProp, mntmExit);
		mnExport.getItems().addAll(cmExport, mntmExportDB, mntmHTML);

		// Analysis menu items - 分析菜单项（汉化版）
		MenuItem mntmForensics = new MenuItem("取证分析（行历史、缺失行、索引条目、证据）...");
		mntmForensics.setOnAction(e -> showForensicsWindow());

		MenuItem mntmTimeline = new MenuItem("时间线...");
		mntmTimeline.setOnAction(e -> new fqlite.ui.TimelineWindow(this).show());

		MenuItem mntmAudit = new MenuItem("审计报告（页眉、页面、WAL 帧、时间旅行）...");
		mntmAudit.setOnAction(e -> showAuditWindow());

		MenuItem mntmTriggers = new MenuItem("触发器说明...");
		mntmTriggers.setOnAction(e -> fqlite.ui.TriggerWindow.show(this));

		MenuItem mntmPalette = new MenuItem("命令面板...");
		mntmPalette.setAccelerator(KeyCombination.keyCombination("Shortcut+K"));
		mntmPalette.setOnAction(e -> fqlite.ui.CommandPalette.show(this));

		mnAnalyze.getItems().addAll(mntmSQL, mntmHex, mntmSchema, mntmTriggers, new SeparatorMenuItem(), mntmForensics, mntmAudit, mntmTimeline,
				new SeparatorMenuItem(), mntmBinViewer, new SeparatorMenuItem(), mntmPalette);

		// Case menu - 案件菜单（汉化版）
		Menu mnCase = new Menu("案件");
		MenuItem mntmCaseOpen = new MenuItem("打开文件夹为案件...");
		mntmCaseOpen.setOnAction(e -> fqlite.ui.CaseWindow.show(this, 0));

		MenuItem mntmCaseView = new MenuItem("案件概览和搜索...");
		mntmCaseView.setOnAction(e -> fqlite.ui.CaseWindow.show(this, 1));

		MenuItem mntmCaseTimeline = new MenuItem("案件时间线...");
		mntmCaseTimeline.setOnAction(e -> new fqlite.ui.TimelineWindow(this).show());

		mnCase.getItems().addAll(mntmCaseOpen, mntmCaseView, mntmCaseTimeline);
		mnInfo.getItems().addAll(mntmHelp, mntmLog, mntAbout);

		// MenuBar - 菜单栏
		menuBar = new MenuBar();
		menuBar.getMenus().addAll(mnFiles, mnExport, mnAnalyze, mnCase, mnInfo);
	}

	/**
	 * Fill the recent files menu - 填充最近文件菜单（汉化版）
	 */
	private void fillRecentMenu(Menu mnRecent) {
		mnRecent.getItems().clear();

		if (recentFiles.isEmpty()) {
			MenuItem none = new MenuItem("（无最近文件）");
			mnRecent.getItems().add(none);
		} else {
			for (String file : recentFiles) {
				String fileName = new File(file).getName();
				MenuItem item = new MenuItem(fileName);
				item.setOnAction(e -> open_db(new File(file)));
				mnRecent.getItems().add(item);
			}
		}

		SeparatorMenuItem sep = new SeparatorMenuItem();
		mnRecent.getItems().add(sep);

		MenuItem clear = new MenuItem("清除列表");
		clear.setOnAction(e -> {
			recentFiles.clear();
			saveRecentFiles();
			fillRecentMenu(mnRecent);
		});
		mnRecent.getItems().add(clear);
	}

	/**
	 * Create the toolbar - 创建工具栏（汉化版）
	 */
	private void createToolBar() {
		ToolBar toolBar = new ToolBar();

		// Open button - 打开按钮
		Button btnOeffne = new Button();
		iv = loadIcon("icon24_openn", icon_size_in_pixels);
		btnOeffne.setGraphic(iv);
		btnOeffne.setOnAction(e -> open_db(null));
		btnOeffne.setTooltip(new Tooltip("打开数据库文件"));
		toolBar.getItems().add(btnOeffne);

		// Close button - 关闭按钮
		Button btnClose = new Button();
		iv = loadIcon("icon24_closee", icon_size_in_pixels);
		btnClose.setGraphic(iv);
		btnClose.setTooltip(new Tooltip("关闭全部"));
		toolBar.getItems().add(btnClose);
		btnClose.setOnAction(e -> closeAll());

		// About button - 关于按钮
		Button about = new Button();
		iv = loadIcon("icon24_helpp", icon_size_in_pixels);
		about.setGraphic(iv);
		about.setOnAction(e -> showHelp());

		rootPane.setTop(menuBar);
	}

	/**
	 * Create the content area - 创建内容区域（汉化版）
	 */
	private void createContentArea() {
		splitPane = new SplitPane();

		Label starthere = new Label();
		starthere.setMaxSize(100, 100);
		starthere.setTooltip(new Tooltip("将文件拖放到此处"));

		iv = loadIcon("icon24_dragdrop", 96);
		starthere.setGraphic(iv);

		rootPane.setAlignment(Pos.CENTER);
		rootPane.getChildren().add(starthere);
		rootPane.setPrefHeight(4000);

		prepare_tree();
		leftSide.getChildren().add(tree);

		splitPane.getItems().add(leftSide);
		splitPane.getItems().add(rightSide);

		SplitPane.setResizableWithParent(leftSide, true);
		SplitPane.setResizableWithParent(rightSide, true);

		rootPane.setCenter(splitPane);
	}

	/**
	 * Prepare the tree view - 准备树形视图（汉化版）
	 */
	private void prepare_tree() {
		tree = new TreeView<>();
		tree.setShowRoot(false);

		// Context menu for tree - 树形视图右键菜单（汉化版）
		ContextMenu contextMenu = new ContextMenu();

		MenuItem cmCloseSingle = new MenuItem("关闭数据库文件");
		cmCloseSingle.setOnAction(e -> closeDatabaseFile());
		contextMenu.getItems().add(cmCloseSingle);

		MenuItem cmOpen = new MenuItem("打开数据库...");
		cmOpen.setOnAction(e -> open_db(null));
		contextMenu.getItems().add(cmOpen);

		MenuItem cmExportTable = new MenuItem("导出表...");
		cmExportTable.setOnAction(e -> exportTableToCSV());
		contextMenu.getItems().add(cmExportTable);

		MenuItem cmExportDB = new MenuItem("导出数据库为 CSV...");
		cmExportDB.setOnAction(e -> exportDatabaseToCSV());
		contextMenu.getItems().add(cmExportDB);

		MenuItem cmExport2DB = new MenuItem("导出为新数据库...");
		cmExport2DB.setOnAction(e -> exportToNewDatabase());
		contextMenu.getItems().add(cmExport2DB);

		MenuItem cmSQL = new MenuItem("使用 SQL 分析器检查...");
		cmSQL.setOnAction(e -> showSQLWindow());
		contextMenu.getItems().add(cmSQL);

		MenuItem cmHex = new MenuItem("打开十六进制查看器");
		cmHex.setOnAction(e -> openHexViewer());
		contextMenu.getItems().add(cmHex);

		tree.setContextMenu(contextMenu);
	}

	/**
	 * Open a database file - 打开数据库文件（汉化版）
	 */
	public void open_db(File file) {
		if (file == null) {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("选择数据库文件");
			chooser.getExtensionFilters().addAll(
				new FileChooser.ExtensionFilter("SQLite 数据库", "*.sqlite", "*.db", "*.sqlite3"),
				new FileChooser.ExtensionFilter("所有文件", "*.*")
			);
			file = chooser.showOpenDialog(stage);
		}

		if (file != null) {
			try {
				openDatabase(file);
				addToRecentFiles(file.getAbsolutePath());
			} catch (Exception e) {
				showError("无法打开数据库", e.getMessage());
			}
		}
	}

	/**
	 * Open a database - 打开数据库（汉化版）
	 */
	private void openDatabase(File file) throws Exception {
		String path = file.getAbsolutePath();

		if (openDatabases.containsKey(path)) {
			showError("数据库已打开", "该文件已经打开了");
			return;
		}

		// Try to open as regular SQLite database - 尝试作为普通 SQLite 数据库打开
		try {
			QueryableDatabase db = new ReadOnlySqliteDatabase(path);
			openDatabases.put(path, db);
			addDatabaseToTree(file.getName(), db);
			showInfo("数据库已打开", "成功打开: " + file.getName());
		} catch (Exception e) {
			// Try as SQLCipher encrypted database - 尝试作为 SQLCipher 加密数据库打开
			try {
				SQLCipherDecryptDialog dialog = new SQLCipherDecryptDialog(this, file);
				dialog.showAndWait();
			} catch (Exception e2) {
				throw new Exception("无法打开数据库: " + e.getMessage());
			}
		}
	}

	/**
	 * Add database to tree view - 将数据库添加到树形视图（汉化版）
	 */
	private void addDatabaseToTree(String name, QueryableDatabase db) {
		NodeObject root = new NodeObject(name);
		root.setData(db);

		try {
			List<TableDescriptor> tables = db.getTables();
			for (TableDescriptor table : tables) {
				NodeObject tableNode = new NodeObject(table.getName());
				tableNode.setTable(table);

				// Add columns - 添加列（汉化版）
				NodeObject columnsNode = new NodeObject("列");
				for (String column : table.getColumns()) {
					NodeObject colNode = new NodeObject(column);
					columnsNode.getChildren().add(colNode);
				}
				tableNode.getChildren().add(columnsNode);

				// Add row count - 添加行数（汉化版）
				NodeObject rowsNode = new NodeObject("行数: " + table.getRowCount());
				tableNode.getChildren().add(rowsNode);

				root.getChildren().add(tableNode);
			}
		} catch (Exception e) {
			AppLog.error("无法读取表: " + e.getMessage());
		}

		nodeMap.put(name, root);
		tree.getRoot().getChildren().add(root);
	}

	/**
	 * Close all databases - 关闭所有数据库（汉化版）
	 */
	public void closeAll() {
		for (Map.Entry<String, QueryableDatabase> entry : openDatabases.entrySet()) {
			try {
				entry.getValue().close();
			} catch (Exception e) {
				AppLog.error("关闭数据库失败: " + entry.getKey() + " - " + e.getMessage());
			}
		}
		openDatabases.clear();
		nodeMap.clear();
		if (tree.getRoot() != null) {
			tree.getRoot().getChildren().clear();
		}
		showInfo("已关闭", "所有数据库已关闭");
	}

	/**
	 * Close a single database file - 关闭单个数据库文件（汉化版）
	 */
	private void closeDatabaseFile() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			NodeObject root = findRootNode(selected);
			if (root != null) {
				String name = root.getName();
				QueryableDatabase db = (QueryableDatabase) root.getData();
				if (db != null) {
					try {
						db.close();
						openDatabases.remove(root.getParent() == null ? name : root.getParent().getName());
						root.getParent().getChildren().remove(root);
						showInfo("已关闭", "数据库已关闭: " + name);
					} catch (Exception e) {
						showError("关闭失败", e.getMessage());
					}
				}
			}
		}
	}

	/**
	 * Find root node for a given node - 查找给定节点的根节点（汉化版）
	 */
	private NodeObject findRootNode(NodeObject node) {
		NodeObject current = node;
		while (current.getParent() != null && current.getParent().getParent() != null) {
			current = current.getParent();
		}
		return current;
	}

	/**
	 * Export node to CSV - 导出节点为 CSV（汉化版）
	 */
	private void exportNodeToCSV() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("选择导出位置");
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV 文件", "*.csv"));
			File file = chooser.showSaveDialog(stage);

			if (file != null) {
				try {
					exportToCSV(selected, file);
					showInfo("导出成功", "已导出到: " + file.getName());
				} catch (Exception e) {
					showError("导出失败", e.getMessage());
				}
			}
		} else {
			showInfo("提示", "请先选择一个表");
		}
	}

	/**
	 * Export to CSV - 导出为 CSV（汉化版）
	 */
	private void exportToCSV(NodeObject node, File file) throws Exception {
		try (Writer writer = new FileWriter(file)) {
			// Write header - 写入表头（汉化版）
			StringBuilder sb = new StringBuilder();
			sb.append(node.getName());

			// Write data rows - 写入数据行（汉化版）
			if (node.getTable() != null) {
				writer.write(sb.toString());
				writer.newLine();

				// Write each row - 写入每一行（汉化版）
				for (Object[] row : node.getTable().getRows()) {
					sb.setLength(0);
					for (int i = 0; i < row.length; i++) {
						if (i > 0) sb.append(",");
						sb.append(row[i] != null ? row[i].toString() : "");
					}
					writer.write(sb.toString());
					writer.newLine();
				}
			}

			showInfo("导出完成", "共导出 " + node.getTable().getRowCount() + " 行");
		}
	}

	/**
	 * Export table to CSV - 导出表为 CSV（汉化版）
	 */
	private void exportTableToCSV() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null && selected.getTable() != null) {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("选择导出位置");
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV 文件", "*.csv"));
			File file = chooser.showSaveDialog(stage);

			if (file != null) {
				try {
					exportToCSV(selected, file);
					showInfo("导出成功", "表已导出到: " + file.getName());
				} catch (Exception e) {
					showError("导出失败", e.getMessage());
				}
			}
		} else {
			showInfo("提示", "请先选择一个表");
		}
	}

	/**
	 * Export database to CSV - 导出数据库为 CSV（汉化版）
	 */
	private void exportDatabaseToCSV() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("选择导出目录");
			File dir = chooser.showSaveDialog(stage);

			if (dir != null) {
				try {
					exportDatabaseToCSV(selected, dir);
					showInfo("导出成功", "数据库已导出到: " + dir.getName());
				} catch (Exception e) {
					showError("导出失败", e.getMessage());
				}
			}
		} else {
			showInfo("提示", "请先选择一个数据库");
		}
	}

	/**
	 * Export database to CSV files - 导出数据库为 CSV 文件（汉化版）
	 */
	private void exportDatabaseToCSV(NodeObject dbNode, File dir) throws Exception {
		for (NodeObject tableNode : dbNode.getChildren()) {
			if (tableNode.getTable() != null) {
				File file = new File(dir, tableNode.getName() + ".csv");
				exportToCSV(tableNode, file);
			}
		}
	}

	/**
	 * Export to new database - 导出为新数据库（汉化版）
	 */
	private void exportToNewDatabase() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("选择新数据库位置");
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("SQLite 数据库", "*.sqlite", "*.db"));
			File file = chooser.showSaveDialog(stage);

			if (file != null) {
				try {
					exportToNewDatabase(selected, file);
					showInfo("导出成功", "新数据库已创建: " + file.getName());
				} catch (Exception e) {
					showError("导出失败", e.getMessage());
				}
			}
		} else {
			showInfo("提示", "请先选择一个表或数据库");
		}
	}

	/**
	 * Export to new SQLite database - 导出为新的 SQLite 数据库（汉化版）
	 */
	private void exportToNewDatabase(NodeObject node, File file) throws Exception {
		try (SQLiteDatabaseCreator creator = new SQLiteDatabaseCreator(file)) {
			if (node.getTable() != null) {
				creator.exportTable(node.getTable());
			} else {
				for (NodeObject child : node.getChildren()) {
					if (child.getTable() != null) {
						creator.exportTable(child.getTable());
					}
				}
			}
		}
	}

	/**
	 * Export to HTML - 导出为 HTML（汉化版）
	 */
	private void exportToHTML() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			FileChooser chooser = new FileChooser();
			chooser.setTitle("选择导出位置");
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("HTML 文件", "*.html"));
			File file = chooser.showSaveDialog(stage);

			if (file != null) {
				try {
					exportToHTML(selected, file);
					showInfo("导出成功", "HTML 已导出到: " + file.getName());
				} catch (Exception e) {
					showError("导出失败", e.getMessage());
				}
			}
		} else {
			showInfo("提示", "请先选择一个表");
		}
	}

	/**
	 * Export to HTML file - 导出为 HTML 文件（汉化版）
	 */
	private void exportToHTML(NodeObject node, File file) throws Exception {
		try (Writer writer = new FileWriter(file)) {
			StringBuilder html = new StringBuilder();
			html.append("<!DOCTYPE html>\n<html><head><meta charset=\"UTF-8\">");
			html.append("<title>").append(node.getName()).append("</title>");
			html.append("<style>table{border-collapse:collapse}td,th{border:1px solid #ddd;padding:5px}</style>");
			html.append("</head><body>\n");
			html.append("<h1>").append(node.getName()).append("</h1>\n<table>\n");

			if (node.getTable() != null) {
				// Write header - 写入表头（汉化版）
				html.append("<tr>");
				for (String col : node.getTable().getColumns()) {
					html.append("<th>").append(col).append("</th>");
				}
				html.append("</tr>\n");

				// Write rows - 写入行（汉化版）
				for (Object[] row : node.getTable().getRows()) {
					html.append("<tr>");
					for (Object cell : row) {
						html.append("<td>").append(cell != null ? cell.toString() : "").append("</td>");
					}
					html.append("</tr>\n");
				}
			}

			html.append("</table></body></html>");
			writer.write(html.toString());
		}
	}

	/**
	 * Show schema analyzer - 显示模式分析器（汉化版）
	 */
	private void showSchemaAnalyzer() {
		if (schemaBrowser == null) {
			schemaBrowser = new SchemaBrowser(this);
		}
		schemaBrowser.show();
	}

	/**
	 * Open in Lighthouse - 在 Lighthouse 中打开（汉化版）
	 */
	private void openInLighthouse() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			File file = new File(selected.getName());
			try {
				Desktop.getDesktop().open(file);
			} catch (Exception e) {
				showError("无法打开", "请在 Lighthouse 中手动打开该文件");
			}
		} else {
			showInfo("提示", "请先选择一个数据库");
		}
	}

	/**
	 * Show about dialog - 显示关于对话框（汉化版）
	 */
	private void showAboutDialog() {
		new AboutDialog(stage).showAndWait();
	}

	/**
	 * Show log window - 显示日志窗口（汉化版）
	 */
	private void showLogWindow() {
		if (logWindow == null) {
			logWindow = new AppLogWindow();
		}
		logWindow.show();
	}

	/**
	 * Show settings dialog - 显示设置对话框（汉化版）
	 */
	private void showSettingsDialog() {
		if (settingsDialog == null) {
			settingsDialog = new SettingsDialog(this);
		}
		settingsDialog.showAndWait();
	}

	/**
	 * Show SQL window - 显示 SQL 窗口（汉化版）
	 */
	private void showSQLWindow() {
		if (sqlWindow == null) {
			sqlWindow = new SQLWindow(this);
		}
		sqlWindow.show();
	}

	/**
	 * Open hex viewer - 打开十六进制查看器（汉化版）
	 */
	private void openHexViewer() {
		NodeObject selected = tree.getSelectionModel().getSelectedItem();
		if (selected != null) {
			hexViewManager.showForNode(selected);
		} else {
			showInfo("提示", "请先选择一个表或数据库");
		}
	}

	/**
	 * Open binary viewer - 打开二进制查看器（汉化版）
	 */
	private void openBinViewer() {
		if (binViewer == null) {
			binViewer = new BinViewer(new Stage());
		}
		binViewer.show();
	}

	/**
	 * Show help - 显示帮助（汉化版）
	 */
	private void showHelp() {
		new UserGuideWindow(this).showAndWait();
	}

	/**
	 * Show forensics window - 显示取证分析窗口（汉化版）
	 */
	private void showForensicsWindow() {
		if (forensicsWindow == null) {
			forensicsWindow = new ForensicsWindow(this);
		}
		forensicsWindow.show();
	}

	/**
	 * Show audit window - 显示审计窗口（汉化版）
	 */
	private void showAuditWindow() {
		if (auditWindow == null) {
			auditWindow = new AuditWindow(this);
		}
		auditWindow.show();
	}

	/**
	 * Show row history window - 显示行历史窗口（汉化版）
	 */
	private void showRowHistoryWindow() {
		if (rowHistoryWindow == null) {
			rowHistoryWindow = new RowHistoryWindow(this);
		}
		rowHistoryWindow.show();
	}

	/**
	 * Show timeline window - 显示时间线窗口（汉化版）
	 */
	private void showTimelineWindow() {
		if (timelineWindow == null) {
			timelineWindow = new TimelineWindow(this);
		}
		timelineWindow.show();
	}

	/**
	 * Show trigger window - 显示触发器窗口（汉化版）
	 */
	private void showTriggerWindow() {
		if (triggerWindow == null) {
			triggerWindow = new TriggerWindow(this);
		}
		triggerWindow.show();
	}

	/**
	 * Show case window - 显示案件窗口（汉化版）
	 */
	private void showCaseWindow(int mode) {
		if (caseWindow == null) {
			caseWindow = new CaseWindow(this, mode);
		} else {
			caseWindow.setMode(mode);
		}
		caseWindow.show();
	}

	/**
	 * Show search dialog - 显示搜索对话框（汉化版）
	 */
	private void showSearchDialog() {
		if (searchDialog == null) {
			searchDialog = new SearchDialog(this);
		}
		searchDialog.showAndWait();
	}

	/**
	 * Show error dialog - 显示错误对话框（汉化版）
	 */
	public void showError(String title, String message) {
		Alert alert = new Alert(AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}

	/**
	 * Show info dialog - 显示信息对话框（汉化版）
	 */
	public void showInfo(String title, String message) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}

	/**
	 * Show confirmation dialog - 显示确认对话框（汉化版）
	 */
	public boolean confirm(String title, String message) {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		Optional<ButtonType> result = alert.showAndWait();
		return result.isPresent() && result.get() == ButtonType.OK;
	}

	/**
	 * Add to recent files - 添加到最近文件（汉化版）
	 */
	private void addToRecentFiles(String path) {
		recentFiles.remove(path);
		recentFiles.add(0, path);
		if (recentFiles.size() > 10) {
			recentFiles = recentFiles.subList(0, 10);
		}
		saveRecentFiles();
		fillRecentMenu((Menu) menuBar.getMenus().get(0).getItems().get(2));
	}

	/**
	 * Save recent files - 保存最近文件（汉化版）
	 */
	private void saveRecentFiles() {
		try {
			File file = new File(getUserHome(), ".fqlite_recent.txt");
			try (Writer writer = new FileWriter(file)) {
				for (String path : recentFiles) {
					writer.write(path);
					writer.newLine();
				}
			}
		} catch (Exception e) {
			AppLog.error("保存最近文件失败: " + e.getMessage());
		}
	}

	/**
	 * Load recent files - 加载最近文件（汉化版）
	 */
	private void loadRecentFiles() {
		try {
			File file = new File(getUserHome(), ".fqlite_recent.txt");
			if (file.exists()) {
				List<String> lines = Files.readAllLines(file.toPath());
				for (String line : lines) {
					if (!line.trim().isEmpty()) {
						recentFiles.add(line.trim());
					}
				}
			}
		} catch (Exception e) {
			AppLog.error("加载最近文件失败: " + e.getMessage());
		}
	}

	/**
	 * Get user home directory - 获取用户主目录（汉化版）
	 */
	private String getUserHome() {
		return System.getProperty("user.home");
	}

	/**
	 * Load icon - 加载图标（汉化版）
	 */
	private ImageView loadIcon(String name, int size) {
		try {
			URL url = GUI.class.getResource("/icons/" + name + ".svg");
			if (url != null) {
				Image image = new Image(url.toExternalForm(), size, size, true, true);
				return new ImageView(image);
			}
		} catch (Exception e) {
			AppLog.error("加载图标失败: " + name + " - " + e.getMessage());
		}
		return new ImageView();
	}

	/**
	 * Stop the application - 停止应用程序（汉化版）
	 */
	@Override
	public void stop() {
		closeAll();
		saveRecentFiles();
		super.stop();
	}

	// Getters and setters - 获取器和设置器（汉化版）
	public Stage getStage() { return stage; }
	public Scene getScene() { return scene; }
	public TreeView<NodeObject> getTree() { return tree; }
	public DBManager getDbManager() { return dbManager; }
	public Map<String, QueryableDatabase> getOpenDatabases() { return openDatabases; }
	public HexViewManager getHexViewManager() { return hexViewManager; }
	public ThemeManager getThemeManager() { return themeManager; }
	public LLMWindow getLlmWindow() { return llmWindow; }
	public SettingsDialog getSettingsDialog() { return settingsDialog; }
	public AppLogWindow getLogWindow() { return logWindow; }
	public ForensicsWindow getForensicsWindow() { return forensicsWindow; }
	public AuditWindow getAuditWindow() { return auditWindow; }
	public RowHistoryWindow getRowHistoryWindow() { return rowHistoryWindow; }
	public SchemaBrowser getSchemaBrowser() { return schemaBrowser; }
	public TimelineWindow getTimelineWindow() { return timelineWindow; }
	public TriggerWindow getTriggerWindow() { return triggerWindow; }
	public CaseWindow getCaseWindow() { return caseWindow; }
	public SearchDialog getSearchDialog() { return searchDialog; }
	public SQLWindow getSqlWindow() { return sqlWindow; }
	public WALPropertyPanel getWalPropertyPanel() { return walPropertyPanel; }
	public DBPropertyPanel getDbPropertyPanel() { return dbPropertyPanel; }
	public LocationWindow getLocationWindow() { return locationWindow; }
	public BinViewer getBinViewer() { return binViewer; }

	// Left and right sides of split pane - 分割窗格的左右两侧（汉化版）
	private VBox leftSide = new VBox();
	private VBox rightSide = new VBox();
	private ImageView iv;

	// Recent files listener - 最近文件监听器（汉化版）
	private ListChangeListener<String> RecentFiles = new ListChangeListener<>() {
		@Override
		public void changed(Change<? extends String> change) {
			saveRecentFiles();
		}
	};
}
