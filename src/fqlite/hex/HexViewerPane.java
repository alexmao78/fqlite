package fqlite.hex;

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
 * Hex viewer pane. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class HexViewerPane extends VBox {

	private GUI gui;
	private TextArea hexArea;
	private ComboBox<String> viewModeCombo;
	private Label statusLabel;

	public HexViewerPane(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("十六进制查看器");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// View mode - 显示模式（汉化版）
		Label modeLabel = new Label("显示模式:");
		grid.add(modeLabel, 0, row);

		viewModeCombo = new ComboBox<>();
		ObservableList<String> modes = FXCollections.observableArrayList(
			"混合显示 (Hex + ASCII)",
			"仅十六进制",
			"仅 ASCII 文本",
			"Protobuf 解码",
			"JSON 树形"
		);
		viewModeCombo.setItems(modes);
		viewModeCombo.setValue("混合显示 (Hex + ASCII)");
		grid.add(viewModeCombo, 1, row);
		row++;

		getChildren().add(grid);

		// Hex display - 十六进制显示（汉化版）
		hexArea = new TextArea();
		hexArea.setPrefRowCount(20);
		hexArea.setEditable(false);
		hexArea.setText("选择数据后显示十六进制视图\n\n00000000: 37 7f 64 0a 25 8c 5d 19  00 00 00 00 00 00 00 00\n" +
			"00000010: 02 00 00 00 01 00 00 00  00 00 00 00 00 00 00 00");
		getChildren().add(hexArea);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	public void setData(byte[] data) {
		try {
			String mode = viewModeCombo.getValue();
			hexArea.setText(formatData(data, mode));
			statusLabel.setText("已加载 " + data.length + " 字节");
		} catch (Exception e) {
			hexArea.setText("加载失败: " + e.getMessage());
			statusLabel.setText("错误");
		}
	}

	private String formatData(byte[] data, String mode) {
		// Implementation - 实现（汉化版）
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < Math.min(data.length, 256); i++) {
			if (i % 16 == 0) {
				sb.append(String.format("%08X: ", i));
			}
			sb.append(String.format("%02X ", data[i]));
			if (i % 16 == 15) {
				sb.append("\n");
			}
		}
		return sb.toString();
	}

	public void refresh() {
		statusLabel.setText("已刷新");
		AppLog.info("十六进制视图已刷新");
	}
}
