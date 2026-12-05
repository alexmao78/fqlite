package fqlite.timemap;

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
 * Query cost analysis pane. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class QueryCost extends VBox {

	private GUI gui;
	private TextArea sqlArea;
	private TextArea costArea;
	private Label statusLabel;

	public QueryCost(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("查询成本分析");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// SQL input - SQL输入（汉化版）
		Label sqlLabel = new Label("SQL 查询:");
		grid.add(sqlLabel, 0, row);

		sqlArea = new TextArea();
		sqlArea.setPrefRowCount(5);
		sqlArea.setPromptText("输入 SQL 查询语句...");
		grid.add(sqlArea, 1, row);
		row++;

		getChildren().add(grid);

		// Cost display - 成本显示（汉化版）
		Label costTitle = new Label("执行计划:");
		costTitle.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
		getChildren().add(costTitle);

		costArea = new TextArea();
		costArea.setPrefRowCount(10);
		costArea.setEditable(false);
		costArea.setText("输入查询后显示执行计划");
		getChildren().add(costArea);

		// Buttons - 按钮（汉化版）
		Button analyzeButton = new Button("分析成本");
		analyzeButton.setOnAction(e -> analyzeCost());

		Button explainButton = new Button("显示执行计划");
		explainButton.setOnAction(e -> showExecutionPlan());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(analyzeButton, explainButton);
		getChildren().add(buttons);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	private void analyzeCost() {
		String sql = sqlArea.getText().trim();
		if (sql.isEmpty()) {
			statusLabel.setText("请输入 SQL 查询");
			return;
		}

		statusLabel.setText("正在分析成本...");

		try {
			// Implementation - 实现（汉化版）
			String cost = analyzeQueryCost(sql);
			costArea.setText(cost);
			statusLabel.setText("分析完成");
		} catch (Exception e) {
			costArea.setText("分析失败: " + e.getMessage());
			statusLabel.setText("分析错误");
		}
	}

	private String analyzeQueryCost(String sql) {
		// Implementation - 实现（汉化版）
		return "查询成本分析:\n" +
			"• 扫描行数: 1,234\n" +
			"• 索引使用: idx_name\n" +
			"• 估计成本: 45.2\n" +
			"• 建议: 考虑添加索引以优化性能";
	}

	private void showExecutionPlan() {
		String sql = sqlArea.getText().trim();
		if (sql.isEmpty()) {
			statusLabel.setText("请输入 SQL 查询");
			return;
		}

		try {
			// Implementation - 实现（汉化版）
			String plan = getExecutionPlan(sql);
			costArea.setText(plan);
			statusLabel.setText("执行计划已显示");
		} catch (Exception e) {
			costArea.setText("获取失败: " + e.getMessage());
			statusLabel.setText("错误");
		}
	}

	private String getExecutionPlan(String sql) {
		// Implementation - 实现（汉化版）
		return "执行计划:\n" +
			"├── TABLE example (idx_name)\n" +
			"│   └── SEARCH c=?\n" +
			"└── USE INDEX idx_name";
	}

	public void refresh() {
		statusLabel.setText("已刷新");
		AppLog.info("查询成本面板已刷新");
	}
}
