package fqlite.base;

import java.io.File;
import java.util.Optional;

import fqlite.ui.UiUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;

/**
 * Settings dialog for FQLite. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class SettingsDialog extends Dialog<Void> {

	private GUI gui;
	private ComboBox<String> themeCombo;
	private CheckBox autoOpenWAL;
	private CheckBox showRowHistory;
	private ComboBox<String> dateFormatCombo;
	private Spinner<Integer> pageSizeSpinner;

	public SettingsDialog(GUI gui) {
		this.gui = gui;
		initOwner(gui.getStage());
		initModality(javafx.stage.Modality.APPLICATION_MODAL);
		getTitle().setText("设置");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(15);
		grid.setVgap(10);

		int row = 0;

		// Theme - 主题（汉化版）
		Label themeLabel = new Label("界面主题:");
		grid.add(themeLabel, 0, row);

		themeCombo = new ComboBox<>();
		ObservableList<String> themes = FXCollections.observableArrayList(
			"浅色主题", "深色主题", "跟随系统"
		);
		themeCombo.setItems(themes);
		themeCombo.setValue("跟随系统");
		grid.add(themeCombo, 1, row);
		row++;

		// Auto open WAL - 自动打开WAL（汉化版）
		Label walLabel = new Label("WAL 文件:");
		grid.add(walLabel, 0, row);

		autoOpenWAL = new CheckBox("自动打开关联的 WAL 文件");
		autoOpenWAL.setSelected(true);
		grid.add(autoOpenWAL, 1, row);
		row++;

		// Show row history - 显示行历史（汉化版）
		Label histLabel = new Label("历史记录:");
		grid.add(histLabel, 0, row);

		showRowHistory = new CheckBox("显示已删除的行（行历史）");
		showRowHistory.setSelected(true);
		grid.add(showRowHistory, 1, row);
		row++;

		// Date format - 日期格式（汉化版）
		Label dateLabel = new Label("日期时间格式:");
		grid.add(dateLabel, 0, row);

		dateFormatCombo = new ComboBox<>();
		ObservableList<String> formats = FXCollections.observableArrayList(
			"ISO 8601 (2024-01-15T10:30:00)",
			"标准格式 (2024-01-15 10:30:00)",
			"仅日期 (2024-01-15)",
			"Unix 时间戳"
		);
		dateFormatCombo.setItems(formats);
		dateFormatCombo.setValue("ISO 8601 (2024-01-15T10:30:00)");
		grid.add(dateFormatCombo, 1, row);
		row++;

		// Page size - 页面大小（汉化版）
		Label pageLabel = new Label("默认页面大小:");
		grid.add(pageLabel, 0, row);

		pageSizeSpinner = new Spinner<>(16, 65536, 4096);
		pageSizeSpinner.setEditable(true);
		grid.add(pageSizeSpinner, 1, row);
		row++;

		// Buttons - 按钮（汉化版）
		Button okButton = new Button("确定");
		okButton.setOnAction(e -> {
			saveSettings();
			close();
		});

		Button cancelButton = new Button("取消");
		cancelButton.setOnAction(e -> close());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(okButton, cancelButton);
		GridPane.setHalignment(buttons, javafx.geometry.Pos.RIGHT);
		grid.add(buttons, 0, row, 2, 1);

		getContent().setRoot(grid);
	}

	private void saveSettings() {
		Global theme = Global.valueOf(themeCombo.getValue().split(" ")[0].toUpperCase());
		Global.setAutoOpenWAL(autoOpenWAL.isSelected());
		Global.setShowRowHistory(showRowHistory.isSelected());
		Global.setDateFormat(dateFormatCombo.getValue().split(" ")[0]);
		Global.setPageSize(pageSizeSpinner.getValue());

		AppLog.info("设置已保存");
	}

	private void loadSettings() {
		themeCombo.setValue(Global.getTheme().name());
		autoOpenWAL.setSelected(Global.isAutoOpenWAL());
		showRowHistory.setSelected(Global.isShowRowHistory());
		dateFormatCombo.setValue(Global.getDateFormat());
		pageSizeSpinner.getValueFactory().setValue(Global.getPageSize());
	}
}
