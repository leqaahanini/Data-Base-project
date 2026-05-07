package application;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Proj extends Application {
     Stage mainstage;
	public static void main(String[] args) {
		launch(args);
	}

	String PASSWORD = "1234";

	@Override
	public void start(Stage stage) {
		mainstage=new Stage();
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D3D3D3;");

		ImageView image = new ImageView(new Image("file:src/shop.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		Label passLabel = labelStyle("The Password:");
		PasswordField passField = new PasswordField();
		passField.setPromptText("Enter the Password");

		HBox hbox = new HBox(20, passLabel, passField);
		hbox.setAlignment(Pos.CENTER);

		VBox main = new VBox(30, image, hbox);
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);

		Scene entryScene = new Scene(pane, 400, 400);

		passField.setOnAction(e -> {
			String input = passField.getText().trim();
			if (input.isEmpty()) {
				showalert(AlertType.WARNING, "Warning", "Please enter the password", "");
			} else if (input.equals(PASSWORD)) {
				TabPane tabPane = new TabPane(new MainTab(), new StaticalTab());
				Scene mainScene = new Scene(tabPane, 800, 600);
				Alert alert = showalert(AlertType.INFORMATION, "Done", "Welcome Back :)", "");
				synchronized(alert) {
				    try {
				        alert.wait(40);
				        stage.close();
		                mainstage.setMaximized(true);
						mainstage.setScene(mainScene);
						mainstage.show();
				    } catch (InterruptedException e1) {
				        e1.printStackTrace();
				    }
				}
				
			} else {
				passField.clear();
				showalert(AlertType.ERROR, "Error", "Incorrect  Password", "");

			}
		});

		stage.setScene(entryScene);
		stage.show();
		stage.setMaximized(true);
	}

	public boolean log;

	private Label labelStyle(String text) {
		Label label = new Label(text);
		label.setStyle("-fx-text-fill: black; -fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		return label;
	}

	public Alert showalert(AlertType type, String s1, String s2, String s3) {
		Alert addalert = new Alert(type);
		addalert.setTitle(s1);
		addalert.setHeaderText(s2);
		addalert.setContentText(s2);
		addalert.showAndWait();
		return addalert;
	}

}
