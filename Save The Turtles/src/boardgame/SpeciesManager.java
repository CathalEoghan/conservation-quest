/**
 * 
 */
package boardgame;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static boardgame.UIFormat.pause;
import static boardgame.UIFormat.bold;
import static boardgame.UIFormat.printRainbowHeader;
import static boardgame.UIFormat.printThinDivider;

/**
 * This class organises the Species from the CSV into the Journal portion of the
 * game
 */
public class SpeciesManager {
	public static List<Species> speciesRegistry = new ArrayList<>();

	public static void loadData() {
		speciesRegistry.clear();

		try (BufferedReader br = new BufferedReader(new FileReader("updatedSpecies.csv"))) {
			String line;
			br.readLine();

			while ((line = br.readLine()) != null) {
				String[] details = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

				if (details.length == 7) {
					speciesRegistry.add(new Species(details));
				}
			}
		} catch (IOException e) {
			System.err.println("Error: Could not find csv in project root.");
		}
	}

	public static String getFactByHabitat(String habitatName) {
		if (habitatName == null)
			return null;

		// list for all species in each habitat
		List<Species> matches = new ArrayList<>();
		String searchName = habitatName.trim();

		for (Species s : speciesRegistry) {
			if (s.getNativeHabitat().equalsIgnoreCase(searchName)) {
				matches.add(s);
			}
		}

		if (!matches.isEmpty()) {
			// find a random match so it's not repeating
			int randomIndex = (int) (Math.random() * matches.size());
			Species randomSpecies = matches.get(randomIndex);
			return randomSpecies.getCommonName() + ": " + randomSpecies.getFunFact();
		}
		return null;
	}

	/**
	 * Picks a random species by habitat
	 * 
	 * @param habitat
	 * @return
	 */
	public static Species getRandomSpeciesByHabitat(String habitat) {
		if (habitat == null) {
			return null;
		}

		List<Species> matches = new ArrayList<>();

		for (Species s : speciesRegistry) {
			if (s.getNativeHabitat().equalsIgnoreCase(habitat.trim())) {
				matches.add(s);
			}
		}

		if (matches.isEmpty()) {
			return null;
		}

		int randomIndex = (int) (Math.random() * matches.size());
		return matches.get(randomIndex);
	}

	public static void printPassport(Player player) {
		List<Area> owned = player.getOwnedAreas();

		if (owned.isEmpty()) {
			System.out.println("--- 📭 " + bold(player.getName().toUpperCase()) + "'s passport is empty! ---");
			System.out.println("💡 Try to purchase some habitats in your next game!");
			return;
		}

		printRainbowHeader("OFFICIAL CONSERVATION PASSPORT");
		System.out.println("\n👤 Player: " + bold(player.getName()));
		System.out.println("🛡️ Habitats Protected: " + owned.size());
		printThinDivider();
		System.out.println();

		for (Area area : owned) {
			String biome = area.getField().getName();
			Species species = SpeciesManager.getRandomSpeciesByHabitat(biome);

			if (species != null) {
				String colouredAreaName = AnsiColour.colourText(area.getName(), area.getField().getBiome());
				System.out.println("--- " + colouredAreaName + " ---");
				UIFormat.printPassportStamp(species.getCommonName());
				pause(500);
			}
		}
	}
}
