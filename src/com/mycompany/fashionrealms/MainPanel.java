package com.mycompany.fashionrealms;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.File;

public class MainPanel extends Application {
    @Override
    public void start(Stage stage) {
        // ✅ Set style ONCE here
        stage.initStyle(StageStyle.UNDECORATED);

        File file = new File("C:/Users/leoma/OneDrive/Documents/COMPROG 4 JAVA/FINAL PROJECT/FashionRealms/FinalProject/resources/loading.mp4");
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

        // ✅ After video ends, switch to MainMenuPanel
        player.setOnEndOfMedia(() -> {
            MainMenuPanel mainMenu = new MainMenuPanel();
            try {
                mainMenu.start(stage); // reuse same stage
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
