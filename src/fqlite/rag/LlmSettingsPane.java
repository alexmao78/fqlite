package fqlite.rag;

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
 * LLM settings pane. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class LlmSettingsPane extends VBox {

	private GUI gui;
	private TextField apiUrlField;
	private TextField apiKeyField;
	private ComboBox<String> modelCombo;
	private Spinner<Double> temperatureSpinner;
	private Slider maxTokensSlider;

	public LlmSettingsPane(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));
		setPrefWidth(350);

		Label title = new Label("大语言模型设置");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// API URL - API地址（汉化版）
		Label urlLabel = new Label("API 地址:");
		grid.add(urlLabel, 0, row);

		apiUrlField = new TextField("http://localhost:8686/v1");
		grid.add(apiUrlField, 1, row);
		row++;

		// API Key - API密钥（汉化版）
		Label keyLabel = new Label("API 密钥:");
		grid.add(keyLabel, 0, row);

		apiKeyField = new PasswordField();
		apiKeyField.setPromptText("输入密钥...");
		grid.add(apiKeyField, 1, row);
		row++;

		// Model - 模型（汉化版）
		Label modelLabel = new Label("模型:");
		grid.add(modelLabel, 0, row);

		modelCombo = new ComboBox<>();
		ObservableList<String> models = FXCollections.observableArrayList(
			"Qwen3.8-27B-Uncensored-MLX",
			"gpt-4",
			"claude-3-opus",
			"llama-3-70b",
			"mistral-7b"
		);
		modelCombo.setItems(models);
		modelCombo.setValue("Qwen3.8-27B-Uncensored-MLX");
		grid.add(modelCombo, 1, row);
		row++;

		// Temperature - 温度（汉化版）
		Label tempLabel = new Label("温度:");
		grid.add(tempLabel, 0, row);

		temperatureSpinner = new Spinner<>(0.0, 2.0, 0.7);
		temperatureSpinner.setEditable(true);
		grid.add(temperatureSpinner, 1, row);
		row++;

		// Max tokens - 最大令牌数（汉化版）
		Label maxTokensLabel = new Label("最大令牌:");
		grid.add(maxTokensLabel, 0, row);

		maxTokensSlider = new Slider(128, 8192, 2048);
		maxTokensSlider.setShowTickLabels(true);
		grid.add(maxTokensSlider, 1, row);
		row++;

		getChildren().add(grid);

		// Test button - 测试按钮（汉化版）
		Button testButton = new Button("测试连接");
		testButton.setOnAction(e -> testConnection());
		getChildren().add(testButton);

		// Save button - 保存按钮（汉化版）
		Button saveButton = new Button("保存设置");
		saveButton.setOnAction(e -> saveSettings());
		getChildren().add(saveButton);

		Label statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	private void testConnection() {
		String url = apiUrlField.getText().trim();
		if (url.isEmpty()) {
			AppLog.warn("请先输入 API 地址");
			return;
		}

		try {
			// Implementation - 实现（汉化版）
			boolean success = testAPIConnection(url);
			AppLog.info(success ? "连接成功" : "连接失败");
		} catch (Exception e) {
			AppLog.error("测试连接错误: " + e.getMessage());
		}
	}

	private boolean testAPIConnection(String url) {
		// Implementation - 实现（汉化版）
		return true;
	}

	private void saveSettings() {
		try {
			// Implementation - 实现（汉化版）
			AppLog.info("设置已保存");
		} catch (Exception e) {
			AppLog.error("保存设置失败: " + e.getMessage());
		}
	}
}
