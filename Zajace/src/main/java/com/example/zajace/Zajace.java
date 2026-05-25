package com.example.zajace;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Zajace extends Application {

    GameState state;
    Plocha grid;
    Label cas;
    int uplynutiCas=0;
    @Override
    public void start(Stage stage) throws Exception {

        state = new GameState("zajace.txt");

        BorderPane root = new BorderPane();
        Scene scene = new Scene(root,835,900);
        grid = new Plocha(state);
        root.setCenter(grid);

        Button load =  new Button("Load");
        Button save =  new Button("Save");

        cas = new Label("Cas: "+uplynutiCas);
        HBox dole = new HBox();
        dole.getChildren().addAll(load,save,cas);
        dole.setAlignment(Pos.CENTER_LEFT);
        root.setBottom(dole);
        dole.setSpacing(50);
        dole.setPadding(new Insets(0,20,0,20));





        grid.testujCesty();

        scene.setOnMouseClicked(e -> grid.testujCesty());
        stage.setScene(scene);
        stage.setTitle("Zajace");
        stage.show();
        grid.skaluj(grid.getWidth(), scene.getHeight());

        scene.widthProperty().addListener((obs, oldVal, newVal) -> {
            grid.skaluj(newVal.doubleValue(), scene.getHeight()-dole.getHeight());
        });
        scene.heightProperty().addListener((obs, oldVal, newVal) -> {
            grid.skaluj(scene.getWidth(), newVal.doubleValue()-dole.getHeight());
        });

        load.setOnAction(event -> {
            try {
                ObjectInputStream is=new ObjectInputStream(new FileInputStream("Stav.cfg"));
                state = (GameState) is.readObject();
                is.close();
                grid = new Plocha(state);
                root.setCenter(grid);
                grid.testujCesty();
                grid.skaluj(scene.getWidth(), scene.getHeight() - dole.getHeight());
            } catch (Exception e) { e.printStackTrace();}
        } );
        save.setOnAction(event -> {
            try {
                ObjectOutputStream fs = new ObjectOutputStream(new FileOutputStream("Stav.cfg"));
                fs.writeObject(state);
                fs.close();
            } catch (Exception e) { e.printStackTrace(); }
        });

        Timeline tl = new Timeline(1000); // počítame spotrebovaný čas
        tl.setCycleCount(Timeline.INDEFINITE);
        tl.getKeyFrames().add(new KeyFrame(Duration.seconds(1), event -> {
            uplynutiCas++;
            Platform.runLater(new Runnable() {
                @Override
                public void run() {
                    cas.setText("Cas: "+uplynutiCas);
                }
            });
        }));
        tl.play();
    }
}
