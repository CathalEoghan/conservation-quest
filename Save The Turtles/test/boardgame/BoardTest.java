package boardgame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoardTest {

	private Board board;

	@BeforeEach
	void setUp() {
		board = new Board();
	}

	@Test
	void testBoardIsCreated() {
		assertNotNull(board);
	}

	@Test
	void testBoardSize() {
		// Based on createBoard() there should be 12 squares
		assertEquals(12, board.getSize());
	}

	@Test
	void testSquaresListNotEmpty() {
		assertFalse(board.getSquares().isEmpty());
	}

	@Test
	void testFirstSquareIsStartSquare() {
		Square square = board.getSquare(0);
		assertTrue(square instanceof StartSquare);
	}

	@Test
	void testSecondSquareIsNeutralSquare() {
		Square square = board.getSquare(1);
		assertTrue(square instanceof NeutralSquare);
	}

	@Test
	void testGetSquareReturnsCorrectPosition() {
		Square square1 = board.getSquare(3);
		Square square2 = board.getSquares().get(3);

		assertEquals(square2, square1);
	}

	@Test
	void testGetSquareWrapsAroundBoard() {
		Square square1 = board.getSquare(0);
		Square square2 = board.getSquare(board.getSize());

		assertEquals(square1, square2);
	}

	@Test
	void testAreaSquaresExist() {
		boolean hasArea = board.getSquares().stream().anyMatch(square -> square instanceof Area);

		assertTrue(hasArea);
	}

	@Test
	void testNumberOfAreaSquares() {
		long areaCount = board.getSquares().stream().filter(square -> square instanceof Area).count();

		assertEquals(10, areaCount);
	}

	@Test
	void testAreasHaveFields() {
		for (Square square : board.getSquares()) {
			if (square instanceof Area) {
				Area area = (Area) square;
				assertNotNull(area.getField());
			}
		}
	}

	@Test
	void testFieldBiomeExists() {
		for (Square square : board.getSquares()) {
			if (square instanceof Area) {
				Area area = (Area) square;
				assertNotNull(area.getField().getBiome());
			}
		}
	}
}
