package fqlite.log;

import java.util.List;

import fqlite.base.GUI;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Application log window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class AppLogWindow extends Stage {

	private GUI gui;
	private TextArea logArea;
	private ComboBox<String> levelCombo;
	private Label statusLabel;

	public AppLogWindow() {
		initModality(Modality.APPLICATION_MODAL);
		setTitle("应用程序日志");
		setWidth(800);
		setHeight(550);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// Level filter - 级别过滤（汉化版）
		Label levelLabel = new Label("日志级别:");
		grid.add(levelLabel, 0, row);

		levelCombo = new ComboBox<>();
		ObservableList<String> levels = FXCollections.observableArrayList(
			"全部", "信息 (INFO)", "警告 (WARN)", "错误 (ERROR)", "调试 (DEBUG)"
		);
		levelCombo.setItems(levels);
		levelCombo.setValue("全部");
		grid.add(levelCombo, 1, row);
		row++;

		// Log display - 日志显示（汉化版）
		logArea = new TextArea();
		logArea.setPrefRowCount(18);
		logArea.setEditable(false);
		logArea.setText("日志内容将显示在此处\n\n[INFO] 应用程序启动\n[INFO] 加载配置完成\n[INFO] 就绪");
		grid.add(logArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button clearButton = new Button("清除日志");
		clearButton.setOnAction(e -> {
			logArea.clear();
			statusLabel.setText("日志已清除");
		});

		Button exportButton = new Button("导出日志...");
		exportButton.setOnAction(e -> exportLog());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(clearButton, exportButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void exportLog() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("导出日志");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("文本文件", "*.txt", "*.log"));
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
			writer.write(logArea.getText());
		}
	}

	public void show() {
		super.show();
	}
}
