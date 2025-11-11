package com.mycompany.fashionrealms;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

import java.io.File;

public class MainMenuPanel extends Application {
    @Override
    public void start(Stage stage) {

        File file = new File("C:/Users/leoma/OneDrive/Documents/COMPROG 4 JAVA/FINAL PROJECT/FashionRealms/FinalProject/resources/mainmenu.mp4");
        Media media = new Media(file.toURI().toString());
        MediaPlayer player = new MediaPlayer(media);
        player.setCycleCount(MediaPlayer.INDEFINITE); // loop forever
        MediaView view = new MediaView(player);

        view.setFitWidth(500);
        view.setFitHeight(800);
        view.setPreserveRatio(false);

        // ✅ Transparent button overlay
        Button startButton = new Button();
        startButton.setPrefSize(200, 200);
        startButton.setStyle("-fx-background-color: transparent;");
        startButton.setLayoutX(150);
        startButton.setLayoutY(385);

        startButton.setOnAction(e -> {
            RealmsMenu realmsMenu = new RealmsMenu();
            try {
                realmsMenu.start(stage); // reuse same stage
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Pane overlay = new Pane(startButton);
        StackPane root = new StackPane(view, overlay);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 500, 800);

        stage.setScene(scene);
        stage.show();
        player.play();
    }
}
