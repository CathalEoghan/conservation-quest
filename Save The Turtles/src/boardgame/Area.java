/**
 * 
 */
package boardgame;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import static boardgame.UIFormat.bold;
import static boardgame.UIFormat.pause;

/**
 * This class represents the Square object
 */
public class Area extends Square {
	// Constant values, can be altered easily
	private static final int DEVELOPMENT_COST = 125;
	private static final int MAX_DEVELOPMENT = 4;

	private static final String[] UPGRADE_TEXT = { "🎉 The centre celebrates the opening of a new wing!\n",
			"☕ The centre opens a new café; it's a massive hit with the locals!\n",
			"🏛️ The formerly cramped entrance hall is expanded at the centre.\n",
			"🎁 The centre opens a cool new gift shop!\n",
			"🐦‍⬛ A new bird habitat is built at the front of the centre.\n",
			"👨‍🏫 The centre adds a new lecture hall, where local educators give inspiring talks to the public!\n",
			"🪴 A beautiful new arboretum is opened to the public at the centre.\n",
			"🌷 A new flower garden opens outside the visitor centre - it's beautiful!\n",
			"📖 A new book shop is built in the centre!\n",
			"🚧 Some well-needed renovations are made to the centre's habitats.\n",
			"👋 New visitors are welcomed to the centre's new wing.\n",
			"🎁 The gift shop is expanded and the centre has never been so busy!\n",
			"🏛️ A new museum dedicated to conservation is opened in the centre.\n",
			"🦒 Several new habitats are added to the centre!\n",
			"🚌 A new bus station opens beside the centre to handle growing visitor numbers.\n",
			"🛋️ The staffroom is renovated for the centre's hardworking employees!\n",
			"🪴 The centre's new greenhouses are drawing large crowds!\n",
			"🛠️ The centre's layout is improved to keep up with the amount of weekly visitors.\n",
			"🔬 To help conservation efforts, a cutting-edge research lab is opened in the centre!\n",
			"❤️‍🩹 A new wildlife clinic is opened in the centre!\n",
			"🎪 A lively fairground opens behind the centre, attracting crowds of visitors!\n" };

	private Field field;
	private Player owner;
	private int price;
	private int developmentLevel = 0;
	private String ambientSound;

	private static final Random random = new Random();

	/**
	 * @param name
	 */
	public Area(String name, Field field, int price) {
		super(name);
		this.field = field;
		this.price = price;
		field.addArea(this);
	}

	/**
	 * Will offer a purchase to the player if the square they have landed on is not
	 * owned. If square is owned by another player takes fee from them and adds to
	 * owner's Eco-Point balance. Offers ability to develop the square if landed on
	 * by owner.
	 */
	@Override
	public void landOn(Player player, Game game) {
		pause(1000);

		System.out.println("\nWelcome to the " + AnsiColour.colourText(name, field.getBiome()) + "! (Biome: "
				+ AnsiColour.colourText(field.getName(), field.getBiome()) + ")");

		pause(1000);
		displaySpeciesFast();

		if (game.getCurrentColour() == field.getBiome() && game.isScenariosEnabled()) {
			pause(1000);
			SoundManager.playSoundEffect("gasp.wav");
			System.out.println("\n⚠️ " + bold("Colour matches biome!") + " Special scenario triggered...\n");
			pause(2000);
			ScenarioManager.triggerScenario(player, this, game);
			pause(2500);
		}

		if (owner == null) {
			game.offerPurchase(player, this);

		} else if (owner != player) {
			if (player.isCancelLandingFee()) {
				pause(1000);

				if (!player.isSilentCancelLandingFee()) {
					System.out.println("❌ No visiting fee is required this turn!");
				}

				player.setCancelLandingFee(false);
				player.setSilentCancelLandingFee(false);

			} else {
				int fee = getLandingFee();
				pause(1000);
				SoundManager.playSoundEffect("coins.wav");

				boolean paid = player.updateEcoPoints(-fee,
						"\n👋 You pay a visiting fee to " + bold(owner.getName().toUpperCase()) + ".");

				if (paid) {
					owner.updateEcoPointsSilent(fee);
				}
			}

		} else {
			game.offerDevelopment(player, this);
		}
	}

