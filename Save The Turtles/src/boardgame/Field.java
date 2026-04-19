/**
 * 
 */
package boardgame;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a biome grouping of areas
 */
public class Field {

	private String name;
	private ColourBiome biome;
	private List<Area> areas = new ArrayList<Area>();

	/**
	 * Constructor for a field
	 * 
	 * @param name
	 * @param biome
	 */
	public Field(String name, ColourBiome biome) {
		this.name = name;
		this.biome = biome;
	}

	public void addArea(Area area) {
		areas.add(area);
	}

	public String getName() {
		return name;
	}

	public ColourBiome getBiome() {
		return biome;
	}

}
