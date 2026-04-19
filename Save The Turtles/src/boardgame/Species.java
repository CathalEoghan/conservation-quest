/**
*
*/
package boardgame;

/**
 * This class reads from the CSV and imports the data into the Species object
 */
// vars
public class Species {
	private String commonName;
	private String latinName;
	private String riskLevel;
	private String nativeHabitat;
	private String region;
	private String funFact;
	private String category;

	public Species(String[] data) {
		// Breaks up CSV into parts and removing double quotes
		this.commonName = data[0].trim().replace("\"", "");
		this.latinName = data[1].trim().replace("\"", "");
		this.riskLevel = data[2].trim().replace("\"", "");
		this.nativeHabitat = data[3].trim().replace("\"", "");
		this.region = data[4].trim().replace("\"", "");
		this.funFact = data[5].trim().replace("\"", "");
		this.category = data[6].trim().replace("\"", "");
	}

	// Getters

	/**
	 * @return the commonName
	 */
	public String getCommonName() {
		return commonName;
	}

	/**
	 * @return the latinName
	 */
	public String getLatinName() {
		return latinName;
	}

	/**
	 * @return the riskLevel
	 */
	public String getRiskLevel() {
		return riskLevel;
	}

	/**
	 * @return the nativeHabitat
	 */
	public String getNativeHabitat() {
		return nativeHabitat;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @return the funFact
	 */
	public String getFunFact() {
		return funFact;
	}

	/**
	 * @return the category of the species
	 */
	public String getCategory() {
		return category;
	}

}
