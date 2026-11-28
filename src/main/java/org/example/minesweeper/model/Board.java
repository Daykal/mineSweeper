package org.example.minesweeper.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    private final int sizeX;
    private final int sizeY;
    private final Cell[][] grid;

    public Board(int sizeX, int sizeY, int mineCount) {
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
        placeMines(mineCount);
        calculateNearMines();
    }

    private void placeMines(int mineCount) {
        Random random = new Random();
        int placed = 0;

        while (placed < mineCount) {
            int x = random.nextInt(sizeX);
            int y = random.nextInt(sizeY);

            Cell cell = grid[x][y];
            if (!cell.isMine()) {
                cell.setMine(true);
                placed++;
            }
        }
    }

    private void calculateNearMines() {
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                grid[x][y].setNearMines(countNeighborMines(x, y));
            }
        }
    }

    public int countNeighborMines(int x, int y) {
        int count = 0;

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int neighborX = x + dx;
                int neighborY = y + dy;
                if (neighborX < 0 || neighborX >= sizeX || neighborY < 0 || neighborY >= sizeY) continue;
                if (grid[neighborX][neighborY].isMine()) {
                    count++;
                }
            }
        }
        return count;
    }

    public List<Cell> getNeighbors(int x, int y) {
        List<Cell> neighbors = new ArrayList<>();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int neighborX = x + dx;
                int neighborY = y + dy;
                if (neighborX >= 0 && neighborX < sizeX && neighborY >= 0 && neighborY < sizeY) {
                    neighbors.add(grid[neighborX][neighborY]);
                }
            }
        }
        return neighbors;
    }

    public boolean openCell(int x, int y) {
        Cell cell = grid[x][y];
        if (cell.isOpen() || cell.isFlag()) return false;
        cell.setOpen(true);
        if (cell.isMine()) {
            return true;
        }
        if (cell.getNearMines() == 0) {
            for (Cell neighbor : getNeighbors(x, y)) {
                openCell(neighbor.getColX(), neighbor.getRowY());
            }
        }
        return false;
    }
}
