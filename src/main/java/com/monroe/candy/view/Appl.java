package com.monroe.candy.view;

import com.monroe.candy.model.Grid;
import com.monroe.candy.model.Candy;
import com.monroe.candy.controller.GameController;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Appl extends Application {
    private Grid grid;
    private GridPane candyGrid;
    private GameController controller;
    private Label scoreLabel;
    private Label movesLabel;

    @Override
    public void start(Stage primaryStage) {
        grid = new Grid();
        // L'erreur vient souvent d'ici si le constructeur de GameController n'est pas à jour
        controller = new GameController(grid, this);

        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #2c3e50; -fx-padding: 20;");

        VBox topBar = new VBox(10);
        topBar.setAlignment(Pos.CENTER);
        scoreLabel = new Label("Score: 0");
        movesLabel = new Label("Coups restants: 20");
        scoreLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        movesLabel.setStyle("-fx-text-fill: #ecf0f1; -fx-font-size: 16px;");
        topBar.getChildren().addAll(scoreLabel, movesLabel);
        mainLayout.setTop(topBar);

        candyGrid = new GridPane();
        candyGrid.setHgap(10);
        candyGrid.setVgap(10);
        candyGrid.setAlignment(Pos.CENTER);
        mainLayout.setCenter(candyGrid);

        refreshUI();

        Scene scene = new Scene(mainLayout, 450, 600);
        primaryStage.setTitle("Candy Crush Monroe - M1 Cyber Edition");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void refreshUI() {
        if (candyGrid == null) return;

        candyGrid.getChildren().clear();
        // Ces lignes seront rouges tant que GameController n'a pas les méthodes getScore() et getMoves()
        scoreLabel.setText("Score: " + controller.getScore());
        movesLabel.setText("Coups restants: " + controller.getMoves());

        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                Candy candy = grid.getCandy(r, c);
                Circle circle = new Circle(20, candy.getColor());
                final int currentRow = r;
                final int currentCol = c;
                circle.setOnMouseClicked(event -> controller.handleCandyClick(circle, currentRow, currentCol));
                candyGrid.add(circle, c, r);
            }
        }
    }
}