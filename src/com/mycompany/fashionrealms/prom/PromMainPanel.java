package com.mycompany.fashionrealms.prom;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

import java.io.File;

public class PromMainPanel extends Application {
    @Override
    public void start(Stage stage) {
        File file = new File("C:/Users/leoma/OneDrive/Documents/COMPROG 4 JAVA/FINAL PROJECT/FashionRealms/FinalProject/resources/SeniorPromLoading.mp4");
        Media media = new Media(file.toURI().toString());
        MediaPlayer player = new MediaPlayer(media);
        MediaView view = new MediaView(player);

        view.setFitWidth(500);
        view.setFitHeight(800);
        view.setPreserveRatio(false);

        StackPane root = new StackPane(view);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 500, 800);

        stage.setScene(scene);
        stage.show();
        player.play();

//        // ✅ After video ends, transition to PromMainScene
//        player.setOnEndOfMedia(() -> {
//            PromMainScene promScene = new PromMainScene();
//            try {
//                promScene.start(stage);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
    }
}
