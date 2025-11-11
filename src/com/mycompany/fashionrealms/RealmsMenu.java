package com.mycompany.fashionrealms;

import com.mycompany.fashionrealms.prom.PromMainPanel;
import com.mycompany.fashionrealms.royalty.RoyaltyMainPanel;
import com.mycompany.fashionrealms.university.UniversityMainPanel;

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;

public class RealmsMenu extends Application {
    @Override
    public void start(Stage stage) {
        // ✅ Play realms.mp4 first
        File file = new File("C:/Users/leoma/OneDrive/Documents/COMPROG 4 JAVA/FINAL PROJECT/FashionRealms/FinalProject/resources/realms.mp4");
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

        // ✅ Stop video after 1.5 seconds and show PNG
        PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
        delay.setOnFinished(event -> {
            player.stop(); // stop video early

            Image realmsImage = new Image(getClass().getResource("/realms.png").toExternalForm());
            ImageView imageView = new ImageView(realmsImage);

            imageView.setFitWidth(500);
            imageView.setFitHeight(800);
            imageView.setPreserveRatio(false);

            // ✅ Transparent buttons
            Button promButton = new Button();
            promButton.setPrefSize(380, 108);
            promButton.setLayoutX(0);
            promButton.setLayoutY(286);
            promButton.setStyle("-fx-background-color: transparent;");

            Button royaltyButton = new Button();
            royaltyButton.setPrefSize(380, 108);
            royaltyButton.setLayoutX(120);
            royaltyButton.setLayoutY(423);
            royaltyButton.setStyle("-fx-background-color: transparent;");

            Button universityButton = new Button();
            universityButton.setPrefSize(380, 108);
            universityButton.setLayoutX(0);
            universityButton.setLayoutY(560);
            universityButton.setStyle("-fx-background-color: transparent;");

            // ✅ Button actions
            promButton.setOnAction(e -> {
                PromMainPanel prom = new PromMainPanel();
                try { prom.start(stage); } catch (Exception ex) { ex.printStackTrace(); }
            });

            royaltyButton.setOnAction(e -> {
                RoyaltyMainPanel royalty = new RoyaltyMainPanel();
                try { royalty.start(stage); } catch (Exception ex) { ex.printStackTrace(); }
            });

            universityButton.setOnAction(e -> {
                UniversityMainPanel university = new UniversityMainPanel();
                try { university.start(stage); } catch (Exception ex) { ex.printStackTrace(); }
            });

            Pane buttonLayer = new Pane(promButton, royaltyButton, universityButton);
            StackPane imageRoot = new StackPane(imageView, buttonLayer);
            imageRoot.setAlignment(Pos.CENTER);

            Scene imageScene = new Scene(imageRoot, 500, 800);
            stage.setScene(imageScene);
        });
        delay.play();
    }
}
