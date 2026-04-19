
/**
 * 
 */
package boardgame;

/**
 * ANSI colour codes for console output
 */
public class AnsiColour {

	public static final String RESET = "\u001B[0m";

	public static final String GREEN = "\u001B[32m"; // Jungle
	public static final String YELLOW = "\u001B[33m"; // Desert
	public static final String BLUE = "\u001B[34m"; // Ocean
	public static final String PURPLE = "\u001B[35m"; // Snowy

	public static final String RED = "\033[31m";
	public static final String ORANGE = "\033[38;5;208m";
	public static final String PINK = "\033[38;5;213m";
	public static final String TEAL = "\033[36m";
	public static final String BROWN = "\033[38;5;94m";
	public static final String MAGENTA = "\033[95m";
	public static final String BOLD = "\033[1m";

	/**
	 * Colours titles of biomes
	 * 
	 * @param text
	 * @param colour
	 * @return
	 */
	public static String colourText(String text, ColourBiome colour) {
		switch (colour) {
		case GREEN:
			return GREEN + text + RESET;
		case BLUE:
			return BLUE + text + RESET;
		case YELLOW:
			return YELLOW + text + RESET;
		case PURPLE:
			return PURPLE + text + RESET;
		default:
			return text;
		}
	}

	/**
	 * Rainbow text for the 'rainbow' header
	 * 
	 * @param text
	 * @return
	 */
	public static String rainbowText(String text) {

		String[] colours = { RED, BLUE, GREEN, ORANGE, PINK, YELLOW, GREEN, PURPLE, TEAL, BROWN, MAGENTA };

		StringBuilder result = new StringBuilder();

		int colourIndex = 0;

		for (char c : text.toCharArray()) {

			if (c == ' ') {
				result.append(" ");
				continue;
			}

			result.append(BOLD).append(colours[colourIndex % colours.length]).append(c);

			colourIndex++;
		}

		result.append(RESET);

		return result.toString();
	}

}
