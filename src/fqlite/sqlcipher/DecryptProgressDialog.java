package fqlite.sqlcipher;

import java.io.File;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;

/**
 * Decrypt progress dialog. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class DecryptProgressDialog extends Dialog<Void> {

	private GUI gui;
	private ProgressBar progressBar;
	private Label statusLabel;
	private Label percentLabel;

	public DecryptProgressDialog(GUI gui, File dbFile) {
		this.gui = gui;

		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("正在解密...");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// File info - 文件信息（汉化版）
		Label fileLabel = new Label("正在解密:");
		grid.add(fileLabel, 0, row);

		Label fileName = new Label(dbFile.getName());
		grid.add(fileName, 1, row);
		row++;

		// Progress bar - 进度条（汉化版）
		progressBar = new ProgressBar(0);
		grid.add(progressBar, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("正在读取文件...");
		grid.add(statusLabel, 0, row);

		percentLabel = new Label("0%");
		grid.add(percentLabel, 1, row);
		row++;

		getContent().setRoot(grid);
	}

	public void setProgress(double percent, String status) {
		progressBar.setProgress(percent / 100.0);
		percentLabel.setText((int) percent + "%");
		statusLabel.setText(status);
	}

	public void setComplete() {
		progressBar.setProgress(1.0);
		percentLabel.setText("100%");
		statusLabel.setText("解密完成！");
	}

	public void setError(String message) {
		statusLabel.setText("错误: " + message);
		AppLog.error("解密错误: " + message);
	}
}
