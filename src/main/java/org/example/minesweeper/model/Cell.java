package org.example.minesweeper.model;

public class Cell {

    private final int colX;
    private final int rowY;
    private boolean isMine;
    private boolean isOpen;
    private boolean isFlag;
    private int nearMines;

    public Cell(int colX, int rowY) {
        this.colX = colX;
        this.rowY = rowY;
    }

    public int getColX() {
        return colX;
    }

    public int getRowY() {
        return rowY;
    }

    public boolean isMine() {
        return isMine;
    }

    public void setMine(boolean mine) {
        isMine = mine;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public boolean isFlag() {
        return isFlag;
    }

    public void setFlag(boolean flag) {
        isFlag = flag;
    }

    public int getNearMines() {
        return nearMines;
    }

    public void setNearMines(int nearMines) {
        this.nearMines = nearMines;
    }
}
