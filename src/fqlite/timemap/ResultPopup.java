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
 * Result popup for displaying query results. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class ResultPopup extends VBox {

	private GUI gui;
	private TextArea resultArea;
	private Label statusLabel;

	public ResultPopup(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));
		setPrefWidth(400);

		Label title = new Label("查询结果");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		resultArea = new TextArea();
		resultArea.setPrefRowCount(10);
		resultArea.setEditable(false);
		resultArea.setText("查询结果将显示在此处");
		getChildren().add(resultArea);

		// Buttons - 按钮（汉化版）
		Button copyButton = new Button("复制结果");
		copyButton.setOnAction(e -> copyResults());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> clear());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(copyButton, closeButton);
		getChildren().add(buttons);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	public void showResults(List<String> results) {
		if (results == null || results.isEmpty()) {
			resultArea.setText("无结果");
			statusLabel.setText("0 条记录");
		} else {
			resultArea.setText(String.join("\n", results));
			statusLabel.setText(results.size() + " 条记录");
		}
	}

	public void showSingleResult(String result) {
		resultArea.setText(result);
		statusLabel.setText("1 条记录");
	}

	private void copyResults() {
		String text = resultArea.getText();
		if (text != null && !text.isEmpty()) {
			javafx.scene.input.Clipboard.getSystemClipboard()
				.setContent(new javafx.scene.input.StringContent(text));
			statusLabel.setText("已复制到剪贴板");
		} else {
			statusLabel.setText("没有可复制的内容");
		}
	}

	public void clear() {
		resultArea.clear();
		statusLabel.setText("已清除");
	}

	public void refresh() {
		statusLabel.setText("已刷新");
		AppLog.info("结果面板已刷新");
	}
}
