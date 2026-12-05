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

/**
 * Column selection dialog. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class ColumnSelectionDialog extends Dialog<List<String>> {

	private GUI gui;
	private ListView<String> columnList;
	private Label statusLabel;

	public ColumnSelectionDialog(GUI gui, List<String> columns) {
		this.gui = gui;

		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("选择列");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// Column list - 列列表（汉化版）
		Label columnLabel = new Label("选择要导出的列:");
		grid.add(columnLabel, 0, row);

		columnList = new ListView<>(FXCollections.observableArrayList(columns));
		columnList.setPrefHeight(300);
		grid.add(columnList, 0, row + 1);
		row += 2;

		// Status - 状态（汉化版）
		statusLabel = new Label("已选择 " + columns.size() + " 列");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button selectAllButton = new Button("全选");
		selectAllButton.setOnAction(e -> {
			columnList.getSelectionModel().selectAll();
			statusLabel.setText("已选择全部 " + columns.size() + " 列");
		});

		Button invertButton = new Button("反选");
		invertButton.setOnAction(e -> {
			for (String col : columnList.getItems()) {
				columnList.getSelectionModel().select(!columnList.getSelectionModel().getSelectedItems().contains(col));
			}
			statusLabel.setText("已反选");
		});

		Button okButton = new Button("确定");
		okButton.setOnAction(e -> {
			setResult(columnList.getSelectionModel().getSelectedItems());
			close();
		});

		Button cancelButton = new Button("取消");
		cancelButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(selectAllButton, invertButton, okButton, cancelButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}
}
