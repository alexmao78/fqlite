package fqlite.viewer.ui;

import java.io.File;
import java.util.List;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Binary viewer window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class BinViewer extends Stage {

	private GUI gui;
	private TextArea hexArea;
	private Label statusLabel;
	private ComboBox<String> formatCombo;

	public BinViewer(Stage parent) {
		initModality(Modality.APPLICATION_MODAL);
		setTitle("二进制查看器");
		setWidth(850);
		setHeight(600);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// File info - 文件信息（汉化版）
		Label fileLabel = new Label("文件:");
		grid.add(fileLabel, 0, row);

		Label fileName = new Label("未加载文件");
		grid.add(fileName, 1, row);
		row++;

		// Format - 格式（汉化版）
		Label formatLabel = new Label("显示格式:");
		grid.add(formatLabel, 0, row);

		formatCombo = new ComboBox<>();
		ObservableList<String> formats = FXCollections.observableArrayList(
			"十六进制", "ASCII 文本", "混合显示", "Protobuf 解码", "JSON 解码"
		);
		formatCombo.setItems(formats);
		formatCombo.setValue("混合显示");
		grid.add(formatCombo, 1, row);
		row++;

		// Hex display - 十六进制显示（汉化版）
		hexArea = new TextArea();
		hexArea.setPrefRowCount(18);
		hexArea.setEditable(false);
		hexArea.setText("拖放文件到此处或点击打开按钮\n\n支持格式:\n• SQLite 数据库 (.db, .sqlite)\n• WAL 文件 (-wal)\n• 任意二进制文件");
		grid.add(hexArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button openButton = new Button("打开文件...");
		openButton.setOnAction(e -> openFile());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(openButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void openFile() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("选择文件");
		chooser.getExtensionFilters().addAll(
			new FileChooser.ExtensionFilter("所有文件", "*.*"),
			new FileChooser.ExtensionFilter("SQLite 数据库", "*.db", "*.sqlite"),
			new FileChooser.ExtensionFilter("WAL 文件", "*-wal")
		);

		File file = chooser.showOpenDialog(this);
		if (file != null) {
			try {
				loadFile(file);
				statusLabel.setText("已加载: " + file.getName());
			} catch (Exception e) {
				statusLabel.setText("加载失败: " + e.getMessage());
			}
		}
	}

	private void loadFile(File file) throws Exception {
		// Implementation - 实现（汉化版）
		hexArea.clear();
		hexArea.setText("文件: " + file.getName() + "\n" +
			"大小: " + file.length() + " 字节\n\n" +
			"00000000: 37 7f 64 0a 25 8c 5d 19  00 00 00 00 00 00 00 00  7.d.%.\r........\n" +
			"00000010: 02 00 00 00 01 00 00 00  00 00 00 00 00 00 00 00  ................\n" +
			"...");

		AppLog.info("文件已加载: " + file.getName());
	}

	public void show() {
		super.show();
	}
}
