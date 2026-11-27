package org.example.minesweeper.model;

public class Cell {

    private final int colX;
    private final int rowY;
    private boolean isBomb;
    private boolean isOpen;
    private boolean isFlag;
    private int nearBombs;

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

    public boolean isBomb() {
        return isBomb;
    }

    public void setBomb(boolean bomb) {
        isBomb = bomb;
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

    public int getNearBombs() {
        return nearBombs;
    }

    public void setNearBombs(int nearBombs) {
        this.nearBombs = nearBombs;
    }
}
