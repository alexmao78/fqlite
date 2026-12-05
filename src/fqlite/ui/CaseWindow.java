package fqlite.ui;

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
 * Case management window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class CaseWindow extends Stage {

	private GUI gui;
	private int mode; // 0 = open, 1 = view
	private ComboBox<String> caseCombo;
	private TextArea resultsArea;
	private Label statusLabel;

	public CaseWindow(GUI gui, int mode) {
		this.gui = gui;
		this.mode = mode;
		initModality(Modality.APPLICATION_MODAL);
		setTitle(mode == 0 ? "打开案件" : "案件概览");
		setWidth(900);
		setHeight(650);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// Case selection - 案件选择（汉化版）
		Label caseLabel = new Label("案件:");
		grid.add(caseLabel, 0, row);

		caseCombo = new ComboBox<>();
		ObservableList<String> cases = FXCollections.observableArrayList();
		caseCombo.setItems(cases);
		grid.add(caseCombo, 1, row);
		row++;

		// Results - 结果（汉化版）
		resultsArea = new TextArea();
		resultsArea.setPrefRowCount(15);
		resultsArea.setEditable(false);
		resultsArea.setText(mode == 0 ? "选择案件文件夹或点击打开" : "选择案件查看概览");
		grid.add(resultsArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button openButton = new Button("打开文件夹...");
		openButton.setOnAction(e -> openCaseFolder());

		Button searchButton = new Button("搜索案件...");
		searchButton.setOnAction(e -> searchCases());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(openButton, searchButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	public void setMode(int mode) {
		this.mode = mode;
		setTitle(mode == 0 ? "打开案件" : "案件概览");
	}

	private void openCaseFolder() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("选择案件文件夹");
		File folder = chooser.showOpenDialog(this);

		if (folder != null) {
			try {
				openCase(folder);
				statusLabel.setText("已打开: " + folder.getName());
			} catch (Exception e) {
				statusLabel.setText("打开失败: " + e.getMessage());
			}
		}
	}

	private void openCase(File folder) throws Exception {
		resultsArea.clear();
		resultsArea.setText("案件: " + folder.getName() + "\n");

		// List files in case - 列出案件文件（汉化版）
		File[] files = folder.listFiles();
		if (files != null) {
			for (File file : files) {
				resultsArea.appendText("• " + file.getName() + "\n");
			}
		}

		statusLabel.setText("加载完成: " + (files != null ? files.length : 0) + " 个文件");
	}

	private void searchCases() {
		statusLabel.setText("正在搜索案件...");
		resultsArea.clear();

		try {
			// Implementation - 实现（汉化版）
			resultsArea.setText("找到以下案件:\n");
			statusLabel.setText("搜索完成");
		} catch (Exception e) {
			resultsArea.setText("搜索失败: " + e.getMessage());
			statusLabel.setText("搜索错误");
		}
	}

	public void show() {
		super.show();
	}
}
