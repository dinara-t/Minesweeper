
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
}
