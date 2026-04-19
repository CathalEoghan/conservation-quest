
package boardgame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import static boardgame.UIFormat.bold;
import static boardgame.UIFormat.pause;

/**
 * This class represents the ScenarioManager object
 */
public class ScenarioManager {

	// Constants to control percentages for scenario chance
	public static final int UNCOMMON_SCENARIO = 60; // below this threshold is common
	public static final int RARE_SCENARIO = 90; // above this threshold is rare

	// Initialise random for chance rolls
	private static Random random = new Random();

	/**
	 * Method to control percentage based scenario rolls, see constants for values
	 * 
	 * @param player
	 * @param area
	 * @param game
	 */
	public static void triggerScenario(Player player, Area area, Game game) {

		// For the bonus award at end of game
		player.incrementScenariosTriggered();

		// The system rolls a dice with a 100 sides...
		int rarityRoll = random.nextInt(100);

		// ... if dice number is below the UNCOMMON_SCENARIO, you get a random common
		// scenario
		if (rarityRoll < UNCOMMON_SCENARIO) {
			commonScenario(player, area, game);

			// ... if dice number is below the RARE_SCENARIO, you get a random uncommon
			// scenario
		} else if (rarityRoll < RARE_SCENARIO) {
			uncommonScenario(player, area, game);

			// ... otherwise, you get a rare scenario
		} else {
			rareScenario(player, area, game);
		}
	}

	/**
	 * 
	 * LIST OF COMMON SCENARIOS
	 * 
	 * @param player
	 * @param area
	 * @param game
	 */
	private static void commonScenario(Player player, Area area, Game game) {

		// Common scenarios for players who land on their own areas
		if (area.getOwner() == player) { // If the area is owned by the player...
			int choice = random.nextInt(10); // ... then the system rolls a dice out of 10 to determine the outcome

			switch (choice) {

			// Positive: gain points
			case 0 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(150, bold("[COMMON]") + " 🚌 A local school has a field trip at your centre.");
			}

			// Positive: roll again
			case 1 -> {
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(
						bold("[COMMON]") + " 👥 A team of volunteers in the area does a lot of work at your centre. "
								+ bold("Roll again!"));
				game.setExtraRoll(true);
			}

			// Positive: gain points
			case 2 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(150, bold("[COMMON]") + " 📢 A local business advertises your centre.");
			}
			// Positive: gain points
			case 3 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(150,
						bold("[COMMON]") + " 📺 Your centre's habitats feature in a local nature documentary.");
			}

