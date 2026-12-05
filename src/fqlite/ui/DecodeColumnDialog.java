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

/**
 * Decode column dialog for BLOB data. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class DecodeColumnDialog extends Dialog<String> {

	private GUI gui;
	private ComboBox<String> columnCombo;
	private ComboBox<String> formatCombo;
	private TextArea previewArea;
	private Label statusLabel;

	public DecodeColumnDialog(GUI gui) {
		this.gui = gui;
		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("解码列数据");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// Column selection - 列选择（汉化版）
		Label colLabel = new Label("选择列:");
		grid.add(colLabel, 0, row);

		columnCombo = new ComboBox<>();
		ObservableList<String> columns = FXCollections.observableArrayList();
		columnCombo.setItems(columns);
		grid.add(columnCombo, 1, row);
		row++;

		// Format selection - 格式选择（汉化版）
		Label formatLabel = new Label("数据格式:");
		grid.add(formatLabel, 0, row);

		formatCombo = new ComboBox<>();
		ObservableList<String> formats = FXCollections.observableArrayList(
			"自动检测",
			"JSON",
			"Base64",
			"UTF-8 文本",
			"十六进制",
			"Protobuf",
			"Bplist (Apple)",
			"Sendbird 消息"
		);
		formatCombo.setItems(formats);
		formatCombo.setValue("自动检测");
		grid.add(formatCombo, 1, row);
		row++;

		// Preview - 预览（汉化版）
		Label previewLabel = new Label("解码预览:");
		grid.add(previewLabel, 0, row);

		previewArea = new TextArea();
		previewArea.setPrefRowCount(8);
		previewArea.setEditable(false);
		previewArea.setText("选择列和格式后显示解码结果");
		grid.add(previewArea, 0, row + 1);
		row += 2;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button decodeButton = new Button("解码");
		decodeButton.setOnAction(e -> decode());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(decodeButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}

	private void decode() {
		String column = columnCombo.getValue();
		String format = formatCombo.getValue();

		if (column == null) {
			statusLabel.setText("请先选择列");
			return;
		}

		statusLabel.setText("正在解码...");
		previewArea.clear();

		try {
			// Implementation - 实现（汉化版）
			String decoded = decodeColumn(column, format);
			previewArea.setText(decoded);
			statusLabel.setText("解码完成");
			setResult(decoded);
		} catch (Exception e) {
			previewArea.setText("解码失败: " + e.getMessage());
			statusLabel.setText("解码错误");
		}
	}

	private String decodeColumn(String column, String format) {
		// Implementation - 实现（汉化版）
		return "解码结果: " + column + " (" + format + ")";
	}
}
