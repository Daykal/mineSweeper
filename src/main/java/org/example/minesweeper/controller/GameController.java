package org.example.minesweeper.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import org.example.minesweeper.model.Board;
import org.example.minesweeper.model.Cell;

public class GameController {
    @FXML
    private GridPane gridPane;
    @FXML
    private Label statusLabel;
    @FXML
    private Label minesLeftLabel;
    @FXML
    private Button tryAgainButton;

    private Board board;
    private Button[][] buttons;
    private boolean gameOver;

    @FXML
    public void initialize() {
        newGame();
    }

    @FXML
    private void newGame() {
        board = new Board(10, 10, 10);
        buttons = new Button[10][10];
        gameOver = false;

        gridPane.getChildren().clear();
        statusLabel.setText("Good luck!");
        minesLeftLabel.setText("Mines left: ");
        tryAgainButton.setVisible(false);
        tryAgainButton.setManaged(false);

        for (int x = 0; x < board.getSizeX(); x++) {
            for (int y = 0; y < board.getSizeY(); y++) {
                Button button = new Button();
                button.setPrefSize(40, 40);

                int cx = x, cy = y;
                button.setOnMouseClicked(e -> {
                    if (gameOver) return;
                    if (e.getButton() == MouseButton.PRIMARY) {
                        handleOpen(cx, cy);
                    } else if (e.getButton() == MouseButton.SECONDARY) {
                        handleFlag(cx, cy);
                    }
                });

                buttons[x][y] = button;
                gridPane.add(button, x, y);
            }
        }
    }

    private void handleOpen(int x, int y) {
        boolean hitMine = board.openCell(x, y);
        if (hitMine) {
            gameOver = true;
            statusLabel.setText("Boom! Game over.");
            tryAgainButton.setVisible(true);
            tryAgainButton.setManaged(true);
        } else if (board.isWon()) {
            gameOver = true;
            statusLabel.setText("You win! 🎉");
            tryAgainButton.setText("Play again");
            tryAgainButton.setVisible(true);
            tryAgainButton.setManaged(true);
        }
        refresh();
    }

    private void handleFlag(int x, int y) {
        Cell cell = board.getCell(x, y);
        if (!cell.isOpen()) {
            cell.setFlag(!cell.isFlag());
            refresh();
        }
    }

    private void refresh() {
        minesLeftLabel.setText("Mines left: " + board.getMinesLeft());
        for (int x = 0; x < board.getSizeX(); x++) {
            for (int y = 0; y < board.getSizeY(); y++) {
                Cell cell = board.getCell(x, y);
                Button button = buttons[x][y];

                if (cell.isOpen() || gameOver) {
                    button.setDisable(true);
                    if (cell.isMine()) {
                        button.setText("💣");
                    } else if (cell.getNearMines() > 0) {
                        button.setText(String.valueOf(cell.getNearMines()));
                    }
                } else {
                    button.setText(cell.isFlag() ? "🚩" : "");
                }
            }
        }
    }
}