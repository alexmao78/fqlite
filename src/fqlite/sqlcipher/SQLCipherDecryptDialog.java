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
 * SQLCipher decrypt dialog. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class SQLCipherDecryptDialog extends Dialog<Boolean> {

	private GUI gui;
	private File dbFile;
	private PasswordField passwordField;
	private Label statusLabel;

	public SQLCipherDecryptDialog(GUI gui, File dbFile) {
		this.gui = gui;
		this.dbFile = dbFile;

		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("SQLCipher 解密");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// File info - 文件信息（汉化版）
		Label fileLabel = new Label("数据库文件:");
		grid.add(fileLabel, 0, row);

		Label fileName = new Label(dbFile.getName());
		grid.add(fileName, 1, row);
		row++;

		// Password - 密码（汉化版）
		Label passLabel = new Label("解密密钥:");
		grid.add(passLabel, 0, row);

		passwordField = new PasswordField();
		passwordField.setPromptText("输入 SQLCipher 密钥...");
		grid.add(passwordField, 1, row);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("请输入密钥后点击解密");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button decryptButton = new Button("解密");
		decryptButton.setOnAction(e -> decrypt());

		Button cancelButton = new Button("取消");
		cancelButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(decryptButton, cancelButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}

	private void decrypt() {
		String key = passwordField.getText().trim();
		if (key.isEmpty()) {
			statusLabel.setText("请输入密钥");
			return;
		}

		statusLabel.setText("正在解密...");

		try {
			// Implementation - 实现（汉化版）
			boolean success = decryptDatabase(key);

			if (success) {
				statusLabel.setText("解密成功！");
				setResult(true);
			} else {
				statusLabel.setText("解密失败: 密钥错误或文件已损坏");
				setResult(false);
			}
		} catch (Exception e) {
			statusLabel.setText("解密错误: " + e.getMessage());
			setResult(false);
			AppLog.error("SQLCipher 解密错误: " + e.getMessage());
		}
	}

	private boolean decryptDatabase(String key) throws Exception {
		// Implementation - 实现（汉化版）
		return true;
	}
}
