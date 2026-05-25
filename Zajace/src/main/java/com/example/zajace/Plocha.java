package com.example.zajace;

import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

import java.util.*;

public class Plocha extends GridPane {

    Image[] obrazky;
    int[][] board;
    List<Cell> cells = new ArrayList<>();
    int POCET_OBRAZKOV = 10;
    GameState state;
    Random rand = new Random();
    int N;

    public Plocha(GameState gs)
    {
        state = gs;
        board = gs.board;
        N = gs.n;
        obrazky = new Image[POCET_OBRAZKOV];
        List<String> mena = List.of("modra_dole.png","modra_vpravo.png","modra_hore.png","modra_vlavo.png",
                "cervena_dole.png","cervena_vpravo.png","cervena_hore.png","cervena_vlavo.png", "zajacik.png", "kapusta.png");
        for (int i=0; i<POCET_OBRAZKOV; i++){
            obrazky[i] = new Image(Objects.requireNonNull(
                            getClass().getResource(mena.get(i)))
                    .toExternalForm());
        }



        for (int row=0; row<state.n; row++){
            for (int col=0; col<state.n; col++){
                boolean modry = board[row][col] >=0 && board[row][col] < 5;
                if (board[row][col]==GameState.EMPTY )board[row][col] = rand.nextInt(1,5);
                int obrazok = board[row][col];
                Cell bunka = new Cell(row,col,obrazok,modry,this);
                add(bunka,col,row);
                bunka.prefHeight(getHeight()/N);
                bunka.prefWidth(getWidth()/N);
                cells.add(bunka);
            }
        }


    }


    public void skaluj(double width, double height) {
        double velkost = Math.min(width, height) / state.n;
        for (Cell c : cells)
            c.skaluj(velkost);
    }




    public Image getObrazok(int i){
        return  obrazky[i-1];
    }



    public void testujCesty(){
        System.out.println("testujCesty");
        for (var bunka : cells){
            if (bunka.obrazok == GameState.ZAJAC){
                boolean[][] navstivene = new boolean[N][N];
                boolean najedeny =
                        dfs(bunka.row - 1, bunka.col, navstivene) ||
                                dfs(bunka.row + 1, bunka.col, navstivene) ||
                                dfs(bunka.row, bunka.col - 1, navstivene) ||
                                dfs(bunka.row, bunka.col + 1, navstivene);

                if (najedeny) {
                    bunka.setStyle("-fx-background-color: green; -fx-border-color: black; -fx-border-width: 2px;");
                } else {
                    bunka.setStyle("-fx-border-color: black; -fx-border-width: 2px;");
                }
            }
        }
    }


    public boolean dfs(int row, int col, boolean[][] navstivene) {
        if (row < 0 || row >= N || col < 0 || col >= N) return false;
        if (navstivene[row][col]) return false;
        int policko = board[row][col];
        navstivene[row][col] = true;

        if (policko == GameState.KAPUSTA) return true;

        int drow = 0;
        int dcol = 0;

        if (policko == GameState.MODRA_DOLE || policko == GameState.CERVENA_DOLE) {
            drow = 1; dcol = 0;  // dole = row+1
        } else if (policko == GameState.MODRA_HORE || policko == GameState.CERVENA_HORE) {
            drow = -1; dcol = 0; // hore = row-1
        } else if (policko == GameState.MODRA_LAVO || policko == GameState.CERVENA_LAVO) {
            drow = 0; dcol = -1; // vlavo = col-1
        } else if (policko == GameState.MODRA_Pravo || policko == GameState.CERVENA_Pravo) {
            drow = 0; dcol = 1;  // vpravo = col+1
        } else {
            return false;
        }

        row += drow;
        col += dcol;

        if (row >= 0 && row < N && col >= 0 && col < N) {
            return dfs(row, col,navstivene);
        }
        return false;
    }
}
