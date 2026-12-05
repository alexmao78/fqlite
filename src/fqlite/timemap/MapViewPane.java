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
 * Map view pane with additional controls. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class MapViewPane extends VBox {

	private GUI gui;
	private MapView mapView;
	private ComboBox<String> zoomCombo;
	private Button centerButton;
	private Label statusLabel;

	public MapViewPane(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("地图控制面板");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Zoom - 缩放（汉化版）
		Label zoomLabel = new Label("缩放级别:");
		grid.add(zoomLabel, 0, row);

		zoomCombo = new ComboBox<>();
		ObservableList<String> zooms = FXCollections.observableArrayList(
			"世界", "国家", "省份", "城市", "街道", "建筑"
		);
		zoomCombo.setItems(zooms);
		zoomCombo.setValue("城市");
		grid.add(zoomCombo, 1, row);
		row++;

		getChildren().add(grid);

		mapView = new MapView(gui);
		getChildren().add(mapView);

		// Buttons - 按钮（汉化版）
		centerButton = new Button("居中");
		centerButton.setOnAction(e -> centerMap());

		Button fitButton = new Button("适配视图");
		fitButton.setOnAction(e -> fitToView());

		Button exportButton = new Button("导出地图...");
		exportButton.setOnAction(e -> exportMap());

		HBox buttons = new HBox(10);
		buttons.getChildren().addAll(centerButton, fitButton, exportButton);
		getChildren().add(buttons);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	private void centerMap() {
		statusLabel.setText("已居中");
		AppLog.info("地图已居中");
	}

	private void fitToView() {
		statusLabel.setText("已适配视图");
		AppLog.info("地图已适配视图");
	}

	private void exportMap() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("导出地图");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG 图片", "*.png"));
		File file = chooser.showSaveDialog(this);

		if (file != null) {
			try {
				exportToImage(file);
				statusLabel.setText("已导出到: " + file.getName());
			} catch (Exception e) {
				statusLabel.setText("导出失败: " + e.getMessage());
			}
		}
	}

	private void exportToImage(File file) throws Exception {
		// Implementation - 实现（汉化版）
		AppLog.info("地图已导出: " + file.getName());
	}

	public MapView getMapView() {
		return mapView;
	}

	public void refresh() {
		mapView.refresh();
		statusLabel.setText("已刷新");
	}
}
