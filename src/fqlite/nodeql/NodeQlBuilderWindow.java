package fqlite.nodeql;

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
 * NodeQL builder window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class NodeQlBuilderWindow extends Stage {

	private GUI gui;
	private ComboBox<String> tableCombo;
	private ListView<String> columnList;
	private TextArea queryArea;
	private Label statusLabel;

	public NodeQlBuilderWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("NodeQL 构建器");
		setWidth(800);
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

		// Column list - 列列表（汉化版）
		Label columnLabel = new Label("选择列:");
		grid.add(columnLabel, 0, row);

		columnList = new ListView<>();
		columnList.setPrefHeight(200);
		grid.add(columnList, 0, row + 1);
		row += 2;

		// Query display - 查询显示（汉化版）
		Label queryLabel = new Label("生成的 NodeQL:");
		grid.add(queryLabel, 0, row);

		queryArea = new TextArea();
		queryArea.setPrefRowCount(5);
		queryArea.setEditable(false);
		queryArea.setText("选择列后自动生成查询语句");
		grid.add(queryArea, 0, row + 1);
		row += 2;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button generateButton = new Button("生成查询");
		generateButton.setOnAction(e -> generateQuery());

		Button copyButton = new Button("复制查询");
		copyButton.setOnAction(e -> copyQuery());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(generateButton, copyButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void generateQuery() {
		String table = tableCombo.getValue();
		if (table == null) {
			statusLabel.setText("请先选择数据表");
			return;
		}

		List<String> selectedColumns = columnList.getSelectionModel().getSelectedItems();
		if (selectedColumns.isEmpty()) {
			statusLabel.setText("请选择至少一个列");
			return;
		}

		try {
			String query = buildNodeQL(table, selectedColumns);
			queryArea.setText(query);
			statusLabel.setText("查询已生成");
		} catch (Exception e) {
			queryArea.setText("生成失败: " + e.getMessage());
			statusLabel.setText("生成错误");
		}
	}

	private String buildNodeQL(String table, List<String> columns) {
		// Implementation - 实现（汉化版）
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT\n");
		for (int i = 0; i < columns.size(); i++) {
			sb.append("  ").append(columns.get(i));
			if (i < columns.size() - 1) sb.append(",");
			sb.append("\n");
		}
		sb.append("FROM ").append(table);
		return sb.toString();
	}

	private void copyQuery() {
		String query = queryArea.getText();
		if (query != null && !query.isEmpty()) {
			javafx.scene.input.Clipboard.getSystemClipboard()
				.setContent(new javafx.scene.input.StringContent(query));
			statusLabel.setText("已复制到剪贴板");
		} else {
			statusLabel.setText("没有可复制的内容");
		}
	}

	public void show() {
		super.show();
	}
}
