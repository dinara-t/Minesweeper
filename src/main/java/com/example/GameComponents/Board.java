package com.example.GameComponents;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

public class Board {
    private final int rows;
    private final int cols;
    private final int mines;
    private final Cell[][] grid;

    public Board(int rows, int cols, int mines, Random random) {
        if (rows <= 0 || cols <= 0) throw new IllegalArgumentException("Invalid size");
        if (mines < 0 || mines >= rows * cols) throw new IllegalArgumentException("Invalid mine count");
        this.rows = rows;
        this.cols = cols;
        this.mines = mines;
        this.grid = new Cell[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Cell();
            }
        }
        placeMines(random);
    }

    public int rows() {
        return rows;
    }

    public int cols() {
        return cols;
    }

    public int mines() {
        return mines;
    }

    public boolean inBounds(Coord c) {
        return c.row() >= 0 && c.row() < rows && c.col() >= 0 && c.col() < cols;
    }

    public boolean hasMine(Coord c) {
        return grid[c.row()][c.col()].hasMine();
    }

    public boolean isRevealed(Coord c) {
        return grid[c.row()][c.col()].isRevealed();
    }

    public boolean isFlagged(Coord c) {
        return grid[c.row()][c.col()].isFlagged();
    }

    public boolean toggleFlag(Coord c) {
        if (!inBounds(c)) return false;
        Cell cell = grid[c.row()][c.col()];
        if (cell.isRevealed()) return false;
        cell.toggleFlag();
        return true;
    }

    public void reveal(Coord c) {
        if (!inBounds(c)) return;
        Cell cell = grid[c.row()][c.col()];
        if (cell.isFlagged()) return;
        cell.setRevealed(true);
    }

    public int adjacentMines(Coord c) {
        int count = 0;
        for (Coord n : neighbours8(c)) {
            if (hasMine(n)) count++;
        }
        return count;
    }

    public int revealWithCascade(Coord start) {
        if (!inBounds(start)) return 0;
        if (hasMine(start)) return 0;
        if (isRevealed(start)) return 0;
        if (isFlagged(start)) return 0;

        int startCount = adjacentMines(start);
        if (startCount != 0) {
            reveal(start);
            return 1;
        }

        Queue<Coord> q = new ArrayDeque<>();
        Set<Coord> seen = new HashSet<>();
        q.add(start);
        seen.add(start);

        int revealedSafe = 0;

        while (!q.isEmpty()) {
            Coord cur = q.poll();
            if (!inBounds(cur)) continue;
            if (hasMine(cur)) continue;
            if (isRevealed(cur)) continue;
            if (isFlagged(cur)) continue;

            reveal(cur);
            revealedSafe++;

            if (adjacentMines(cur) == 0) {
                for (Coord n : neighbours8(cur)) {
                    if (!seen.contains(n) && !hasMine(n) && !isRevealed(n) && !isFlagged(n)) {
                        seen.add(n);
                        q.add(n);
                    }
                }
            }
        }

        return revealedSafe;
    }

    public int revealedSafeCount() {
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = grid[r][c];
                if (cell.isRevealed() && !cell.hasMine()) count++;
            }
        }
        return count;
    }

    public int mineCountPlaced() {
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c].hasMine()) count++;
            }
        }
        return count;
    }

    public boolean allMinesUnique() {
        Set<Integer> seen = new HashSet<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c].hasMine()) {
                    int idx = r * cols + c;
                    if (seen.contains(idx)) return false;
                    seen.add(idx);
                }
            }
        }
        return true;
    }

    public void clearAllForTest() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c].setMine(false);
                grid[r][c].setRevealed(false);
                grid[r][c].setFlagged(false);
            }
        }
    }

    public void setMineForTest(Coord c, boolean mine) {
        grid[c.row()][c.col()].setMine(mine);
    }

    public void setFlagForTest(Coord c, boolean flagged) {
        grid[c.row()][c.col()].setFlagged(flagged);
    }

    private void placeMines(Random random) {
        int total = rows * cols;
        List<Integer> positions = new ArrayList<>(total);
        for (int i = 0; i < total; i++) positions.add(i);
        Collections.shuffle(positions, random);
        for (int i = 0; i < mines; i++) {
            int pos = positions.get(i);
            int r = pos / cols;
            int c = pos % cols;
            grid[r][c].setMine(true);
        }
    }

    private List<Coord> neighbours8(Coord c) {
        List<Coord> out = new ArrayList<>(8);
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                int nr = c.row() + dr;
                int nc = c.col() + dc;
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    out.add(new Coord(nr, nc));
                }
            }
        }
        return out;
    }
}