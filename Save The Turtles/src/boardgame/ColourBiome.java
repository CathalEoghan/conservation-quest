/**
 * 
 */
package boardgame;

/**
 * Each colour corresponds to a biome within the the board game
 */
public enum ColourBiome {

	YELLOW("Desert"), BLUE("Ocean"), PURPLE("Snowy"), GREEN("Jungle");

	private final String biomeName;

	/**
	 * Constructor for the base colour biome, links the colour enum to the string
	 * descriptor
	 * 
	 * @param biomeName : Name of the biome corresponding to the colour
	 */
	ColourBiome(String biomeName) {
		this.biomeName = biomeName;
	}

	/**
	 * Getter for the biome name string
	 * 
	 * @return Biome name
	 */
	public String getBiomeName() {
		return biomeName;
	}

}
