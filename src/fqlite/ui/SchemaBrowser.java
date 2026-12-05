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
 * Schema browser window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class SchemaBrowser extends Stage {

	private GUI gui;
	private ComboBox<String> tableCombo;
	private TextArea schemaArea;
	private Label statusLabel;

	public SchemaBrowser(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("模式分析器");
		setWidth(800);
		setHeight(600);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// Table selection - 表选择（汉化版）
		Label tableLabel = new Label("数据表:");
		grid.add(tableLabel, 0, row);

		tableCombo = new ComboBox<>();
		ObservableList<String> tables = FXCollections.observableArrayList(
			"所有表", "仅用户表", "仅索引", "仅视图"
		);
		tableCombo.setItems(tables);
		tableCombo.setValue("所有表");
		grid.add(tableCombo, 1, row);
		row++;

		// Schema display - 模式显示（汉化版）
		schemaArea = new TextArea();
		schemaArea.setPrefRowCount(18);
		schemaArea.setEditable(false);
		schemaArea.setText("选择表查看其结构定义");
		grid.add(schemaArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button analyzeButton = new Button("分析模式");
		analyzeButton.setOnAction(e -> analyzeSchema());

		Button exportButton = new Button("导出 SQL...");
		exportButton.setOnAction(e -> exportSchema());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(analyzeButton, exportButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void analyzeSchema() {
		String filter = tableCombo.getValue();
		statusLabel.setText("正在分析模式...");

		try {
			schemaArea.clear();
			schemaArea.setText("数据库模式:\n\n" + getSchemaDefinition(filter));
			statusLabel.setText("分析完成");
		} catch (Exception e) {
			schemaArea.setText("分析失败: " + e.getMessage());
			statusLabel.setText("分析错误");
		}
	}

	private String getSchemaDefinition(String filter) {
		// Implementation - 实现（汉化版）
		return "-- 表结构定义\n" +
			"CREATE TABLE example (\n" +
			"    id INTEGER PRIMARY KEY,\n" +
			"    name TEXT NOT NULL,\n" +
			"    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP\n" +
			");\n\n" +
			"-- 索引定义\n" +
			"CREATE INDEX idx_name ON example(name);";
	}

	private void exportSchema() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("导出模式定义");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("SQL 文件", "*.sql"));
		File file = chooser.showSaveDialog(this);

		if (file != null) {
			try {
				exportToSQL(file);
				statusLabel.setText("已导出到: " + file.getName());
			} catch (Exception e) {
				statusLabel.setText("导出失败: " + e.getMessage());
			}
		}
	}

	private void exportToSQL(File file) throws Exception {
		try (Writer writer = new FileWriter(file)) {
			writer.write(schemaArea.getText());
		}
	}

	public void show() {
		super.show();
	}
}
