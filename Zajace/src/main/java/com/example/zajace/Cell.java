package com.example.zajace;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.io.Serializable;

public class Cell extends StackPane {

    int row, col;
    int obrazok;
    boolean modry;
    Plocha board;

    ImageView iv = new ImageView();

    public Cell(int row, int col, int obrazok, boolean modry, Plocha board) {
        this.row = row;
        this.col = col;
        this.obrazok = obrazok;
        this.modry = modry;
        this.board = board;

        iv.setPreserveRatio(false);
        getChildren().add(iv);

        setStyle("-fx-border-color: black; -fx-border-width: 2px;-fx-border-style: solid;");

        setOnMouseClicked(e -> cyklujObrazok());

        paint();



    }

    public void cyklujObrazok(){
        if (modry){
            obrazok = (obrazok % 4) + 1;
            board.board[row][col] = obrazok;
            paint();
        }
    }

    public void paint(){
        iv.setImage(board.getObrazok(obrazok));


    }

    public void skaluj(double velkost){
        setPrefSize(velkost, velkost);
        iv.setFitWidth(velkost-4);
        iv.setFitHeight(velkost-4);
    }





}
