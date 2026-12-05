package fqlite.fts;

import java.util.List;
import java.util.Optional;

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
 * Full-text search dialog. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class SearchDialog extends Dialog<String> {

	private GUI gui;
	private TextField searchField;
	private ComboBox<String> tableCombo;
	private CheckBox caseSensitive;
	private CheckBox wholeWord;
	private TextArea resultsArea;
	private Label statusLabel;

	public SearchDialog(GUI gui) {
		this.gui = gui;
		initOwner(gui.getStage());
		initModality(Modality.APPLICATION_MODAL);
		getTitle().setText("全文搜索");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// Search field - 搜索字段（汉化版）
		Label searchLabel = new Label("搜索内容:");
		grid.add(searchLabel, 0, row);

		searchField = new TextField();
		searchField.setPromptText("输入搜索关键词...");
		grid.add(searchField, 1, row);
		row++;

		// Table selection - 表选择（汉化版）
		Label tableLabel = new Label("搜索范围:");
		grid.add(tableLabel, 0, row);

		tableCombo = new ComboBox<>();
		ObservableList<String> tables = FXCollections.observableArrayList(
			"所有表", "仅当前表"
		);
		tableCombo.setItems(tables);
		tableCombo.setValue("所有表");
		grid.add(tableCombo, 1, row);
		row++;

		// Options - 选项（汉化版）
		caseSensitive = new CheckBox("区分大小写");
		grid.add(caseSensitive, 0, row);

		wholeWord = new CheckBox("全词匹配");
		grid.add(wholeWord, 1, row);
		row++;

		// Results - 结果（汉化版）
		Label resultsLabel = new Label("搜索结果:");
		grid.add(resultsLabel, 0, row);

		resultsArea = new TextArea();
		resultsArea.setPrefRowCount(10);
		resultsArea.setEditable(false);
		resultsArea.setText("输入关键词后点击搜索");
		grid.add(resultsArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button searchButton = new Button("搜索");
		searchButton.setOnAction(e -> performSearch());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(searchButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}

	private void performSearch() {
		String query = searchField.getText().trim();
		if (query.isEmpty()) {
			statusLabel.setText("请输入搜索内容");
			return;
		}

		statusLabel.setText("正在搜索...");
		resultsArea.clear();

		try {
			// Perform search - 执行搜索（汉化版）
			List<String> results = performSearchInDatabase(query);

			if (results.isEmpty()) {
				resultsArea.setText("未找到匹配结果");
				statusLabel.setText("搜索完成: 0 条结果");
			} else {
				resultsArea.setText(String.join("\n", results));
				statusLabel.setText("搜索完成: " + results.size() + " 条结果");
			}
		} catch (Exception e) {
			resultsArea.setText("搜索出错: " + e.getMessage());
			statusLabel.setText("搜索失败");
			AppLog.error("搜索错误: " + e.getMessage());
		}
	}

	private List<String> performSearchInDatabase(String query) {
		// Implementation - 实现（汉化版）
		return java.util.Collections.emptyList();
	}
}