	/**
	 * Allows the player to increase the development of the square they are
	 * currently on if they own the square
	 * 
	 * @param player : The owner of the current square
	 */
	public void develop(Player player) {
		if (developmentLevel < MAX_DEVELOPMENT) {

			pause(1000);
			String upgradeMessage = UPGRADE_TEXT[ThreadLocalRandom.current().nextInt(UPGRADE_TEXT.length)];

			boolean success = player.updateEcoPointsWithExtraMessage(-getDevelopmentCost(), "\n🏗️ You have "
					+ bold("developed") + " the " + AnsiColour.colourText(name, field.getBiome()) + "!",
					upgradeMessage);

			if (success) {
				player.incrementUpgradesBuilt(); // For the bonus award
				pause(1000);
				developmentLevel++;
			}

		} else {
			pause(1000);
			System.out.println(
					"\n🏢 " + AnsiColour.colourText(name, field.getBiome()) + " is " + bold("fully developed!"));
		}
	}

	private void displaySpeciesFast() {
		String habitat = field.getName();
		Species sp = SpeciesManager.getRandomSpeciesByHabitat(habitat);

		if (sp == null) {
			return;
		}

		System.out.println("\n🔎 Look! You found an endangered species!\n");
		pause(1000);
		System.out.println("================================");
		System.out.println();

		pause(200);
		System.out.println(bold("💬 Common Name") + "\n" + sp.getCommonName());
		pause(200);

		System.out.println(bold("📜 Latin Name") + "\n" + sp.getLatinName());
		pause(200);

		System.out.println(bold("🌍 Native Region") + "\n" + sp.getRegion());
		pause(200);

		System.out.println(bold("⚠️ Risk Level") + "\n" + sp.getRiskLevel());
		pause(200);

		System.out.println(bold("✨ Fun Fact"));
		UIFormat.printFactBySentence(sp.getFunFact());

		System.out.println();
		pause(200);
		System.out.println("================================");
		pause(2500);
	}

	// GETTERS AND SETTERS

	/**
	 * Sets the owner of the area
	 * 
	 * @param owner
	 */
	public void setOwner(Player newOwner) {

		if (this.owner != null) {
			this.owner.removeArea(this); // removes from previous owner
		}

		this.owner = newOwner;

		if (newOwner != null) {
			newOwner.addArea(this);
		}
	}

	/**
	 * 
	 * @return
	 */
	public Player getOwner() {
		return owner;
	}

	/**
	 * 
	 * @return
	 */
	public Field getField() {
		return field;
	}

	/**
	 * 
	 * @return
	 */
	public int getDevelopmentLevel() {
		return developmentLevel;

	}

	public int getLandingFee() {
	    return (price / 2) + (developmentLevel * 50);
	}
	
	private double priceModifier = 1.0;

	public int getPrice() {
		return (int) (price * priceModifier) + priceSurcharge;
	}

	public void setPriceModifier(double modifier) {
		this.priceModifier = modifier;
	}

	private int priceSurcharge = 0;

	public void setPriceSurcharge(int amount) {
		this.priceSurcharge = amount;
	}

	public void resetPriceModifier() {
		this.priceModifier = 1.0;
		this.priceSurcharge = 0; // reset both together
	}

	private boolean purchaseBonus = false;

	public void setPurchaseBonus(boolean value) {
		this.purchaseBonus = value;
	}

	public boolean hasPurchaseBonus() {
		return purchaseBonus;
	}

	private boolean forcedPurchase = false;

	public void setForcedPurchase(boolean value) {
		this.forcedPurchase = value;
	}

	public boolean isForcedPurchase() {
		return forcedPurchase;
	}

	public int getDevelopmentCost() {
		return (int) (DEVELOPMENT_COST * priceModifier) + priceSurcharge;
	}

	public void setAmbientSound(String ambientSound) {
		this.ambientSound = ambientSound;
	}

	public String getAmbientSound() {
		return ambientSound;
	}

	/***
	 * Grants a free upgrade
	 */
	public void developFree(Player player) {
		if (developmentLevel < MAX_DEVELOPMENT) {
			developmentLevel++;
			player.incrementUpgradesBuilt();

			String upgradeMessage = UPGRADE_TEXT[ThreadLocalRandom.current().nextInt(UPGRADE_TEXT.length)];
			pause(1000);
			System.out.println(upgradeMessage);

		} else {
			System.out
					.println("\n" + AnsiColour.colourText(name, field.getBiome()) + " is " + bold("fully developed!"));
		}
	}

}
