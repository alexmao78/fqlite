package fqlite.ui;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;

import fqlite.base.GUI;
import fqlite.log.AppLog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * User guide window. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 */
public class UserGuideWindow extends Stage {

	private GUI gui;

	public UserGuideWindow(GUI gui) {
		this.gui = gui;
		initModality(Modality.APPLICATION_MODAL);
		setTitle("用户指南");
		setWidth(700);
		setHeight(550);

		VBox vbox = new VBox(15);
		vbox.setPadding(new Insets(20));

		// Title - 标题（汉化版）
		Label title = new Label("FQLite 用户指南");
		title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
		vbox.getChildren().add(title);

		// Content - 内容（汉化版）
		TextArea content = new TextArea(
			"欢迎使用 FQLite - SQLite 取证工具！\n\n" +
			"=== 快速开始 ===\n\n" +
			"1. 打开数据库\n" +
			"   • 点击菜单 文件 → 打开数据库...\n" +
			"   • 或将 .sqlite/.db 文件拖放到窗口\n\n" +
			"2. 浏览表结构\n" +
		   "   • 在左侧树形视图中展开数据库\n" +
			"   • 点击表查看内容\n\n" +
			"3. 取证分析\n" +
			"   • 菜单 分析 → 取证分析...\n" +
			"   • 查看已删除的行、WAL 帧等\n\n" +
			"4. SQL 查询\n" +
			"   • 菜单 分析 → SQL 分析器...\n" +
			"   • 输入自定义 SQL 语句\n\n" +
			"=== 主要功能 ===\n\n" +
			"• 行历史: 查看已删除行的所有版本\n" +
			"• WAL 分析: 检查写前日志中的未提交数据\n" +
			"• BLOB 解码: 自动识别和解析二进制数据\n" +
			"• SQLCipher: 支持加密数据库解密\n" +
			"• 时间线: 可视化事件发生的时间顺序\n" +
			"• 位置分析: 解析 GPS 坐标数据\n\n" +
			"=== 快捷键 ===\n\n" +
			"• Ctrl+K: 打开命令面板\n" +
			"• Ctrl+O: 打开数据库\n" +
			"• Ctrl+W: 关闭当前文件\n\n" +
			"=== 获取帮助 ===\n\n" +
			"• GitHub: https://github.com/pawlaszczyk/fqlite\n" +
			"• 官方网站: http://www.hs-mittweida.de");

		content.setEditable(false);
		content.setPrefRowCount(20);
		vbox.getChildren().add(content);

		// Buttons - 按钮（汉化版）
		Hyperlink githubLink = new Hyperlink("访问 GitHub 仓库");
		githubLink.setOnAction(e -> {
			try {
				Desktop.getDesktop().browse(new URI("https://github.com/pawlaszczyk/fqlite"));
			} catch (Exception ex) {
				AppLog.error("无法打开链接: " + ex.getMessage());
			}
		});

		Hyperlink websiteLink = new Hyperlink("访问官方网站");
		websiteLink.setOnAction(e -> {
			try {
				Desktop.getDesktop().browse(new URI("http://www.hs-mittweida.de"));
			} catch (Exception ex) {
				AppLog.error("无法打开链接: " + ex.getMessage());
			}
		});

		Button closeButton = new Button("关闭");
		closeButton.setOnAction(e -> close());

		GridPane buttonGrid = new GridPane();
		buttonGrid.setHgap(10);
		buttonGrid.add(githubLink, 0, 0);
		buttonGrid.add(websiteLink, 1, 0);
		buttonGrid.add(closeButton, 2, 0);
		vbox.getChildren().add(buttonGrid);

		setScene(new javafx.scene.Scene(vbox));
	}

	public void showAndWait() {
		show();
	}
}
