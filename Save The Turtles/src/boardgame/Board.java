/**
 * 
 */
package boardgame;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the Board object
 */
public class Board {
	// Constants for area name
	private static final String JUNGLE = "Jungle";
	private static final String SNOWY = "Snowy";
	private static final String OCEAN = "Ocean";
	private static final String DESERT = "Desert";

	private List<Square> squares = new ArrayList<Square>();

	/**
	 * Constructor for the board and assigns squares to areas
	 */
	public Board() {
		createBoard();
	}

	/**
	 * Creates the full board layout
	 */
	private void createBoard() {
		// Create fields with biome colour
		Field jungle = new Field(JUNGLE, ColourBiome.GREEN);
		Field snowy = new Field(SNOWY, ColourBiome.PURPLE);
		Field ocean = new Field(OCEAN, ColourBiome.BLUE);
		Field desert = new Field(DESERT, ColourBiome.YELLOW);

		// Start and Neutral Square
		squares.add(new StartSquare());
		squares.add(new NeutralSquare("⛰️ Relaxing Retreat"));

		// Ocean - 3 squares
		Area saltySeas = new Area("🌊 Salty Seas", ocean, 150);
		saltySeas.setAmbientSound("seagull.wav");
		squares.add(saltySeas);

		Area rockyReef = new Area("🪸 Rocky Reef", ocean, 200);
		rockyReef.setAmbientSound("waves.wav");
		squares.add(rockyReef);

		Area sandyShores = new Area("🏝️ Sandy Shores", ocean, 250);
		sandyShores.setAmbientSound("dolphin.wav");
		squares.add(sandyShores);

		// Desert - 3 squares
		Area sizzlingSands = new Area("🌵 Sizzling Sands", desert, 175);
		sizzlingSands.setAmbientSound("desertWinds.wav");
		squares.add(sizzlingSands);

		Area dustyDunes = new Area("🐪 Dusty Dunes", desert, 190);
		dustyDunes.setAmbientSound("snake.wav");
		squares.add(dustyDunes);

		Area scorchingSavannah = new Area("☀️ Scorching Savannah", desert, 210);
		scorchingSavannah.setAmbientSound("eagle.wav");
		squares.add(scorchingSavannah);

		// Snowy - 2 squares
		Area glacialGround = new Area("❄️ Glacial Ground", snowy, 100);
		glacialGround.setAmbientSound("polarWind.wav");
		squares.add(glacialGround);

		Area polarPoint = new Area("🐻‍❄️ Polar Point", snowy, 125);
		polarPoint.setAmbientSound("penguin.wav");
		squares.add(polarPoint);

		// Jungle - 2 squares
		Area roaringRainforest = new Area("🐯 Roaring Rainforest", jungle, 300);
		roaringRainforest.setAmbientSound("tiger.wav");
		squares.add(roaringRainforest);

		Area jollyJungle = new Area("🌿 Jolly Jungle", jungle, 325);
		jollyJungle.setAmbientSound("monkey.wav");
		squares.add(jollyJungle);
	}

	/**
	 * Returns the square at a given position.
	 */
	public Square getSquare(int position) {
		return squares.get(position % squares.size());
	}

	public List<Square> getSquares() {
		return squares;
	}

	/**
	 * Returns total number of squares on board.
	 */
	public int getSize() {
		return squares.size();
	}

}
