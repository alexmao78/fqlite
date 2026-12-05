package fqlite.ui;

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
 * Trigger explanation window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class TriggerWindow extends Stage {

	private GUI gui;
	private ComboBox<String> triggerCombo;
	private TextArea explanationArea;
	private Label statusLabel;

	public TriggerWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("触发器说明");
		setWidth(800);
		setHeight(550);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(15));
		grid.setHgap(10);
		grid.setVgap(10);

		int row = 0;

		// Trigger selection - 触发器选择（汉化版）
		Label triggerLabel = new Label("触发器:");
		grid.add(triggerLabel, 0, row);

		triggerCombo = new ComboBox<>();
		ObservableList<String> triggers = FXCollections.observableArrayList(
			"所有触发器",
			"AFTER INSERT",
			"AFTER UPDATE",
			"AFTER DELETE",
			"BEFORE INSERT",
			"BEFORE UPDATE",
			"BEFORE DELETE"
		);
		triggerCombo.setItems(triggers);
		triggerCombo.setValue("所有触发器");
		grid.add(triggerCombo, 1, row);
		row++;

		// Explanation - 说明（汉化版）
		explanationArea = new TextArea();
		explanationArea.setPrefRowCount(15);
		explanationArea.setEditable(false);
		explanationArea.setText("选择触发器类型查看详细说明");
		grid.add(explanationArea, 0, row, 2, 1);
		row++;

		// Status - 状态（汉化版）
		statusLabel = new Label("就绪");
		grid.add(statusLabel, 0, row, 2, 1);
		row++;

		// Buttons - 按钮（汉化版）
		Button viewButton = new Button("查看说明");
		viewButton.setOnAction(e -> showExplanation());

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(viewButton, closeButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		setScene(new javafx.scene.Scene(grid));
	}

	private void showExplanation() {
		String trigger = triggerCombo.getValue();
		statusLabel.setText("正在加载说明...");

		try {
			explanationArea.clear();
			explanationArea.setText(getTriggerExplanation(trigger));
			statusLabel.setText("加载完成");
		} catch (Exception e) {
			explanationArea.setText("加载失败: " + e.getMessage());
			statusLabel.setText("加载错误");
		}
	}

	private String getTriggerExplanation(String trigger) {
		// Implementation - 实现（汉化版）
		switch (trigger) {
			case "AFTER INSERT":
				return "AFTER INSERT 触发器\n\n" +
					"在数据插入表后执行。\n\n" +
					"用途:\n" +
					"• 记录审计日志\n" +
					"• 更新关联表\n" +
					"• 发送通知";
			case "AFTER UPDATE":
				return "AFTER UPDATE 触发器\n\n" +
					"在数据更新后执行。\n\n" +
					"用途:\n" +
					"• 记录变更历史\n" +
					"• 维护数据一致性";
			case "AFTER DELETE":
				return "AFTER DELETE 触发器\n\n" +
					"在数据删除后执行。\n\n" +
					"用途:\n" +
					"• 清理关联数据\n" +
					"• 记录删除日志";
			default:
				return "触发器类型: " + trigger + "\n\n" +
					"SQLite 触发器可以在数据变更时自动执行 SQL 语句。\n\n" +
					"常见用途:\n" +
					"1. 审计日志 - 记录谁在何时修改了什么数据\n" +
					"2. 数据验证 - 确保数据满足业务规则\n" +
					"3. 缓存维护 - 自动更新物化视图或汇总表";
		}
	}

	public static void show(GUI gui) {
		new TriggerWindow(gui).show();
	}

	public void show() {
		super.show();
	}
}
