package com.example.GameComponents;

public class Cell {
    private boolean mine;
    private boolean revealed;
    private boolean flagged;

    public boolean hasMine() {
        return mine;
    }

    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
        if (revealed) {
            this.flagged = false;
        }
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void toggleFlag() {
        if (revealed) return;
        this.flagged = !this.flagged;
    }

    public void setFlagged(boolean flagged) {
        if (revealed) return;
        this.flagged = flagged;
    }
}