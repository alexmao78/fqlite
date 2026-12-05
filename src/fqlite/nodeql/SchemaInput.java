package fqlite.nodeql;

import java.util.List;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

/**
 * Schema input pane. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class SchemaInput extends VBox {

	private GUI gui;
	private TextField tableNameField;
	private TextArea columnsArea;
	private Label statusLabel;

	public SchemaInput(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));
		setPrefWidth(300);

		Label title = new Label("表结构输入");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Table name - 表名（汉化版）
		Label tableLabel = new Label("表名:");
		grid.add(tableLabel, 0, row);

		tableNameField = new TextField();
		tableNameField.setPromptText("输入表名...");
		grid.add(tableNameField, 1, row);
		row++;

		// Columns - 列（汉化版）
		Label columnsLabel = new Label("列定义:");
		grid.add(columnsLabel, 0, row);

		columnsArea = new TextArea();
		columnsArea.setPrefRowCount(8);
		columnsArea.setPromptText("每行一个列名\n例如:\nname\nemail\ncreated_at");
		grid.add(columnsArea, 1, row);
		row++;

		getChildren().add(grid);

		// Apply button - 应用按钮（汉化版）
		Button applyButton = new Button("应用");
		applyButton.setOnAction(e -> applySchema());
		getChildren().add(applyButton);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	private void applySchema() {
		String tableName = tableNameField.getText().trim();
		if (tableName.isEmpty()) {
			statusLabel.setText("请输入表名");
			return;
		}

		try {
			// Implementation - 实现（汉化版）
			List<String> columns = parseColumns(columnsArea.getText());
			statusLabel.setText("已应用: " + tableName + " (" + columns.size() + " 列)");
			AppLog.info("表结构已应用: " + tableName);
		} catch (Exception e) {
			statusLabel.setText("应用失败: " + e.getMessage());
		}
	}

	private List<String> parseColumns(String text) {
		// Implementation - 实现（汉化版）
		return java.util.Arrays.asList(text.split("\n"));
	}
}
