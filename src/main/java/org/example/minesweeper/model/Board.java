package org.example.minesweeper.model;

public class Board {
    private final int sizeX;
    private final int sizeY;
    private final Cell [][] grid;

    public Board(int sizeX, int sizeY) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.grid = new Cell[sizeX][sizeY];
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                grid[x][y] = new Cell(x, y);
                Cell cell = grid[x][y];
                System.out.println("x=" + cell.getColX() + ", y=" + cell.getRowY());
            }
        }
    }
}
