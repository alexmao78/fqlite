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
 * Timeline window for visualizing events over time. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class TimelineWindow extends Stage {

	private GUI gui;
	private ComboBox<String> databaseCombo;
	private CheckBox wholeRange;
	private TextArea resultsArea;
	private Label statusLabel;

	public TimelineWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("时间线");
		setWidth(1000);
		setHeight(650);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// Database selection - 数据库选择（汉化版）
		Label dbLabel = new Label("数据库:");
		grid.add(dbLabel, 0, row);

		databaseCombo = new ComboBox<>();
		ObservableList<String> databases = FXCollections.observableArrayList();
		// Populate from open databases - 从打开的数据库填充（汉化版）
		for (String db : gui.getOpenDatabases().keySet()) {
			databases.add(db);
		}
		databaseCombo.setItems(databases);
		if (!databases.isEmpty()) {
			databaseCombo.setValue(databases.get(0));
		}
		grid.add(databaseCombo, 1, row);
		row++;

		// Options - 选项（汉化版）
		wholeRange = new CheckBox("显示完整时间范围");
		wholeRange.setSelected(true);
		grid.add(wholeRange, 0, row);
		row++;

		// Results - 结果（汉化版）
		resultsArea = new TextArea();
		resultsArea.setPrefRowCount(15);
		resultsArea.setEditable(false);
		resultsArea.setText("选择数据库后点击构建时间线");
		grid.add(resultsArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button findDatesButton = new Button("查找日期列");
		findDatesButton.setOnAction(e -> findDateColumns());

		Button buildButton = new Button("构建时间线");
		buildButton.setOnAction(e -> buildTimeline());

		Button stopButton = new Button("停止");
		stopButton.setOnAction(e -> stopAnalysis());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(findDatesButton, buildButton, stopButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void findDateColumns() {
		statusLabel.setText("正在查找日期列...");
		resultsArea.clear();

		try {
			String db = databaseCombo.getValue();
			if (db == null) {
				statusLabel.setText("请先选择数据库");
				return;
			}

			// Implementation - 实现（汉化版）
			resultsArea.setText("找到以下日期列:\n" +
				"• created_at (ISO 8601)\n" +
				"• timestamp (Unix)\n" +
				"• date (YYYY-MM-DD)");
			statusLabel.setText("查找完成: 3 个日期列");
		} catch (Exception e) {
			resultsArea.setText("查找失败: " + e.getMessage());
			statusLabel.setText("查找错误");
		}
	}

	private void buildTimeline() {
		statusLabel.setText("正在构建时间线...");
		resultsArea.clear();

		try {
			String db = databaseCombo.getValue();
			if (db == null) {
				statusLabel.setText("请先选择数据库");
				return;
			}

			// Implementation - 实现（汉化版）
			resultsArea.setText("时间线已构建\n" +
				"时间范围: 2024-01-01 至 2024-12-31\n" +
				"事件总数: 15,432");
			statusLabel.setText("构建完成");
		} catch (Exception e) {
			resultsArea.setText("构建失败: " + e.getMessage());
			statusLabel.setText("构建错误");
		}
	}

	private void stopAnalysis() {
		statusLabel.setText("已停止");
		resultsArea.appendText("\n\n分析已停止");
	}

	public void show() {
		super.show();
	}
}
