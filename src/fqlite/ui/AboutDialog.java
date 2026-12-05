package fqlite.ui;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.util.Objects;

import fqlite.base.GUI;
import fqlite.base.ThemeManager;
import fqlite.base.Global;
import fqlite.log.AppLog;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/*
 ---------------
 AboutDialog.java
 ---------------
 (C) Copyright 2020.

 Original Author:  Dirk Pawlaszczyk
 Contributor(s):   -;


 Project Info:  http://www.hs-mittweida.de

*/

/**
 * Brings up a simple About-Dialog with application information. (汉化版)
 * 
 * @author Dirk Pawlaszczyk
 *
 */
public class AboutDialog extends java.awt.Dialog {

	private static final long serialVersionUID = 1L;
	private GUI gui;

	public AboutDialog(java.awt.Frame parent) {
		super(parent, "关于 FQLite");
		this.gui = GUI.instance;

		setSize(500, 400);
		setResizable(false);
		setLocationRelativeTo(parent);

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(10);
		grid.setVgap(10);

		// Logo - 标志（汉化版）
		Label logo = new Label();
		try {
			Image img = new Image(Objects.requireNonNull(AboutDialog.class.getResource("/icons/icon256.png")).toExternalForm(), 128, 128, true, true);
			logo.setGraphic(new ImageView(img));
		} catch (Exception e) {
			logo.setText("FQLite");
		}
		grid.add(logo, 0, 0, 2, 1);

		// Title - 标题（汉化版）
		Label title = new Label("FQLite - SQLite 取证工具");
		title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
		grid.add(title, 0, 1, 2, 1);

		// Version - 版本（汉化版）
		Label version = new Label("版本: " + Global.VERSION);
		grid.add(version, 0, 2);

		// Author - 作者（汉化版）
		Label author = new Label("作者: Dirk Pawlaszczyk");
		grid.add(author, 0, 3);

		// University - 大学（汉化版）
		Label university = new Label("米特韦达应用科学大学");
		grid.add(university, 0, 4);

		// License - 许可证（汉化版）
		Label license = new Label("许可证: Apache 2.0");
		grid.add(license, 0, 5);

		// Description - 描述（汉化版）
		TextArea description = new TextArea(
			"FQLite 是一个用于 SQLite 数据库的取证分析工具。\n\n" +
			"主要功能:\n" +
			"• 已删除行的恢复\n" +
			"• WAL（写前日志）分析\n" +
			"• 行历史记录\n" +
			"• BLOB 数据解码\n" +
			"• SQLCipher 解密支持\n" +
			"• 时间线可视化\n" +
			"• 位置数据分析\n\n" +
			"本工具免费开源，欢迎使用！");
		description.setPrefRowCount(8);
		grid.add(description, 0, 6, 2, 1);

		// Links - 链接（汉化版）
		HBox links = new HBox(10);

		Hyperlink github = new Hyperlink("GitHub 仓库");
		github.setOnAction(e -> {
			try {
				Desktop.getDesktop().browse(new URI("https://github.com/pawlaszczyk/fqlite"));
			} catch (Exception ex) {
				AppLog.error("无法打开链接: " + ex.getMessage());
			}
		});

		Hyperlink website = new Hyperlink("官方网站");
		website.setOnAction(e -> {
			try {
				Desktop.getDesktop().browse(new URI("http://www.hs-mittweida.de"));
			} catch (Exception ex) {
				AppLog.error("无法打开链接: " + ex.getMessage());
			}
		});

		links.getChildren().addAll(github, website);
		grid.add(links, 0, 7, 2, 1);

		// OK Button - 确定按钮（汉化版）
		javafx.scene.control.Button okButton = new javafx.scene.control.Button("确定");
		okButton.setOnAction(e -> dispose());

		GridPane buttonGrid = new GridPane();
		buttonGrid.setHalignment(Pos.CENTER);
		buttonGrid.add(okButton, 0, 0);

		VBox vbox = new VBox(10);
		vbox.getChildren().addAll(grid, buttonGrid);
		vbox.setAlignment(Pos.CENTER);

		getContentPane().add(vbox);
	}

	public void show() {
		setVisible(true);
	}
}
