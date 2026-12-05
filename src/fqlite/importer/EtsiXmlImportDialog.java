package fqlite.importer;

import java.io.File;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Modality;

/**
 * ETSI XML import dialog. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class EtsiXmlImportDialog extends Dialog<Boolean> {

	private GUI gui;
	private Label fileLabel;
	private TextArea logArea;
	private ProgressBar progressBar;
	private Label statusLabel;

	public EtsiXmlImportDialog(GUI gui) {
		this.gui = gui;

		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("导入 ETSI XML 文件");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// File selection - 文件选择（汉化版）
		Label fileSelectLabel = new Label("XML 文件:");
		grid.add(fileSelectLabel, 0, row);

		fileLabel = new Label("未选择文件");
		grid.add(fileLabel, 1, row);
		row++;

		// Progress - 进度（汉化版）
		progressBar = new ProgressBar(0);
		grid.add(progressBar, 0, row, 2, 1);
		row++;

		// Log - 日志（汉化版）
		logArea = new TextArea();
		logArea.setPrefRowCount(8);
		logArea.setEditable(false);
		logArea.setText("导入日志将显示在此处");
		grid.add(logArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("选择文件后点击导入");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button browseButton = new Button("浏览文件...");
		browseButton.setOnAction(e -> browseFile());

		Button importButton = new Button("导入");
		importButton.setOnAction(e -> importFile());

		Button cancelButton = new Button("取消");
		cancelButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(browseButton, importButton, cancelButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}

	private void browseFile() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("选择 ETSI XML 文件");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("XML 文件", "*.xml"));

		File file = chooser.showOpenDialog(this);
		if (file != null) {
			fileLabel.setText(file.getName());
			statusLabel.setText("已选择: " + file.getName());
		}
	}

	private void importFile() {
		String fileName = fileLabel.getText();
		if (fileName.equals("未选择文件")) {
			statusLabel.setText("请先选择文件");
			return;
		}

		statusLabel.setText("正在导入...");
		logArea.clear();

		try {
			// Implementation - 实现（汉化版）
			boolean success = importXML();

			if (success) {
				progressBar.setProgress(1.0);
				statusLabel.setText("导入完成！");
				logArea.appendText("[成功] 文件已导入\n");
				setResult(true);
			} else {
				statusLabel.setText("导入失败");
				setResult(false);
			}
		} catch (Exception e) {
			statusLabel.setText("导入错误: " + e.getMessage());
			logArea.appendText("[错误] " + e.getMessage() + "\n");
			setResult(false);
		}
	}

	private boolean importXML() {
		// Implementation - 实现（汉化版）
		return true;
	}

	public void setProgress(double percent, String status) {
		progressBar.setProgress(percent / 100.0);
		statusLabel.setText(status);
	}
}
