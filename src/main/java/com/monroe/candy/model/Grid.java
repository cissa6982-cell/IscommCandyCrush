package com.monroe.candy.model;

import java.util.Random;
import javafx.scene.paint.Color;

public class Grid {
    private Candy[][] matrix;
    private final int rows = 8;
    private final int cols = 8;

    public Grid() {
        this.matrix = new Candy[rows][cols];
        fillGrid();
        // Nettoyage automatique au démarrage pour éviter des matches initiaux
        while (handleMatches() > 0);
    }

    private void fillGrid() {
        Random rand = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrix[r][c] = new Candy(rand.nextInt(6));
            }
        }
    }

    // Méthode swap sécurisée (inspirée d'Anderson)
    public boolean swap(int r1, int c1, int r2, int c2) {
        if (getCandy(r1, c1) == null || getCandy(r2, c2) == null) return false;

        int distance = Math.abs(r1 - r2) + Math.abs(c1 - c2);
        if (distance != 1) return false;

        Candy temp = matrix[r1][c1];
        matrix[r1][c1] = matrix[r2][c2];
        matrix[r2][c2] = temp;
        return true;
    }

    public int handleMatches() {
        // Déclaration correcte du tableau de marquage
        boolean[][] toRemove = new boolean[rows][cols];
        int totalMatches = 0;

        // 1. On repère tous les alignements
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (isPartOfMatch(r, c)) {
                    toRemove[r][c] = true;
                    totalMatches++;
                }
            }
        }

        // 2. Si on a trouvé des matches, on vide les cases et on fait tomber
        if (totalMatches > 0) {
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (toRemove[r][c]) {
                        matrix[r][c] = null;
                    }
                }
            }
            applyGravity();
            fillGaps(); // On remplit les trous créés en haut
        }

        return totalMatches;
    }

    public void applyGravity() {
        for (int c = 0; c < cols; c++) {
            for (int r = rows - 2; r >= 0; r--) {
                if (matrix[r][c] != null) {
                    int fallTo = r;
                    while (fallTo + 1 < rows && matrix[fallTo + 1][c] == null) {
                        fallTo++;
                    }
                    if (fallTo != r) {
                        matrix[fallTo][c] = matrix[r][c];
                        matrix[r][c] = null;
                    }
                }
            }
        }
    }

    private void fillGaps() {
        Random rand = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] == null) {
                    matrix[r][c] = new Candy(rand.nextInt(6));
                }
            }
        }
    }

    public boolean isPartOfMatch(int r, int c) {
        if (matrix[r][c] == null) return false;
        Color current = matrix[r][c].getColor();

        int countH = 1;
        for (int i = c + 1; i < cols && matrix[r][i] != null && matrix[r][i].getColor().equals(current); i++) countH++;
        for (int i = c - 1; i >= 0 && matrix[r][i] != null && matrix[r][i].getColor().equals(current); i--) countH++;
        if (countH >= 3) return true;

        int countV = 1;
        for (int i = r + 1; i < rows && matrix[i][c] != null && matrix[i][c].getColor().equals(current); i++) countV++;
        for (int i = r - 1; i >= 0 && matrix[i][c] != null && matrix[i][c].getColor().equals(current); i--) countV++;
        return countV >= 3;
    }

    public Candy getCandy(int r, int c) { return matrix[r][c]; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}