import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.example.GameComponents.Board;
import com.example.GameComponents.Coord;

public class BoardTest {

    @Test
    void placesExactNumberOfMines() {
        Board b = new Board(10, 10, 10, new Random(123));
        assertEquals(10, b.mineCountPlaced());
    }

    @Test
    void minesAreUniquePositions() {
        Board b = new Board(10, 10, 10, new Random(456));
        assertTrue(b.allMinesUnique());
    }

    @Test
    void adjacentMineCountIsCorrectInKnownSetup() {
        Board b = new Board(5, 5, 1, new Random(1));
        b.clearAllForTest();
        b.setMineForTest(new Coord(2, 2), true);

        assertEquals(1, b.adjacentMines(new Coord(1, 1)));
        assertEquals(1, b.adjacentMines(new Coord(1, 2)));
        assertEquals(1, b.adjacentMines(new Coord(1, 3)));
        assertEquals(1, b.adjacentMines(new Coord(2, 1)));
        assertEquals(0, b.adjacentMines(new Coord(2, 2)));
        assertEquals(1, b.adjacentMines(new Coord(2, 3)));
        assertEquals(1, b.adjacentMines(new Coord(3, 1)));
        assertEquals(1, b.adjacentMines(new Coord(3, 2)));
        assertEquals(1, b.adjacentMines(new Coord(3, 3)));
        assertEquals(0, b.adjacentMines(new Coord(0, 0)));
    }

    @Test
    void cascadeRevealRevealsRegionOfZerosAndBoundaryNumbers() {
        Board b = new Board(5, 5, 1, new Random(1));
        b.clearAllForTest();
        b.setMineForTest(new Coord(4, 4), true);

        int newly = b.revealWithCascade(new Coord(0, 0));
        assertTrue(newly > 1);

        assertTrue(b.isRevealed(new Coord(0, 0)));
        assertTrue(b.isRevealed(new Coord(3, 3)));
        assertFalse(b.isRevealed(new Coord(4, 4)));

        int safeRevealed = b.revealedSafeCount();
        assertTrue(safeRevealed >= 20);
        assertTrue(safeRevealed <= 24);
    }

    @Test
    void revealWithCascadeRevealsOnlyOneIfNumberCell() {
        Board b = new Board(3, 3, 1, new Random(1));
        b.clearAllForTest();
        b.setMineForTest(new Coord(0, 0), true);

        int newly = b.revealWithCascade(new Coord(1, 1));
        assertEquals(1, newly);
        assertTrue(b.isRevealed(new Coord(1, 1)));
    }

    @Test
    void flagTogglesOnHiddenCell() {
        Board b = new Board(3, 3, 0, new Random(1));
        Coord c = new Coord(1, 1);

        assertFalse(b.isFlagged(c));
        assertTrue(b.toggleFlag(c));
        assertTrue(b.isFlagged(c));
        assertTrue(b.toggleFlag(c));
        assertFalse(b.isFlagged(c));
    }

    @Test
    void cannotFlagARevealedCell() {
        Board b = new Board(3, 3, 0, new Random(1));
        Coord c = new Coord(1, 1);

        b.reveal(c);
        assertTrue(b.isRevealed(c));
        assertFalse(b.toggleFlag(c));
        assertFalse(b.isFlagged(c));
    }

    @Test
    void revealDoesNothingIfCellIsFlagged() {
        Board b = new Board(3, 3, 0, new Random(1));
        Coord c = new Coord(0, 0);

        b.toggleFlag(c);
        assertTrue(b.isFlagged(c));

        b.reveal(c);
        assertFalse(b.isRevealed(c));
    }

    @Test
    void revealWithCascadeDoesNothingIfStartCellIsFlagged() {
        Board b = new Board(5, 5, 0, new Random(1));
        Coord start = new Coord(0, 0);

        b.toggleFlag(start);
        assertTrue(b.isFlagged(start));

        int newly = b.revealWithCascade(start);
        assertEquals(0, newly);
        assertFalse(b.isRevealed(start));
    }

    @Test
    void clearingBoardAlsoClearsFlags() {
        Board b = new Board(3, 3, 0, new Random(1));
        Coord c = new Coord(2, 2);

        b.toggleFlag(c);
        assertTrue(b.isFlagged(c));

        b.clearAllForTest();
        assertFalse(b.isFlagged(c));
        assertFalse(b.isRevealed(c));
        assertFalse(b.hasMine(c));
    }
}