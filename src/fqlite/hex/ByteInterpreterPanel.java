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
 * Byte interpreter panel. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class ByteInterpreterPanel extends VBox {

	private GUI gui;
	private ComboBox<String> typeCombo;
	private TextArea interpretationArea;
	private Label statusLabel;

	public ByteInterpreterPanel(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));
		setPrefWidth(350);

		Label title = new Label("字节解释器");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Type selection - 类型选择（汉化版）
		Label typeLabel = new Label("数据类型:");
		grid.add(typeLabel, 0, row);

		typeCombo = new ComboBox<>();
		ObservableList<String> types = FXCollections.observableArrayList(
			"自动检测",
			"整数 (Int32/Int64)",
			"浮点数 (Float/Double)",
			"UTF-8 字符串",
			"Base64 编码",
			"十六进制",
			"JSON",
			"Protobuf",
			"Bplist (Apple)"
		);
		typeCombo.setItems(types);
		typeCombo.setValue("自动检测");
		grid.add(typeCombo, 1, row);
		row++;

		getChildren().add(grid);

		// Interpretation - 解释结果（汉化版）
		Label interpTitle = new Label("解释结果");
		interpTitle.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
		getChildren().add(interpTitle);

		interpretationArea = new TextArea();
		interpretationArea.setPrefRowCount(10);
		interpretationArea.setEditable(false);
		interpretationArea.setText("选择字节范围后显示解释结果");
		getChildren().add(interpretationArea);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	public void interpret(byte[] data) {
		try {
			String type = typeCombo.getValue();
			String result = interpretData(data, type);
			interpretationArea.setText(result);
			statusLabel.setText("解释完成");
		} catch (Exception e) {
			interpretationArea.setText("解释失败: " + e.getMessage());
			statusLabel.setText("解释错误");
		}
	}

	private String interpretData(byte[] data, String type) {
		// Implementation - 实现（汉化版）
		switch (type) {
			case "整数 (Int32/Int64)":
				return "整数值: " + new String(data);
			case "浮点数 (Float/Double)":
				return "浮点值: " + new String(data);
			case "UTF-8 字符串":
				return "文本: " + new String(data);
			default:
				return "数据 (" + type + "):\n" + bytesToHex(data);
		}
	}

	private String bytesToHex(byte[] data) {
		StringBuilder sb = new StringBuilder();
		for (byte b : data) {
			sb.append(String.format("%02X ", b));
		}
		return sb.toString();
	}
}
