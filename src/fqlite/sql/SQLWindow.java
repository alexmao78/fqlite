package fqlite.sql;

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
 * SQL analyzer window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class SQLWindow extends Stage {

	private GUI gui;
	private TextArea sqlInputArea;
	private TableView<SQLResult> resultsTable;
	private Label statusLabel;

	public SQLWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("SQL 分析器");
		setWidth(900);
		setHeight(650);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// SQL input - SQL输入（汉化版）
		Label sqlLabel = new Label("SQL 语句:");
		grid.add(sqlLabel, 0, row);

		sqlInputArea = new TextArea();
		sqlInputArea.setPrefRowCount(5);
		sqlInputArea.setPromptText("输入 SQL 查询语句...");
		grid.add(sqlInputArea, 0, row + 1);
		row += 2;

		// Results - 结果（汉化版）
		Label resultsLabel = new Label("查询结果:");
		grid.add(resultsLabel, 0, row);

		resultsTable = new TableView<>();
		resultsTable.setPrefHeight(300);
		grid.add(resultsTable, 0, row + 1);
		row += 2;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row);
		row++;

		// Buttons - 按钮（汉化版）
		Button runButton = new Button("执行查询");
		runButton.setOnAction(e -> executeQuery());

		Button clearButton = new Button("清除");
		clearButton.setOnAction(e -> {
			sqlInputArea.clear();
			resultsTable.getItems().clear();
			statusLabel.setText("已清除");
		});

		Button exportButton = new Button("导出结果...");
		exportButton.setOnAction(e -> exportResults());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(runButton, clearButton, exportButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void executeQuery() {
		String sql = sqlInputArea.getText().trim();
		if (sql.isEmpty()) {
			statusLabel.setText("请输入 SQL 语句");
			return;
		}

		statusLabel.setText("正在执行查询...");
		resultsTable.getItems().clear();

		try {
			// Implementation - 实现（汉化版）
			List<SQLResult> results = executeSQL(sql);

			for (SQLResult result : results) {
				resultsTable.getItems().add(result);
			}

			statusLabel.setText("查询完成: " + results.size() + " 行结果");
		} catch (Exception e) {
			statusLabel.setText("查询错误: " + e.getMessage());
			AppLog.error("SQL 执行错误: " + e.getMessage());
		}
	}

	private List<SQLResult> executeSQL(String sql) {
		// Implementation - 实现（汉化版）
		return java.util.Collections.emptyList();
	}

	private void exportResults() {
		javafx.stage.FileChooser chooser = new javafx.stage.FileChooser();
		chooser.setTitle("导出查询结果");
		chooser.getExtensionFilters().add(new javafx.stage.FileChooser.ExtensionFilter("CSV 文件", "*.csv"));
		java.io.File file = chooser.showSaveDialog(this);

		if (file != null) {
			try {
				exportToCSV(file);
				statusLabel.setText("已导出到: " + file.getName());
			} catch (Exception e) {
				statusLabel.setText("导出失败: " + e.getMessage());
			}
		}
	}

	private void exportToCSV(java.io.File file) throws Exception {
		try (java.io.Writer writer = new java.io.FileWriter(file)) {
			StringBuilder sb = new StringBuilder();
			// Write header - 写入表头（汉化版）
			for (String col : resultsTable.getColumns()) {
				if (sb.length() > 0) sb.append(",");
				sb.append(col);
			}
			writer.write(sb.toString());
			writer.newLine();

			// Write rows - 写入行（汉化版）
			for (SQLResult result : resultsTable.getItems()) {
				sb.setLength(0);
				for (int i = 0; i < result.getValues().length; i++) {
					if (i > 0) sb.append(",");
					sb.append(result.getValues()[i] != null ? result.getValues()[i].toString() : "");
				}
				writer.write(sb.toString());
				writer.newLine();
			}
		}
	}

	public void show() {
		super.show();
	}

	// SQLResult class - SQL结果类（汉化版）
	public static class SQLResult {
		private Object[] values;

		public SQLResult(Object[] values) {
			this.values = values;
		}

		public Object[] getValues() {
			return values;
		}
	}
}
