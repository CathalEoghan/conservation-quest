/**
 * 
 */
package boardgame;

import java.util.Random;

/**
 * Represents the dice system: - One 4-sided dice for movement - One 4-sided
 * colour dice for biome-triggered scenarios
 */
public class Dice {
	// Constant value for number of dice sides
	private static final int DICE_SIDES = 4;

	private Random random = new Random();

	/**
	 * Rolls the numbered dice (1-4) for movement
	 */
	public int rollMovement() {
		int roll = random.nextInt(DICE_SIDES) + 1;
		// System.out.println("You rolled: " + roll);
		return roll;
	}

	/**
	 * Rolls the colour dice (1-4)
	 */
	public ColourBiome rollColourDice() {

		int colourRoll = random.nextInt(DICE_SIDES) + 1;
		ColourBiome result;

		switch (colourRoll) {

		case 1:
			result = ColourBiome.YELLOW;
			break;

		case 2:
			result = ColourBiome.BLUE;
			break;

		case 3:
			result = ColourBiome.PURPLE;
			break;

		case 4:
			result = ColourBiome.GREEN;
			break;

		default:
			result = ColourBiome.GREEN;
		}

		return result;
	}
}
