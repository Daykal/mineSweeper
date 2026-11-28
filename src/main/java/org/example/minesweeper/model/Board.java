package org.example.minesweeper.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    private final int sizeX;
    private final int sizeY;
    private final Cell[][] grid;
    private final int mineAmount;
    private boolean minesPlaced = false;

    public Board(int sizeX, int sizeY, int mineAmount) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.mineAmount = mineAmount;
        this.grid = new Cell[sizeX][sizeY];
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                grid[x][y] = new Cell(x, y);
                //Cell cell = grid[x][y];
                //System.out.println("x=" + cell.getColX() + ", y=" + cell.getRowY());
            }
        }
    }

    private void placeMines(int safeX, int safeY) {
        Random random = new Random();
        int placed = 0;

        while (placed < mineAmount) {
            int x = random.nextInt(sizeX);
            int y = random.nextInt(sizeY);

            if (x == safeX && y == safeY) continue;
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

        for (Cell neighbor : getNeighbors(x, y)) {
            if (neighbor.isMine()) {
                count++;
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
        if (!minesPlaced) {
            placeMines(x, y);
            calculateNearMines();
            minesPlaced = true;
        }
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

    public boolean isWon() {
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                Cell cell = grid[x][y];
                if (!cell.isMine() && !cell.isOpen()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getMinesLeft() {
        int flags = 0;
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                if (grid[x][y].isFlag()) {
                    flags++;
                }
            }
        }
        return mineAmount - flags;
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public Cell getCell(int x, int y) {
        return grid[x][y];
    }
}
