package com.example.zajace;

import javafx.scene.image.Image;

import java.io.*;
import java.util.Objects;

public class GameState implements Serializable {
    final public static int EMPTY =  0;

    final public static int MODRA_DOLE =  1;
    final public static int MODRA_Pravo = 2;
    final public static int MODRA_HORE = 3;
    final public static int MODRA_LAVO = 4;

    final public static int CERVENA_DOLE =  5;
    final public static int CERVENA_Pravo = 6;
    final public static int CERVENA_HORE = 7;
    final public static int CERVENA_LAVO = 8;

    final public static int ZAJAC = 9;
    final public static int KAPUSTA = 10;

    public int[][] board;
    public int otocenia;
    public int cas;
    public boolean hotovo;


    public int n;
    public GameState(String filename) {
        BufferedReader in;
        try {
            in = new BufferedReader(new InputStreamReader(
                    Objects.requireNonNull(getClass().getResourceAsStream(filename))));
            n = Integer.parseInt(in.readLine());




            System.out.println("N = "+n);


            this.board = new int[n][n];
            this.otocenia = 0;
            this.cas = 0;
            this.hotovo = false;


            for (int riadok = 0; riadok < n; riadok++) {
                String line = in.readLine();
                for (int stlpec = 0; stlpec < n; stlpec++) {
                    char c = line.charAt(stlpec);

                    if (c == '.'){
                        board[riadok][stlpec] = EMPTY;
                    }else if (c == 'k'){
                        board[riadok][stlpec] = KAPUSTA;
                    }else if (c == 'z'){
                        board[riadok][stlpec] = ZAJAC;
                    }else if (c == '^'){
                        board[riadok][stlpec] = CERVENA_HORE;
                    }else  if (c == '>'){
                        board[riadok][stlpec] = CERVENA_Pravo;
                    }else if (c == 'v'){
                        board[riadok][stlpec] = CERVENA_DOLE;
                    }else if (c == '<'){
                        board[riadok][stlpec] = CERVENA_LAVO;
                    }
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
