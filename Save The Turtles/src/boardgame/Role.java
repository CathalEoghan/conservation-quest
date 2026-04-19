package boardgame;

import java.util.*;

/**
 * This class represents a Role object
 */
public enum Role {

	MARINE_BIOLOGIST("🐟 Marine Biologist",
			"Marine biologists study ocean ecosystems and help protect endangered sea life."),

	WILDLIFE_SCIENTIST("🐾 Wildlife Scientist",
			"Wildlife scientists research animal populations and think of ways to protect biodiversity."),

	CONSERVATION_OFFICER("🌍 Conservation Officer",
			"Conservation officers enforce environmental laws and protect natural habitats."),

	REHABILITATION_SPECIALIST("❤️‍🩹 Rehabilitation Specialist",
			"Wildlife rehabilitation specialists rescue and care for injured animals.\nThey then release them back into the wild!"),

	BOTANIST("🌱 Botanist", "Botanists study plants and help protect endangered plant species and ecosystems."),

	ORNITHOLOGIST("🦜 Ornithologist",
			"Ornithologists study birds and help track migration patterns and protect endangered bird species."),

	OCEAN_CONSERVATIONIST("🌊 Ocean Conservationist",
			"Ocean conservationists protect marine ecosystems such as coral reefs and coastal habitats."),

	FOREST_RANGER("🌲 Forest Ranger", "Forest rangers manage and protect forests, wildlife, and national parks."),

	ECOLOGIST("🐘 Ecologist", "Ecologists study how living organisms interact with each other and their environment.");

	private String displayName;
	private String description;

	private static final Random random = new Random();
	private static List<Role> availableRoles = new ArrayList<>();

	static {
		resetRoles();
	}

	Role(String displayName, String description) {
		this.displayName = displayName;
		this.description = description;
	}

	/**
	 * Gets a random role for players
	 * 
	 * @return
	 */
	public static Role getRandomRole() {

		if (availableRoles.isEmpty()) {
			throw new IllegalStateException("No roles left to assign.");
		}

		int index = random.nextInt(availableRoles.size());
		return availableRoles.remove(index);
	}

	/**
	 * Resets the players' roles
	 */
	public static void resetRoles() {
		availableRoles.clear();
		availableRoles.addAll(Arrays.asList(values()));
	}

	/**
	 * Gets description of the player's role
	 * 
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	@Override
	public String toString() {
		return displayName;
	}
}