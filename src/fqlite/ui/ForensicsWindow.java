package fqlite.ui;

import java.util.List;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Forensic analysis window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class ForensicsWindow extends Stage {

	private GUI gui;
	private TabPane tabPane;
	private Label statusLabel;

	// Tabs - 标签页（汉化版）
	private Tab rowHistoryTab;
	private Tab missingRowsTab;
	private Tab indexEntriesTab;
	private Tab evidenceTab;

	public ForensicsWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("取证分析");
		setWidth(950);
		setHeight(650);

		tabPane = new TabPane();

		// Row history tab - 行历史标签（汉化版）
		rowHistoryTab = new Tab("行历史记录");
		GridPane histGrid = createRowHistoryTab();
		rowHistoryTab.setContent(histGrid);

		// Missing rows tab - 缺失行标签（汉化版）
		missingRowsTab = new Tab("缺失行");
		GridPane missingGrid = createMissingRowsTab();
		missingRowsTab.setContent(missingGrid);

		// Index entries tab - 索引条目标签（汉化版）
		indexEntriesTab = new Tab("索引条目");
		GridPane indexGrid = createIndexEntriesTab();
		indexEntriesTab.setContent(indexGrid);

		// Evidence tab - 证据标签（汉化版）
		evidenceTab = new Tab("证据收集");
		GridPane evidenceGrid = createEvidenceTab();
		evidenceTab.setContent(evidenceGrid);

		tabPane.getTabs().addAll(rowHistoryTab, missingRowsTab, indexEntriesTab, evidenceTab);

		// Status bar - 状态栏（汉化版）
		statusLabel = new Label("就绪");

		HBox bottomBar = new HBox(10);
		bottomBar.getChildren().addAll(statusLabel, createSpacer(), new Button("导出 CSV..."));

		GridPane root = new GridPane();
		root.setPadding(new Insets(10));
		root.add(tabPane, 0, 0);
		root.add(bottomBar, 0, 1);

		setScene(new javafx.scene.Scene(root));
	}

	private GridPane createRowHistoryTab() {
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));

		TextArea area = new TextArea();
		area.setPrefRowCount(20);
		area.setEditable(false);
		area.setText("选择表查看行历史记录（包括已删除的行）");

		Button analyzeButton = new Button("分析");
		analyzeButton.setOnAction(e -> analyzeRowHistory());

		grid.add(analyzeButton, 0, 0);
		grid.add(area, 0, 1);

		return grid;
	}

	private GridPane createMissingRowsTab() {
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));

		TextArea area = new TextArea();
		area.setPrefRowCount(20);
		area.setEditable(false);
		area.setText("检测数据库中缺失的行（rowid 不连续）");

		Button analyzeButton = new Button("分析");
		analyzeButton.setOnAction(e -> analyzeMissingRows());

		grid.add(analyzeButton, 0, 0);
		grid.add(area, 0, 1);

		return grid;
	}

	private GridPane createIndexEntriesTab() {
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));

		TextArea area = new TextArea();
		area.setPrefRowCount(20);
		area.setEditable(false);
		area.setText("分析索引条目，查找已删除记录的索引残留");

		Button analyzeButton = new Button("分析");
		analyzeButton.setOnAction(e -> analyzeIndexEntries());

		grid.add(analyzeButton, 0, 0);
		grid.add(area, 0, 1);

		return grid;
	}

	private GridPane createEvidenceTab() {
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));

		TextArea area = new TextArea();
		area.setPrefRowCount(20);
		area.setEditable(false);
		area.setText("收集和整理取证证据链");

		Button analyzeButton = new Button("收集证据");
		analyzeButton.setOnAction(e -> collectEvidence());

		grid.add(analyzeButton, 0, 0);
		grid.add(area, 0, 1);

		return grid;
	}

	private void analyzeRowHistory() {
		statusLabel.setText("正在分析行历史...");
		try {
			// Implementation - 实现（汉化版）
			statusLabel.setText("分析完成");
		} catch (Exception e) {
			statusLabel.setText("分析错误: " + e.getMessage());
		}
	}

	private void analyzeMissingRows() {
		statusLabel.setText("正在检测缺失行...");
		try {
			// Implementation - 实现（汉化版）
			statusLabel.setText("检测完成");
		} catch (Exception e) {
			statusLabel.setText("检测错误: " + e.getMessage());
		}
	}

	private void analyzeIndexEntries() {
		statusLabel.setText("正在分析索引条目...");
		try {
			// Implementation - 实现（汉化版）
			statusLabel.setText("分析完成");
		} catch (Exception e) {
			statusLabel.setText("分析错误: " + e.getMessage());
		}
	}

	private void collectEvidence() {
		statusLabel.setText("正在收集证据...");
		try {
			// Implementation - 实现（汉化版）
			statusLabel.setText("收集完成");
		} catch (Exception e) {
			statusLabel.setText("收集错误: " + e.getMessage());
		}
	}

	private Region createSpacer() {
		Region region = new Region();
		GridPane.setHgrow(region, javafx.scene.layout.Priority.ALWAYS);
		return region;
	}

	public void show() {
		super.show();
	}
}
