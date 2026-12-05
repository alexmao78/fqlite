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
 * Map view for location data. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class MapView extends VBox {

	private GUI gui;
	private TextArea mapArea;
	private ComboBox<String> providerCombo;
	private Label statusLabel;

	public MapView(GUI gui) {
		this.gui = gui;
		setPadding(new Insets(10));

		Label title = new Label("地图视图");
		title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		getChildren().add(title);

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);

		int row = 0;

		// Provider - 地图提供商（汉化版）
		Label providerLabel = new Label("地图提供商:");
		grid.add(providerLabel, 0, row);

		providerCombo = new ComboBox<>();
		ObservableList<String> providers = FXCollections.observableArrayList(
			"OpenStreetMap",
			"Google Maps",
			"Bing Maps",
			"高德地图"
		);
		providerCombo.setItems(providers);
		providerCombo.setValue("OpenStreetMap");
		grid.add(providerCombo, 1, row);
		row++;

		getChildren().add(grid);

		// Map display - 地图显示（汉化版）
		mapArea = new TextArea();
		mapArea.setPrefRowCount(15);
		mapArea.setEditable(false);
		mapArea.setText("选择位置数据后显示地图\n\n支持:\n• GPS 坐标\n• 地址解析\n• 轨迹回放");
		getChildren().add(mapArea);

		statusLabel = new Label("就绪");
		getChildren().add(statusLabel);
	}

	public void showLocation(double lat, double lon) {
		try {
			String provider = providerCombo.getValue();
			mapArea.clear();
			mapArea.setText("位置: " + lat + ", " + lon + "\n" +
				"提供商: " + provider + "\n\n" +
				"[地图将在此处显示]");

			statusLabel.setText("已加载位置: " + lat + ", " + lon);
		} catch (Exception e) {
			statusLabel.setText("加载失败: " + e.getMessage());
		}
	}

	public void showTrack(List<double[]> points) {
		try {
			mapArea.clear();
			StringBuilder sb = new StringBuilder();
			sb.append("轨迹点: ").append(points.size()).append("\n\n");
			
			for (int i = 0; i < Math.min(points.size(), 10); i++) {
				sb.append(String.format("%d: %.6f, %.6f\n", i + 1, points.get(i)[0], points.get(i)[1]));
			}
			
			if (points.size() > 10) {
				sb.append("... 共 ").append(points.size()).append(" 个点");
			}

			mapArea.setText(sb.toString());
			statusLabel.setText("已加载轨迹: " + points.size() + " 个点");
		} catch (Exception e) {
			statusLabel.setText("加载失败: " + e.getMessage());
		}
	}

	public void refresh() {
		statusLabel.setText("已刷新");
		AppLog.info("地图视图已刷新");
	}
}
