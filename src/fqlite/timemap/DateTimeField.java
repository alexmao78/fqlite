package fqlite.timemap;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

/**
 * Date/time field for timeline analysis. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class DateTimeField extends VBox {

	private GUI gui;
	private TextField dateField;
	private ComboBox<String> formatCombo;
	private Label statusLabel;

	public DateTimeField(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("日期时间字段");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Date input - 日期输入（汉化版）
		Label dateLabel = new Label("日期时间:");
		grid.add(dateLabel, 0, row);

		dateField = new TextField();
		dateField.setPromptText("输入日期时间...");
		grid.add(dateField, 1, row);
		row++;

		// Format - 格式（汉化版）
		Label formatLabel = new Label("格式:");
		grid.add(formatLabel, 0, row);

		formatCombo = new ComboBox<>();
		ObservableList<String> formats = FXCollections.observableArrayList(
			"ISO 8601 (2024-01-15T10:30:00)",
			"标准格式 (2024-01-15 10:30:00)",
			"仅日期 (2024-01-15)",
			"Unix 时间戳",
			"SQLite 格式 (2024-01-15 10:30:00)"
		);
		formatCombo.setItems(formats);
		formatCombo.setValue("ISO 8601 (2024-01-15T10:30:00)");
		grid.add(formatCombo, 1, row);
		row++;

		getChildren().add(grid);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	public LocalDateTime parseDate() {
		String input = dateField.getText().trim();
		if (input.isEmpty()) {
			return null;
		}

		try {
			String format = formatCombo.getValue();
			return parseDate(input, format);
		} catch (Exception e) {
			statusLabel.setText("解析失败: " + e.getMessage());
			return null;
		}
	}

	private LocalDateTime parseDate(String input, String format) {
		// Implementation - 实现（汉化版）
		switch (format) {
			case "ISO 8601 (2024-01-15T10:30:00)":
				return LocalDateTime.parse(input, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
			case "标准格式 (2024-01-15 10:30:00)":
				return LocalDateTime.parse(input, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
			case "仅日期 (2024-01-15)":
				return java.time.LocalDate.parse(input, DateTimeFormatter.ISO_LOCAL_DATE).atStartOfDay();
			case "Unix 时间戳":
				return LocalDateTime.ofEpochSecond(Long.parseLong(input), 0, java.time.ZoneOffset.UTC);
			default:
				return LocalDateTime.parse(input, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
		}
	}

	public String formatDate(LocalDateTime dateTime) {
		if (dateTime == null) return "";
		
		String format = formatCombo.getValue();
		switch (format) {
			case "ISO 8601 (2024-01-15T10:30:00)":
				return dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
			case "标准格式 (2024-01-15 10:30:00)":
				return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
			case "仅日期 (2024-01-15)":
				return dateTime.toLocalDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
			case "Unix 时间戳":
				return String.valueOf(dateTime.toEpochSecond(java.time.ZoneOffset.UTC));
			default:
				return dateTime.toString();
		}
	}

	public void setDate(LocalDateTime dateTime) {
		dateField.setText(formatDate(dateTime));
	}

	public String getText() {
		return dateField.getText();
	}
}