			// Positive: gain points
			case 4 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(200,
						bold("[COMMON]") + " 📲 A post on your centre's Instagram page gets a lot of likes.");
			}

			// Negative: lose points
			case 5 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-150, bold("[COMMON]") + " 👋🏻 One of your best employees leaves the centre.");
			}

			// Negative: lose points
			case 6 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-200, bold("[COMMON]") + " 💨 An animal escapes from one of your habitats.");
			}

			// Negative: lose points
			case 7 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-150,
						bold("[COMMON]") + " 😑 A local blogger visiting your centre is not impressed.");
			}

			// Negative: lose points
			case 8 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-150, bold("[COMMON]")
						+ " 🐐 A stray goat breaks into your centre's pasture and eats lots of the grass.\nYour centre closes to fix the mess.");
			}

			// Negative: lose points
			case 9 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-150, bold("[COMMON]") + " 🤧 A lot of your staff have been off sick recently.");
			}
			}

			// Common scenarios for players who land on another player's area
		} else if (area.getOwner() != null) { // If the area is owned by another player...
			Player opponent = area.getOwner();
			int choice = random.nextInt(10); // ... then the system rolls a dice out of 10 to determine the outcome

			switch (choice) {

			// Positive: gain points, no payment
			case 0 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(100,
						bold("[COMMON]") + " 🎉 " + bold(opponent.getName().toUpperCase()
								+ "'s centre welcomes you in a big ceremony.\nYou " + bold("don't pay any points")
								+ " to " + bold(opponent.getName()) + " this turn.\n"));
			}

			// Positive: gain points, no payment
			case 1 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(150,

						bold("[COMMON]")
								+ " 📝 A journalist writes about your visit to this centre in a local newspaper."
								+ "\nYou " + bold("don't pay any points") + " to "
								+ bold(opponent.getName().toUpperCase()) + " this turn.\n");
			}

			// Positive: gain points, no payment
			case 2 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(150,

						bold("[COMMON]") + " ✍🏻 A local writer documents your visit and praises your knowledge.\nYou "
								+ bold("don't pay any points") + " to " + bold(opponent.getName().toUpperCase())
								+ " this turn.\n");
			}

			// Positive: no payment
			case 3 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[COMMON]") + " ⏱️ You don't stay for long at this centre.\nYou "
						+ bold("don't pay any points") + " to "

						+ bold(opponent.getName().toUpperCase()) + " this turn.\n");
			}

			// Positive: no payment
			case 4 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[COMMON]") + " 🎄 Your opponent's centre is closed for the holidays.\nYou "
						+ bold("don't pay any points") + " to " + bold(opponent.getName().toUpperCase())
						+ " this turn.\n");
			}

			// Negative: skip next turn
			case 5 -> {
				player.setSkipTurn(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[COMMON]") + " 🕓 You stay longer at your opponent's centre than usual. "
						+ bold("Skip your next turn") + ".");
			}

			// Negative: lose more points, still pay
			case 6 -> {
				int totalFee = area.getLandingFee() + 150;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out.println(bold("[COMMON]")
							+ " 📰 Local journalists write a bad report about your recent visit to this centre.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee,
						bold("[COMMON]")
								+ " 📰 Local journalists write a bad report about your recent visit to this centre."
								+ "\nYou pay the base fee plus an extra " + bold("150 Eco-Points") + " to "
								+ bold(opponent.getName().toUpperCase()) + ".");

				if (paid) {
					opponent.updateEcoPointsSilent(totalFee);
				}
			}

			// Negative: lose more points, still pay
			case 7 -> {
				int totalFee = area.getLandingFee() + 150;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out.println(
							bold("[COMMON]") + " 😒 You recognise one of your old employees working at this centre.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee,
						bold("[COMMON]") + " 😒 You recognise one of your old employees working at this centre."
								+ "\nYou pay the base fee plus an extra " + bold("150 Eco-Points") + " to "
								+ bold(opponent.getName().toUpperCase()) + ".");

				if (paid) {
					opponent.updateEcoPointsSilent(totalFee);
				}
			}

			// Negative: lose more points, still pay
			case 8 -> {
				int totalFee = area.getLandingFee() + 200;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out.println(bold("[COMMON]") + " 💝 " + bold(opponent.getName().toUpperCase())
							+ "'s centre is struggling and you offer a private donation.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee,
						bold("[COMMON]") + " 💝 " + bold(opponent.getName().toUpperCase())
								+ "'s centre is struggling and you offer a private donation.\n"
								+ "You pay the base fee plus an extra " + bold("200 Eco-Points") + ".");

				if (paid) {
					opponent.updateEcoPointsSilent(totalFee);
				}
			}

			// Negative: lose more points, still pay
			case 9 -> {
				int totalFee = area.getLandingFee() + 150;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out
							.println(bold("[COMMON]") + " 📰 A local newspaper writes about how impressed you were by "
									+ opponent.getName().toUpperCase() + "'s centre.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee,
						bold("[COMMON]") + " 📰 A local newspaper writes about how impressed you were by "
								+ opponent.getName().toUpperCase()
								+ "'s centre. It makes your organisation look weaker in comparison.\n"
								+ "You pay the base fee plus an extra " + bold("150 Eco-Points") + ".");

				if (paid) {
					opponent.updateEcoPointsSilent(totalFee);
				}
			}
			}

			// Common scenarios for players who land on areas that are not owned
		} else {
			int choice = random.nextInt(10); // The system rolls a dice out of 10 to determine the outcome

			switch (choice) {

			// Positive: gain points
			case 0 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(150,
						bold("[COMMON]") + " 🌟 You are awarded a local grant towards a new centre here.");
			}

			// Positive: build centre discount
			case 1 -> {
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[COMMON]")
						+ " 🏷️ The local community supports your mission.\nYou can build a centre here at "
						+ bold("half price") + "!");
				area.setPriceModifier(0.5);
			}

			// Positive: gain points
			case 2 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(100,
						bold("[COMMON]") + " 🫶 A small charity working here pays some money towards your new centre.");
			}

			// Positive: gain points from other player
			case 3 -> {
				List<Player> opponents = new ArrayList<>(game.getPlayers());
				opponents.remove(player);
				Player randomOpponent = opponents.get(random.nextInt(opponents.size()));
				SoundManager.playSoundEffect("woo.wav");
				int donated = randomOpponent.takeEcoPointsUpTo(100);
				player.updateEcoPoints(donated, bold("[COMMON] 🤗 ") + bold(randomOpponent.getName().toUpperCase())
						+ " donates money to your project here.");
			}

			// Positive: build centre to gain points
			case 4 -> {
				area.setPurchaseBonus(true);
				SoundManager.playSoundEffect("woo.wav");
				System.out
						.println(bold("[COMMON]") + " 📻 Your presence here is being watched by a local radio station."
								+ "\nIf you build a centre here, you will gain " + bold("150 Eco-Points") + ".");
			}

			// Negative: centre price increase
			case 5 -> {
				area.setPriceSurcharge(150);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[COMMON]") + " 📈 The cost of building a centre here suddenly spikes."
						+ "\nYou must pay an additional " + bold("150 Eco-Points")
						+ " to build a centre here for this turn.");
			}

			// Negative: all players lose points
			case 6 -> {
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(
						bold("[COMMON]") + " 📉 Economic recession: global funding drops for all conservation groups.\n"
								+ "All players lose " + bold("100 Eco-Points") + ".");
				for (Player p : game.getPlayers()) {
					p.updateEcoPointsSilent(-100);
				}
			}

			// Negative: centre price increase, forced payment
			case 7 -> {
				area.setPriceSurcharge(50);
				area.setForcedPurchase(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(
						bold("[COMMON]") + " 👨‍⚖ You buy this site through an auction, but it ends up being " + "50 "
								+ bold("Eco-Points") + " more expensive.\n" + bold("You must buy this site") + ".");
			}

			// Negative: forced payment
			case 8 -> {
				area.setForcedPurchase(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(
						bold("[COMMON]") + bold(" 💵 You must buy this site") + " after winning it at an auction.");
			}

			// Negative: missed build centre opportunity
			case 9 -> {
				player.setSkipPurchase(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[COMMON]") + " 😞 You miss out on buying this site at an auction.\nYou "
						+ bold("must move on") + ".");
			}
			}
		}
	}

	/**
	 * 
	 * LIST OF UNCOMMON SCENARIOS
	 * 
	 * @param player
	 * @param area
	 * @param game
	 */
	private static void uncommonScenario(Player player, Area area, Game game) {

		// Uncommon scenarios for players who land on their own areas
		if (area.getOwner() == player) { // If the area is owned by the player...
			int choice = random.nextInt(6); // ... then the system rolls a dice out of 6 to determine the outcome

			switch (choice) {

			// Positive: upgrade discount
			case 0 -> {
				area.setPriceModifier(0.5);
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[UNCOMMON]") + " 🤩 A rich celebrity donates money to your centre.\n"
						+ "Upgrade this centre at " + bold("half price") + "!");
			}

			// Positive: all players gain points
			case 1 -> {
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(
						bold("[UNCOMMON]") + " 🚨 All players are called to an emergency climate change summit.\n"
								+ "Everyone gains " + bold("200 Eco-Points") + ".");
				for (Player p : game.getPlayers()) {
					p.updateEcoPointsSilent(200);
				}
			}

			// Positive: gain points
			case 2 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(300,
						bold("[UNCOMMON]") + " 💻 A famous blogger writes a great review of your centre.");
			}

			// Negative: lose points
			case 3 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-250, bold("[UNCOMMON]") + " 🔥 A fire breaks out at your centre.");
			}

			// Negative: lose points
			case 4 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-300, bold("[UNCOMMON]")
						+ " 🗣️ A celebrity rants about your centre on TikTok, and the clip goes viral.");
			}

			// Negative: lose points
			case 5 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-200,
						bold("[UNCOMMON]") + " 🛠️ Your centre's repairs are taking longer than expected. " + "\nLose "
								+ bold("200 Eco-Points") + ", and you " + bold("cannot upgrade")
								+ " your centre this turn.");
				player.setSkipUpgrade(true); // skips upgrade
			}
			}

			// Uncommon scenarios for players who land on another player's area
		} else if (area.getOwner() != null) { // If the area is owned by another player...
			Player opponent = area.getOwner();
			int choice = random.nextInt(6); // ... then the system rolls a dice out of 6 to determine the outcome

			switch (choice) {

			// Positive: pay nothing, roll again
			case 0 -> {
				player.setCancelLandingFee(true); // player does not have to pay this turn
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[UNCOMMON]") + " 🗓️ You are on a tight schedule.\nPay " + bold("no points")
						+ " this turn and " + bold("roll again") + "!\n");
				game.setExtraRoll(true); // player gains an extra roll
			}

			// Positive: both players gain points
			case 1 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(200, bold("[UNCOMMON]") + " 🗫 A big summit gives a boost to both you and "
						+ bold(opponent.getName()).toUpperCase() + ".\nYou both gain points!");
				opponent.updateEcoPointsSilent(200);
			}

			// Positive: pay nothing, gain points
			case 2 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(100,
						bold("[UNCOMMON]") + " 💡 You offer ways to improve " + bold(opponent.getName().toUpperCase())
								+ "'s centre.\nPay " + bold("no points") + " this turn.\n");
			}

			// Negative: Pay more
			case 3 -> {
				int totalFee = area.getLandingFee() + 250;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out.println(
							bold("[UNCOMMON]") + " ⏳ You stay longer at your opponent's centre than expected.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee,
						bold("[UNCOMMON]") + " ⏳ You stay longer at your opponent's centre than expected.\nYou pay "
								+ bold(opponent.getName().toUpperCase()) + " the base fee plus an extra "
								+ bold("250 Eco-Points") + ".");

				if (paid) {
					opponent.updateEcoPointsSilent(totalFee);
				}
			}

			// Negative: skip next turn, still pay
			case 4 -> {
				player.setSkipTurn(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[UNCOMMON]") + " 📩 " + bold(opponent.getName().toUpperCase())
						+ " invites you to stay at their centre for a few more days.\nYou "
						+ bold("skip your next turn") + ".");
			}

			// Negative: lose more points, still pay
			case 5 -> {
				int totalFee = area.getLandingFee() + 250;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out.println(bold("[UNCOMMON]") + " 📺 Your visit to "
							+ bold(opponent.getName().toUpperCase())
							+ "'s centre is shown in a famous documentary, making your organisation look worse in comparison.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee, bold("[UNCOMMON]") + " 📺 Your visit to "
						+ bold(opponent.getName().toUpperCase())
						+ "'s centre is shown in a famous documentary, making your organisation look worse in comparison.\n"
						+ "You pay the base fee plus an extra " + bold("250 Eco-Points") + " to "
						+ opponent.getName().toUpperCase() + ".");

				if (paid) {
					opponent.updateEcoPointsSilent(totalFee);
				}
			}

			}
		}

		// Uncommon scenarios for players who land on areas that are not owned
		else {
			int choice = random.nextInt(6); // The system rolls a dice out of 6 to determine the next outcome

			switch (choice) {

			// Positive: free centre
			case 0 -> {
				area.setPriceModifier(0.0);
				area.setForcedPurchase(true);
				SoundManager.playSoundEffect("woo.wav");

				System.out.println(bold("[UNCOMMON]") + " 🤝 A conservation charity partners with your centre."
						+ "\nThey fund the project, allowing you to claim this site " + bold("for free") + "!");
			}

			// Positive: gain points
			case 1 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(300, bold("[UNCOMMON]") + " 💰 A big fundraiser goes really well!");
			}

			// Positive: gain points from every player
			case 2 -> {
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[UNCOMMON]") + " 💸 You start accepting donations.\nGain "
						+ bold("50 Eco-Points") + " from every other player towards a future centre here.");
				for (Player p : game.getPlayers()) {
					if (p != player) {
						int donated = p.takeEcoPointsUpTo(50);
						pause(500);
						player.updateEcoPoints(donated, bold(p.getName().toUpperCase()) + " donates " + bold(donated)
								+ " Eco-Points to your project.");
					}
				}
			}

			// Negative: lose points, lose opportunity to buy centre
			case 3 -> {
				player.setSkipPurchase(true);
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-50,
						bold("[UNCOMMON]") + " 🫣 You miss out on an opportunity to buy this site, and your failure "
								+ "is caught in a local newspaper.\nYou lose " + bold("50 Eco-Points") + " and "
								+ bold("must move on") + ".");
			}

			// Negative: lose more points, forced payment
			case 4 -> {
				area.setPriceSurcharge(150);
				area.setForcedPurchase(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[UNCOMMON]") + " 💵 You overspend in an auction for this site.\n"
						+ "You must pay an extra " + bold("150 Eco-Points") + ". You " + bold("must buy this site")
						+ ".");
			}

			// Negative: centre price increase
			case 5 -> {
				area.setPriceModifier(2.0);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[UNCOMMON]") + " 🏚️ This site is in very bad shape.\n"
						+ "The price of building a centre here is " + bold("double")
						+ " its usual cost for this turn.");
			}
			}
		}
	}

	/**
	 * 
	 * LIST OF RARE SCENARIOS
	 * 
	 * @param player
	 * @param area
	 * @param game
	 */
	private static void rareScenario(Player player, Area area, Game game) {

		// Rare scenarios for players who land on their own area
		if (area.getOwner() == player) { // If the area is owned by the player...
			int choice = random.nextInt(4); // ... then the system rolls a dice out of 4 to determine the outcome

			switch (choice) {

			// Positive: gain points, extra roll
			case 0 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(600, bold("[RARE]") + " 🏆 Your organisation wins a very famous, global award!\n"
						+ "Gain " + bold("600 Eco-Points") + " and " + bold("roll again") + "!");
				game.setExtraRoll(true);
			}

			// Positive: gain points, free upgrade
			case 1 -> {
				area.developFree(player);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(400, bold("[RARE]") + " 📺 Netflix releases a documentary about your centre!\n"
						+ "Gain " + bold("400 Eco-Points") + ", and this centre is " + bold("upgraded for free") + ".");
			}

			// Negative: lose your centre, opponent gains it
			case 2 -> {
				List<Player> opponents = new ArrayList<>(game.getPlayers());
				opponents.remove(player);

				Player randomOpponent = opponents.get(random.nextInt(opponents.size()));

				player.removeArea(area);
				area.setOwner(randomOpponent);

				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[RARE]") + " ⛔ Your centre closes due to lack of funding!\nIt's "
						+ bold("auctioned off") + " to " + bold(randomOpponent.getName().toUpperCase()) + "!");
			}

			// Negative: lose points
			case 3 -> {
				SoundManager.playSoundEffect("aww.wav");
				player.updateEcoPoints(-400,
						bold("[RARE]") + " 📰 A global newspaper writes a terrible review of your centre.");
			}
			}
		}

		// Rare scenarios for players who land on another player's area
		else if (area.getOwner() != null) { // If the area is owned by another player...
			Player opponent = area.getOwner();
			int choice = random.nextInt(4); // ... then the system rolls a dice out of 4 to determine the outcome

			switch (choice) {

			// Positive: gain points from player, pay nothing
			case 0 -> {
				SoundManager.playSoundEffect("woo.wav");

				int payment = 250;

				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);

				if (opponent.getEcoPoints() < payment) {
					pause(1000);
					System.out.println(bold("[RARE]") + " 📲 You share your research with "
							+ bold(opponent.getName().toUpperCase()) + " and a famous Instagram page writes about it.");
					pause(1000);
					System.out.println(bold(opponent.getName().toUpperCase()) + " cannot afford to pay you "
							+ bold(payment) + " Eco-Points.");
					break;
				}

				boolean paid = opponent.updateEcoPoints(-payment, bold("[RARE]") + " 📲 You share your research with "
						+ bold(opponent.getName().toUpperCase()) + " and a famous Instagram page writes about it.\n"
						+ bold(opponent.getName().toUpperCase()) + " pays you " + bold(payment) + " Eco-Points.");

				if (paid) {
					player.updateEcoPointsSilent(payment);
				}
			}

			// Positive: both players gain points, pay nothing
			case 1 -> {
				player.setCancelLandingFee(true);
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(300, bold("[RARE]") + " 🎥 You visit " + opponent.getName().toUpperCase()
						+ "'s centre as part of a famous documentary.\nYou gain " + bold("300 Eco-Points") + ", and "
						+ opponent.getName() + " gains " + bold("150 Eco-Points") + " for the coverage.");
				opponent.updateEcoPointsSilent(150);
			}

			// Negative: pay for opponent's upgrade
			case 2 -> {
				int cost = area.getDevelopmentCost();
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < cost) {
					pause(1000);
					System.out.println(bold("[RARE]") + " 💬 " + bold(opponent.getName().toUpperCase())
							+ " asks for a donation to develop their centre.");
					pause(1000);
					System.out.println("You cannot afford the donation of " + bold(cost) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-cost,
						bold("[RARE]") + " 💬 " + bold(opponent.getName().toUpperCase())
								+ " asks for a donation to develop their centre.\nYou donate " + bold(cost)
								+ " Eco-Points to support their upgrade.");

				if (paid) {
					area.developFree(opponent);
				}
			}

			// Negative: pay more points, skip next turn
			case 3 -> {
				int totalFee = area.getLandingFee() + 300;
				player.setCancelLandingFee(true);
				player.setSilentCancelLandingFee(true);
				SoundManager.playSoundEffect("aww.wav");

				if (player.getEcoPoints() < totalFee) {
					pause(1000);
					System.out.println(bold("[RARE]") + " 📆 You stay for an extremely long time at "
							+ bold(opponent.getName().toUpperCase()) + "'s centre.");
					pause(1000);
					System.out.println("You cannot afford the full charge of " + bold(totalFee) + " Eco-Points.");
					break;
				}

				boolean paid = player.updateEcoPoints(-totalFee,
						bold("[RARE]") + " 📆 You stay for an extremely long time at "
								+ bold(opponent.getName().toUpperCase())
								+ "'s centre.\nYou pay the base fee plus an extra " + bold("300 Eco-Points") + " and you"
								+ bold("skip your next turn") + ".");

				if (paid) {
					player.setSkipTurn(true);
					opponent.updateEcoPointsSilent(totalFee);
				}
			}
			}
		}

		// Rare scenarios for players who land on areas that are not owned
		else {
			int choice = random.nextInt(4); // The system rolls a dice out of 4 to determine the outcome

			switch (choice) {

			// Positive: gain centre and one upgrade for free
			case 0 -> {
				area.setOwner(player);
				SoundManager.playSoundEffect("woo.wav");
				System.out.println(bold("[RARE]") + " 💎 A billionaire offers to " + bold("buy") + " and "
						+ bold("upgrade") + " your centre " + bold("for free")
						+ "!\nYou receive the centre with one upgrade, free of charge!");
				area.developFree(player);
			}

			// Positive: gain points, roll again
			case 1 -> {
				SoundManager.playSoundEffect("woo.wav");
				player.updateEcoPoints(300, bold("[RARE]") + " ✨ Your organisation is extremely popular in this region!"
						+ "\nYou gain points" + " towards construction and can " + bold("roll again") + ".");
				game.setExtraRoll(true);
			}

			// Negative: build centre price increase
			case 2 -> {
				area.setPriceModifier(3.0);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(bold("[RARE]") + " 😵‍💫 This site is a complete disaster.\n"
						+ "The price of building a centre here is " + bold("triple")
						+ " its usual cost for this turn.");
			}

			// Negative: build centre price increase, forced payment
			case 3 -> {
				area.setPriceSurcharge(250);
				area.setForcedPurchase(true);
				SoundManager.playSoundEffect("aww.wav");
				System.out.println(
						bold("[RARE]") + " 😖 You buy this site at an auction, not realising local regulations\nmake "
								+ "building a centre even more expensive than usual." + "\nYou must pay an extra "
								+ bold("250 Eco-Points") + ". You " + bold("must buy this site") + ".");
			}
			}
		}
	}

}
