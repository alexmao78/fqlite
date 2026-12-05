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
 * Row history window for viewing deleted rows. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class RowHistoryWindow extends Stage {

	private GUI gui;
	private ComboBox<String> tableCombo;
	private Spinner<Integer> rowIdSpinner;
	private TextArea resultsArea;
	private Label statusLabel;

	public RowHistoryWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("行历史记录");
		setWidth(850);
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
		ObservableList<String> tables = FXCollections.observableArrayList();
		tableCombo.setItems(tables);
		grid.add(tableCombo, 1, row);
		row++;

		// Row ID - 行ID（汉化版）
		Label rowIdLabel = new Label("行 ID (rowid):");
		grid.add(rowIdLabel, 0, row);

		rowIdSpinner = new Spinner<>(1, 999999, 1);
		rowIdSpinner.setEditable(true);
		grid.add(rowIdSpinner, 1, row);
		row++;

		// Results - 结果（汉化版）
		resultsArea = new TextArea();
		resultsArea.setPrefRowCount(15);
		resultsArea.setEditable(false);
		resultsArea.setText("选择表和行 ID 后查看历史记录");
		grid.add(resultsArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button viewButton = new Button("查看历史");
		viewButton.setOnAction(e -> viewHistory());

		Button exportButton = new Button("导出 CSV...");
		exportButton.setOnAction(e -> exportToCSV());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(viewButton, exportButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void viewHistory() {
		String table = tableCombo.getValue();
		int rowId = rowIdSpinner.getValue();

		if (table == null) {
			statusLabel.setText("请先选择数据表");
			return;
		}

		statusLabel.setText("正在加载历史记录...");
		resultsArea.clear();

		try {
			// Implementation - 实现（汉化版）
			List<String> history = getRowHistory(table, rowId);

			if (history.isEmpty()) {
				resultsArea.setText("未找到该行的历史记录");
				statusLabel.setText("无记录");
			} else {
				resultsArea.setText(String.join("\n", history));
				statusLabel.setText("找到 " + history.size() + " 条历史记录");
			}
		} catch (Exception e) {
			resultsArea.setText("加载失败: " + e.getMessage());
			statusLabel.setText("加载错误");
		}
	}

	private List<String> getRowHistory(String table, int rowId) {
		// Implementation - 实现（汉化版）
		return java.util.Collections.emptyList();
	}

	private void exportToCSV() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("导出行历史");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV 文件", "*.csv"));
		File file = chooser.showSaveDialog(this);

		if (file != null) {
			try {
				exportToCSV(file);
				statusLabel.setText("已导出到: " + file.getName());
			} catch (Exception e) {
				statusLabel.setText("导出失败: " + e.getMessage());
			}
		}
	}

	private void exportToCSV(File file) throws Exception {
		try (Writer writer = new FileWriter(file)) {
			writer.write(resultsArea.getText().replace("\n", "\r\n"));
		}
	}

	public void show() {
		super.show();
	}
}
