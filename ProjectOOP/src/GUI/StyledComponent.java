package GUI;

import javafx.scene.control.Button;
import javafx.scene.text.Font;

public class StyledComponent {
	private static final String BUTTON_STYLE = "-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 8px;";
	private static final String BUTTON_HOVER_STYLE = "-fx-background-color: #2980b9;";

	// --- Base constant styles ---
	private static final String BASE_STYLE = "-fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 10px; -fx-padding: 8px 16px;";
	private static final String FONT_FAMILY = "'Segoe UI', sans-serif";

	// --- Color schemes ---
	private static final String COLOR_PRIMARY = "#3498db";
	private static final String HOVER_PRIMARY = "#2980b9";

	private static final String COLOR_SUCCESS = "#2ecc71";
	private static final String HOVER_SUCCESS = "#27ae60";

	private static final String COLOR_DANGER = "#e74c3c";
	private static final String HOVER_DANGER = "#c0392b";

	private static final String COLOR_WARNING = "#f39c12";
	private static final String HOVER_WARNING = "#e67e22";

	private static final String COLOR_SECONDARY = "#95a5a6";
	private static final String HOVER_SECONDARY = "#7f8c8d";

	private static final String BUTTON_FONT_SIZE = "15px";
	
	
	//Style for public component in other class
	
	//for ItemController
	public static final String ADD_TO_CART_BUTTON_STYLE="-fx-background-color:#27ae60;-fx-text-fill: white; -fx-font-weight: bold;-fx-background-radius: 5;-fx-font-size:12;";
	public static final String ADD_TO_CART_BUTTON_HOVER_STYLE="-fx-background-color:#1c7742;-fx-text-fill: white; -fx-font-weight: bold;-fx-background-radius: 5;-fx-font-size:12;";
	public static final String PRODUCT_DETAIL_BUTTON_STYLE="-fx-background-color: #2980b9;-fx-text-fill: white; -fx-font-weight: bold;-fx-background-radius: 5;-fx-font-size:12;";
	public static final String PRODUCT_DETAIL_BUTTON_HOVER_STYLE="-fx-background-color:#1B4F72;-fx-text-fill: white; -fx-font-weight: bold;-fx-background-radius: 5;-fx-font-size:12;";
	
	
	//for Menu class
	public static final String TITLE_STYLE = "-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50; -fx-font-family: " + FONT_FAMILY + ";";
	public static final String BACKGROUND_STYLE = "-fx-background-color: linear-gradient(to bottom, #ffffff, #ecf0f1);";

	// --- Generic button creator ---
	private static Button createButton(String text, String icon, String color, String hoverColor, int width, int height) {
		Button button = new Button((icon != null ? icon + " " : "") + text);
		button.setStyle("-fx-background-color: " + color + ";" + BASE_STYLE);
		button.setFont(Font.font(FONT_FAMILY));
		button.setPrefSize(width, height);

		button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + hoverColor + ";" + BASE_STYLE));
		button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color + ";" + BASE_STYLE));
		return button;
	}

	// --- Public specific buttons ---
	private static Button createStyledButton(String text, int width, int height) {
		Button button = new Button(text);
		button.setPrefWidth(width);
		button.setPrefHeight(height);
		button.setStyle(BUTTON_STYLE);
		button.setOnMouseEntered(e -> button.setStyle(BUTTON_STYLE + BUTTON_HOVER_STYLE));
		button.setOnMouseExited(e -> button.setStyle(BUTTON_STYLE));
		return button;
	}
	public static Button createPrimaryButton(String text, int width, int height) {
		return createButton(text, null, COLOR_PRIMARY, HOVER_PRIMARY, width, height);
	}

	public static Button createAddButton(String text) {
		return createButton(text, "➕", COLOR_SUCCESS, HOVER_SUCCESS, 160, 30);
	}
	public static Button createAddButton(String text,int width, int height) {
		return createButton(text, "➕", COLOR_SUCCESS, HOVER_SUCCESS, width, height);
	}

	public static Button createRemoveButton(String text) {
		return createButton(text, "🗑", COLOR_DANGER, HOVER_DANGER, 130, 30);
	}
	public static Button createRemoveButton(String text, int width, int height) {
		return createButton(text, "🗑", COLOR_DANGER, HOVER_DANGER, width,height);
	}


	public static Button createSearchButton() {
		return createButton("Search", "🔍", COLOR_PRIMARY, HOVER_PRIMARY, 130, 30);
	}

	public static Button createResetButton() {
		return createButton("", "↺", COLOR_WARNING, HOVER_WARNING, 50, 40);
	}

	public static Button createBackButton() {
		return createButton("Back", "←", COLOR_SECONDARY, HOVER_SECONDARY, 120, 40);
	}

	public static Button createSeeButton() {
		return createButton("See", "👁", COLOR_PRIMARY, HOVER_PRIMARY, 80, 40);
	}


}
