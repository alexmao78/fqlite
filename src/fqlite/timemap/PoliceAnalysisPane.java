package fqlite.timemap;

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
 * Police analysis pane for location tracking. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class PoliceAnalysisPane extends VBox {

	private GUI gui;
	private ComboBox<String> personCombo;
	private DateTimeField timeFromField;
	private DateTimeField timeToField;
	private TextArea resultsArea;
	private Label statusLabel;

	public PoliceAnalysisPane(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("位置轨迹分析");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Person - 人员（汉化版）
		Label personLabel = new Label("目标人员:");
		grid.add(personLabel, 0, row);

		personCombo = new ComboBox<>();
		ObservableList<String> persons = FXCollections.observableArrayList(
			"所有人员", "毛平", "彭丹"
		);
		personCombo.setItems(persons);
		personCombo.setValue("所有人员");
		grid.add(personCombo, 1, row);
		row++;

		// Time range - 时间范围（汉化版）
		Label timeFromLabel = new Label("开始时间:");
		grid.add(timeFromLabel, 0, row);

		timeFromField = new DateTimeField(gui);
		grid.add(timeFromField, 1, row);
		row++;

		Label timeToLabel = new Label("结束时间:");
		grid.add(timeToLabel, 0, row);

		timeToField = new DateTimeField(gui);
		grid.add(timeToField, 1, row);
		row++;

		getChildren().add(grid);

		// Results - 结果（汉化版）
		resultsArea = new TextArea();
		resultsArea.setPrefRowCount(12);
		resultsArea.setEditable(false);
		resultsArea.setText("设置条件后点击分析");
		getChildren().add(resultsArea);

		// Buttons - 按钮（汉化版）
		Button analyzeButton = new Button("分析轨迹");
		analyzeButton.setOnAction(e -> analyze());

		Button exportButton = new Button("导出报告...");
		exportButton.setOnAction(e -> exportReport());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(analyzeButton, exportButton);
		getChildren().add(buttons);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	private void analyze() {
		String person = personCombo.getValue();
		statusLabel.setText("正在分析轨迹...");

		try {
			// Implementation - 实现（汉化版）
			List<String> results = performAnalysis(person);
			
			if (results.isEmpty()) {
				resultsArea.setText("未找到轨迹数据");
				statusLabel.setText("无数据");
			} else {
				resultsArea.setText(String.join("\n", results));
				statusLabel.setText("分析完成: " + results.size() + " 条记录");
			}
		} catch (Exception e) {
			resultsArea.setText("分析失败: " + e.getMessage());
			statusLabel.setText("分析错误");
		}
	}

	private List<String> performAnalysis(String person) {
		// Implementation - 实现（汉化版）
		return java.util.Collections.emptyList();
	}

	private void exportReport() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("导出分析报告");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("文本文件", "*.txt"));
		File file = chooser.showSaveDialog(this);

		if (file != null) {
			try {
				exportToFile(file);
				statusLabel.setText("已导出到: " + file.getName());
			} catch (Exception e) {
				statusLabel.setText("导出失败: " + e.getMessage());
			}
		}
	}

	private void exportToFile(File file) throws Exception {
		try (Writer writer = new FileWriter(file)) {
			writer.write(resultsArea.getText());
		}
	}

	public void refresh() {
		statusLabel.setText("已刷新");
		AppLog.info("轨迹分析面板已刷新");
	}
}
