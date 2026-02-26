package com.example;

import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

import com.example.GameComponents.Board;
import com.example.GameComponents.Coord;

public class Main {
    public static void main(String[] args) {
        int rows = 10;
        int cols = 10;
        int mines = 10;

        Scanner sc = new Scanner(System.in);

        System.out.println("Minesweeper");
        System.out.println("Enter grid as: rows cols mines (e.g. 10 10 10) or press Enter for default:");
        System.out.print("> ");
        String setup = sc.nextLine();

        if (setup != null) {
            String s = setup.trim();
            if (!s.isEmpty()) {
                Optional<int[]> cfg = parseConfig(s);
                if (cfg.isEmpty()) {
                    System.out.println("Invalid setup. Using default 10 10 10.");
                } else {
                    rows = cfg.get()[0];
                    cols = cfg.get()[1];
                    mines = cfg.get()[2];
                }
            }
        }

        Board board;
        try {
            board = new Board(rows, cols, mines, new Random());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid configuration: " + e.getMessage());
            System.out.println("Using default 10 10 10.");
            rows = 10;
            cols = 10;
            mines = 10;
            board = new Board(rows, cols, mines, new Random());
        }

        int totalSafe = rows * cols - mines;
        int revealedSafe = 0;

        System.out.println("Enter: row col to reveal (e.g. 3 7)");
        System.out.println("Or: f row col to flag/unflag (e.g. f 3 7)");
        System.out.println("Type 'quit' to exit.");
        System.out.println("Grid: " + rows + "x" + cols + ", Mines: " + mines);

        while (true) {
            render(board, false);
            System.out.print("> ");
            String input = sc.nextLine();

            if (input == null) continue;
            String trimmed = input.trim();

            if (trimmed.equalsIgnoreCase("quit") || trimmed.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye.");
                return;
            }

            ParsedMove move = parseMove(trimmed, rows, cols);
            if (move == null) {
                System.out.println("Invalid input. Use 'row col' or 'f row col'.");
                continue;
            }

            Coord c = move.coord;

            if (move.isFlag) {
                if (board.isRevealed(c)) {
                    System.out.println("Cannot flag a revealed cell.");
                } else {
                    board.toggleFlag(c);
                }
                continue;
            }

            // ---- REVEAL LOGIC ----

            if (board.isRevealed(c)) {
                System.out.println("Cell already revealed. Choose another cell.");
                continue;
            }

            if (board.isFlagged(c)) {
                System.out.print("Cell is flagged. Reveal anyway? (y/n): ");
                String confirm = sc.nextLine().trim().toLowerCase();
                if (!confirm.equals("y") && !confirm.equals("yes")) {
                    continue;
                }
                board.toggleFlag(c); // remove flag
            }

            if (board.hasMine(c)) {
                board.reveal(c);
                render(board, true);
                System.out.println("boom!");
                return;
            }

            int newly = board.revealWithCascade(c);
            revealedSafe += newly;

            if (revealedSafe >= totalSafe) {
                render(board, true);
                System.out.println("You win!");
                return;
            }
        }
    }

    private static void render(Board board, boolean revealMines) {
        int rows = board.rows();
        int cols = board.cols();

        StringBuilder header = new StringBuilder("    ");
        for (int c = 0; c < cols; c++) {
            header.append(String.format("%-4d", c));
        }
        System.out.println(header);

        for (int r = 0; r < rows; r++) {
            StringBuilder line = new StringBuilder();
            line.append(String.format("%-3d ", r));
            for (int c = 0; c < cols; c++) {
                Coord p = new Coord(r, c);

                if (!board.isRevealed(p)) {
                    if (board.isFlagged(p)) {
                        line.append("[F]");
                    } else if (revealMines && board.hasMine(p)) {
                        line.append("[*]");
                    } else {
                        line.append("[ ]");
                    }
                } else {
                    if (board.hasMine(p)) {
                        line.append("[*]");
                    } else {
                        int n = board.adjacentMines(p);
                        line.append("[").append(n).append("]");
                    }
                }

                line.append(" ");
            }
            System.out.println(line);
        }
    }

    private static ParsedMove parseMove(String raw, int rows, int cols) {
        String[] parts = raw.trim().split("\\s+");

        if (parts.length == 2) {
            Optional<Coord> c = parseCoord(parts[0] + " " + parts[1], rows, cols);
            if (c.isEmpty()) return null;
            return new ParsedMove(false, c.get());
        }

        if (parts.length == 3) {
            String cmd = parts[0].toLowerCase();
            if (!cmd.equals("f") && !cmd.equals("flag")) return null;

            Optional<Coord> c = parseCoord(parts[1] + " " + parts[2], rows, cols);
            if (c.isEmpty()) return null;
            return new ParsedMove(true, c.get());
        }

        return null;
    }

    private static Optional<Coord> parseCoord(String raw, int rows, int cols) {
        String[] parts = raw.trim().split("\\s+");
        if (parts.length != 2) return Optional.empty();
        try {
            int r = Integer.parseInt(parts[0]);
            int c = Integer.parseInt(parts[1]);
            if (r < 0 || r >= rows || c < 0 || c >= cols) return Optional.empty();
            return Optional.of(new Coord(r, c));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private static Optional<int[]> parseConfig(String raw) {
        String[] parts = raw.trim().split("\\s+");
        if (parts.length != 3) return Optional.empty();
        try {
            int r = Integer.parseInt(parts[0]);
            int c = Integer.parseInt(parts[1]);
            int m = Integer.parseInt(parts[2]);
            if (r <= 0 || c <= 0) return Optional.empty();
            if (m < 0 || m >= r * c) return Optional.empty();
            return Optional.of(new int[] { r, c, m });
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private static final class ParsedMove {
        final boolean isFlag;
        final Coord coord;

        ParsedMove(boolean isFlag, Coord coord) {
            this.isFlag = isFlag;
            this.coord = coord;
        }
    }
}