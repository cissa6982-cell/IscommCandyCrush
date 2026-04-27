package com.monroe.candy.controller;

import com.monroe.candy.model.Grid;
import com.monroe.candy.view.Appl;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class GameController {
    private Grid grid;
    private Appl view;
    private Circle firstSelected = null;
    private int firstR, firstC;

    private int score = 0;
    private int moves = 20;

    public GameController(Grid grid, Appl view) {
        this.grid = grid;
        this.view = view;
    }

    public void handleCandyClick(Circle circle, int r, int c) {
        // 1. Sécurité : on arrête si plus de coups
        if (moves <= 0) return;

        // 2. Premier clic : on sélectionne le bonbon
        if (firstSelected == null) {
            firstSelected = circle;
            firstR = r;
            firstC = c;
            circle.setStroke(Color.WHITE); // Effet visuel de sélection
            circle.setStrokeWidth(3);
        }
        // 3. Deuxième clic : on tente l'échange
        else {
            if (grid.swap(firstR, firstC, r, c)) {
                // Vérification si l'échange crée un alignement
                if (grid.isPartOfMatch(r, c) || grid.isPartOfMatch(firstR, firstC)) {

                    // BOUCLE AUTOMATIQUE : Réactions en chaîne (Cascades)
                    int matches;
                    do {
                        matches = grid.handleMatches(); // Efface, fait tomber et remplit
                        if (matches > 0) {
                            score += matches * 10;
                            view.refreshUI(); // Met à jour l'affichage du score et de la grille
                        }
                    } while (matches > 0); // Recommence tant qu'il y a des nouveaux combos

                    moves--; // Un coup consommé seulement si un match a eu lieu
                } else {
                    // Si aucun match n'est créé, on annule l'échange
                    grid.swap(r, c, firstR, firstC);
                }
            }

            // 4. Reset : on enlève la sélection visuelle et on libère firstSelected
            if (firstSelected != null) {
                firstSelected.setStroke(null);
            }
            firstSelected = null;
            view.refreshUI(); // Rafraîchissement final pour être sûr
        }
    }

    public int getScore() { return score; } //
    public int getMoves() { return moves; } //
}