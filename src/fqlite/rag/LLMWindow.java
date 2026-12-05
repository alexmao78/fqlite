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
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * LLM (Large Language Model) window for RAG functionality. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class LLMWindow extends Stage {

	private GUI gui;
	private TextField apiUrlField;
	private TextField apiKeyField;
	private ComboBox<String> modelCombo;
	private TextArea promptArea;
	private TextArea responseArea;
	private Label statusLabel;

	public LLMWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("大语言模型 (RAG)");
		setWidth(800);
		setHeight(600);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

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

		apiKeyField = new TextField();
		apiKeyField.setPromptText("输入 API 密钥...");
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
			"llama-3-70b"
		);
		modelCombo.setItems(models);
		modelCombo.setValue("Qwen3.8-27B-Uncensored-MLX");
		grid.add(modelCombo, 1, row);
		row++;

		// Prompt - 提示词（汉化版）
		Label promptLabel = new Label("提示词:");
		grid.add(promptLabel, 0, row);

		promptArea = new TextArea();
		promptArea.setPrefRowCount(5);
		promptArea.setPromptText("输入你的问题或指令...");
		grid.add(promptArea, 0, row + 1);
		row += 2;

		// Response - 响应（汉化版）
		Label responseLabel = new Label("模型响应:");
		grid.add(responseLabel, 0, row);

		responseArea = new TextArea();
		responseArea.setPrefRowCount(8);
		responseArea.setEditable(false);
		responseArea.setText("模型响应将显示在此处");
		grid.add(responseArea, 0, row + 1);
		row += 2;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row);
		row++;

		// Buttons - 按钮（汉化版）
		Button sendButton = new Button("发送");
		sendButton.setOnAction(e -> sendMessage());

		Button clearButton = new Button("清除");
		clearButton.setOnAction(e -> {
			promptArea.clear();
			responseArea.clear();
			statusLabel.setText("已清除");
		});

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(sendButton, clearButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void sendMessage() {
		String prompt = promptArea.getText().trim();
		if (prompt.isEmpty()) {
			statusLabel.setText("请输入提示词");
			return;
		}

		statusLabel.setText("正在发送请求...");
		responseArea.clear();

		try {
			// Implementation - 实现（汉化版）
			String response = callLLM(prompt);
			responseArea.setText(response);
			statusLabel.setText("请求完成");
		} catch (Exception e) {
			responseArea.setText("请求失败: " + e.getMessage());
			statusLabel.setText("请求错误");
		}
	}

	private String callLLM(String prompt) throws Exception {
		// Implementation - 实现（汉化版）
		return "模型响应: " + prompt;
	}

	public void show() {
		super.show();
	}
}
