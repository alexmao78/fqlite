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
 * Timeline view for visualizing events. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class TimelineView extends VBox {

	private GUI gui;
	private TextArea timelineArea;
	private ComboBox<String> granularityCombo;
	private Label statusLabel;

	public TimelineView(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("时间线视图");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Granularity - 粒度（汉化版）
		Label granLabel = new Label("时间粒度:");
		grid.add(granLabel, 0, row);

		granularityCombo = new ComboBox<>();
		ObservableList<String> granularities = FXCollections.observableArrayList(
			"按年", "按季度", "按月", "按周", "按天", "按小时"
		);
		granularityCombo.setItems(granularities);
		granularityCombo.setValue("按月");
		grid.add(granularityCombo, 1, row);
		row++;

		getChildren().add(grid);

		// Timeline display - 时间线显示（汉化版）
		timelineArea = new TextArea();
		timelineArea.setPrefRowCount(15);
		timelineArea.setEditable(false);
		timelineArea.setText("加载数据后显示时间线\n\n2024-01: ██░░░░░░░░ 5 事件\n" +
			"2024-02: ███░░░░░░░ 12 事件\n" +
			"2024-03: █████░░░░░ 28 事件\n" +
			"...");
		getChildren().add(timelineArea);

		// Buttons - 按钮（汉化版）
		Button refreshButton = new Button("刷新");
		refreshButton.setOnAction(e -> refresh());

		Button exportButton = new Button("导出时间线...");
		exportButton.setOnAction(e -> exportTimeline());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(refreshButton, exportButton);
		getChildren().add(buttons);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	public void showTimeline(List<String> events) {
		try {
			String granularity = granularityCombo.getValue();
			timelineArea.clear();

			StringBuilder sb = new StringBuilder();
			sb.append("时间线 (").append(granularity).append("):\n\n");

			for (String event : events) {
				sb.append(event).append("\n");
			}

			timelineArea.setText(sb.toString());
			statusLabel.setText("已加载 " + events.size() + " 个事件");
		} catch (Exception e) {
			timelineArea.setText("加载失败: " + e.getMessage());
			statusLabel.setText("错误");
		}
	}

	private void refresh() {
		statusLabel.setText("正在刷新...");
		try {
			// Implementation - 实现（汉化版）
			statusLabel.setText("已刷新");
			AppLog.info("时间线视图已刷新");
		} catch (Exception e) {
			statusLabel.setText("刷新失败: " + e.getMessage());
		}
	}

	private void exportTimeline() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("导出时间线");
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
			writer.write(timelineArea.getText().replace("\n", "\r\n"));
		}
	}

	public void refresh() {
		statusLabel.setText("已刷新");
		AppLog.info("时间线视图已刷新");
	}
}
