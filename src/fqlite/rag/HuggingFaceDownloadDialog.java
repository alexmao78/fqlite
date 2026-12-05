package fqlite.rag;

import java.io.File;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;

/**
 * HuggingFace model download dialog. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class HuggingFaceDownloadDialog extends Dialog<Boolean> {

	private GUI gui;
	private ComboBox<String> modelCombo;
	private ProgressBar progressBar;
	private Label statusLabel;
	private Label percentLabel;

	public HuggingFaceDownloadDialog(GUI gui) {
		this.gui = gui;

		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("下载模型");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// Model selection - 模型选择（汉化版）
		Label modelLabel = new Label("选择模型:");
		grid.add(modelLabel, 0, row);

		modelCombo = new ComboBox<>();
		ObservableList<String> models = FXCollections.observableArrayList(
			"all-MiniLM-L6-v2 (英文嵌入)",
			"paraphrase-multilingual-MiniLM-L12-v2 (多语言)",
			"bert-base-chinese (中文)",
			"Qwen-7B (通义千问)"
		);
		modelCombo.setItems(models);
		modelCombo.setValue("all-MiniLM-L6-v2 (英文嵌入)");
		grid.add(modelCombo, 1, row);
		row++;

		// Progress bar - 进度条（汉化版）
		progressBar = new ProgressBar(0);
		grid.add(progressBar, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("选择模型后点击下载");
		grid.add(statusLabel, 0, row);

		percentLabel = new Label("0%");
		grid.add(percentLabel, 1, row);
		row++;

		// Buttons - 按钮（汉化版）
		Button downloadButton = new Button("下载");
		downloadButton.setOnAction(e -> downloadModel());

		Button cancelButton = new Button("取消");
		cancelButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(downloadButton, cancelButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}

	private void downloadModel() {
		String model = modelCombo.getValue();
		if (model == null) {
			statusLabel.setText("请先选择模型");
			return;
		}

		statusLabel.setText("正在下载: " + model);

		try {
			// Implementation - 实现（汉化版）
			boolean success = downloadFromHuggingFace(model);

			if (success) {
				progressBar.setProgress(1.0);
				percentLabel.setText("100%");
				statusLabel.setText("下载完成！");
				setResult(true);
			} else {
				statusLabel.setText("下载失败");
				setResult(false);
			}
		} catch (Exception e) {
			statusLabel.setText("下载错误: " + e.getMessage());
			setResult(false);
		}
	}

	private boolean downloadFromHuggingFace(String model) {
		// Implementation - 实现（汉化版）
		return true;
	}

	public void setProgress(double percent, String status) {
		progressBar.setProgress(percent / 100.0);
		percentLabel.setText((int) percent + "%");
		statusLabel.setText(status);
	}
}
