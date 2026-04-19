/**
 * 
 */
package boardgame;

import java.util.ArrayList;
import static boardgame.UIFormat.bold;
import static boardgame.UIFormat.pause;
import static boardgame.UIFormat.printRainbowHeader;
import static boardgame.UIFormat.printDivider;
import static boardgame.UIFormat.prompt;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * This class represents the core Game object
 */
public class Game {

	private Board board;
	private List<Player> players;
	private Dice dice;
	private Scanner scanner = new Scanner(System.in);
	private boolean gameRunning = true;
	private ColourBiome currentColour;
	private boolean extraRoll;
	private int currentRound = 1;

	// Game settings
	private boolean scenariosEnabled = true;
	private boolean muteMusic = false;
	private boolean muteSoundEffects = false;
	private GameLength gameLength = GameLength.MEDIUM;

	private enum GameLength {
		SHORT, MEDIUM, LONG
	}

	// Enforces how long the player's name can be
	private static final int MIN_NAME_LENGTH = 2;
	private static final int MAX_NAME_LENGTH = 12;

	// Flavour text
	private static final String[] TURN_MESSAGES = { "You're up, ", "Time for ", "Here's ", "Go for it, ",
			"Who's that? It's ", "The stage is yours, ", "Your turn, ", "Give it up for ",
			"It's our conservation hero, ", "Look who it is! It's ", "The plants and animals need you, ", "Yay! It's ",
			"Step up to the plate, ", "It's your time to shine, ", "Let's go, ", "Here to save the day, it's ", };

	private Random random = new Random();
	
	/**
	 * Main entry point for the application
	 * @param args
	 */
	public static void main(String[] args) {
	    SoundManager.startBackgroundMusic();
	    new BoardWindow();
	    Game game = new Game();
	    game.showMenu();
	}

	/**
	 * Constructor assigns board, dice and the player list
	 */
	public Game() {
		SpeciesManager.loadData();
		board = new Board();
		dice = new Dice();
		players = new ArrayList<Player>();
	}

	/**
	 * Displays the main menu
	 */
	public void showMenu() {

		while (true) {

			printRainbowHeader("CONSERVATION QUEST");
			System.out.println();
			pause(500);

			System.out.println("1. 🚀 Start Game");
			pause(200);
			System.out.println("2. 📒 Show Journal");
			pause(200);
			System.out.println("3. 🤓 Show Rules");
			pause(200);
			System.out.println("4. ⚙️ Settings");
			pause(200);
			System.out.println("0. 🚪 Quit");

			pause(200);
			prompt("Enter number here: ");

			String choice = scanner.nextLine();

			switch (choice) {

			case "1":
				SoundManager.playSoundEffect("rocket.wav");
				resetGameState();
				setupPlayers();
				gameRunning = true; // important if a previous game has ended
				startGame();
				break;

			case "2":
				SoundManager.playSoundEffect("book.wav");
				showJournal();
				break;

			case "3":
				SoundManager.playSoundEffect("monkey.wav");
				showRules();
				System.out.println();
				break;

			case "4":
				SoundManager.playSoundEffect("gears.wav");
				System.out.println();
				showSettings();
				break;

			case "0":
				SoundManager.playSoundEffect("door.wav");
				pause(1000);
				System.out.println();
				printRainbowHeader("THANK YOU FOR PLAYING!");
				System.exit(0);
				return;

			default:
				pause(250);
				System.out.println();
				System.out.println("‼️ Invalid option. Please try again.\n");
			}
		}
	}

	/**
	 * Resets the game state, for new games
	 */
	private void resetGameState() {
	    board = new Board();
	    players.clear();
	    dice = new Dice();
	    currentRound = 1;
	    extraRoll = false;
	    currentColour = null;
	    gameRunning = true;
	}
	
	/**
	 * Max rounds per game
	 * 
	 * @return maximum amount of rounds per game
	 */
	private int getMaxRounds() {
		return switch (gameLength) {
		case SHORT -> 5;
		case MEDIUM -> 15;
		case LONG -> 25;
		};
	}

	/**
	 * Getter for the game length label
	 * 
	 * @return the game length label
	 */
	private String getGameLengthLabel() {
		return switch (gameLength) {
		case SHORT -> "🐆 Fast (" + bold("5 Turns") + ")";
		case MEDIUM -> "🐕 Normal (" + bold("15 Turns") + ")";
		case LONG -> "🐢 Slow (" + bold("25 Turns") + ")";
		};
	}

	/**
	 * Shows the settings menu
	 */
	private void showSettings() {

		while (true) {

			pause(500);
			printRainbowHeader("SETTINGS");
			System.out.println();

			pause(200);
			System.out.println("(e) 🎲 Enable Scenarios: " + (scenariosEnabled ? "Yes" : "No"));
			pause(200);
			System.out.println("(l) 📏 Game Length: " + getGameLengthLabel());
			pause(200);
			System.out.println("(m) 🎵 Mute Music: " + (muteMusic ? "Yes" : "No"));
			pause(200);
			System.out.println("(s) 🦁 Mute Sound Effects: " + (muteSoundEffects ? "Yes" : "No"));
			pause(200);
			System.out.println("(a) 📖 Accessibility Guidance");
			pause(200);
			System.out.println("(r) 🚪 Return");

			System.out.println();
			prompt("Enter letter here: ");

			String choice = scanner.nextLine();

			switch (choice) {

			case "e":
				SoundManager.playSoundEffect("dice.wav");
				scenariosEnabled = !scenariosEnabled;
				System.out.println(scenariosEnabled ? "🎲 Scenarios enabled.\n" : "🎲 Scenarios disabled.\n");
				break;

			case "l":
				cycleGameLength();
				break;

			case "m":
				muteMusic = !muteMusic;

				if (muteMusic) {
					SoundManager.stopBackgroundMusic();
					System.out.println("🎵 Music muted.\n");
				} else {
					SoundManager.startBackgroundMusic();
					System.out.println("🎵 Music enabled.\n");
				}
				break;

			case "s":
				muteSoundEffects = !muteSoundEffects;

				SoundManager.setMuteSoundEffects(muteSoundEffects);

				if (muteSoundEffects) {
					System.out.println("🦁 Sound effects muted.\n");
				} else {
					SoundManager.playSoundEffect("roar.wav");
					System.out.println("🦁 Sound effects enabled.\n");
				}
				break;

			case "a":
				SoundManager.playSoundEffect("book.wav");
				showAccessibilityMenu();
				break;

			case "r":
				SoundManager.playSoundEffect("door.wav");
				System.out.println();
				return;

			default:
				pause(200);
				System.out.println("\n‼️ Invalid letter. Please enter " + bold("e") + "," + bold(" l") + ","
						+ bold(" m") + "," + bold(" s") + "," + bold(" a") + " or " + bold("r") + ".");
				System.out.println();
			}
		}
	}

	/**
	 * Shows a small conservation-themed fact when a player passes start
	 */
	private void showConservationFact() {
		System.out.println();
		pause(1000);
		System.out.println(bold("🤔 " + bold("Did You Know") + "?"));
		pause(800);

		String fact = StartFacts.getRandomFact();
		UIFormat.printFactBySentence(fact);
		pause(2000);

	}

	/**
	 * Method to cycle the game length in settings
	 */
	private void cycleGameLength() {

		switch (gameLength) {
		case SHORT -> gameLength = GameLength.MEDIUM;
		case MEDIUM -> gameLength = GameLength.LONG;
		case LONG -> gameLength = GameLength.SHORT;
		}

		System.out.println("📏 Game length set to " + getGameLengthLabel() + ".");
		System.out.println();

		switch (gameLength) {
		case SHORT -> SoundManager.playSoundEffect("cheetah.wav");
		case MEDIUM -> SoundManager.playSoundEffect("dog.wav");
		case LONG -> SoundManager.playSoundEffect("turtle.wav");
		}
	}

	/**
	 * Displays the accessibility menu to screen
	 */
	private void showAccessibilityMenu() {

		System.out.println();
		pause(250);
		printRainbowHeader("ACCESSIBILITY GUIDE");
		System.out.println();
		pause(250);
		System.out.println("1. How to activate read aloud");
		pause(250);
		System.out.println("2. How to increase console font size");
		pause(200);
		prompt("Enter number here: ");

		String choice = scanner.nextLine();
		System.out.println();

		switch (choice) {

		case "1":
			showReadAloudInstructions();
			break;

		case "2":
			showFontInstructions();
			break;

		default:
			System.out.println("‼️ Invalid option. Please try again.");
			showAccessibilityMenu();
		}
	}

	/**
	 * Displays the 'read aloud' instructions to screen
	 */
	private void showReadAloudInstructions() {

		pause(500);
		System.out.println("=== How to Activate Read Aloud on Your Computer ===\n");

		pause(100);
		System.out.println(bold("Windows 10 / 11 (Narrator)") + ":");
		pause(100);
		System.out.println("- Press Windows + Ctrl + Enter to turn Narrator on.");
		pause(100);
		System.out.println("- Or go to Settings → Accessibility → Narrator.");
		pause(100);
		System.out.println("- Click the console window, then use Narrator key + Up/Down Arrow to read lines.");
		pause(100);
		System.out.println();

		pause(100);
		System.out.println(bold("macOS (VoiceOver)") + ":");
		pause(100);
		System.out.println("- Press Command + F5 to turn VoiceOver on.");
		pause(100);
		System.out.println("- Or go to System Settings → Accessibility → VoiceOver.");
		pause(100);
		System.out.println("- Use VO + A to read all text (VO = Control + Option).");
		pause(100);
		System.out.println();

		pause(100);
		System.out.println(bold("Linux (Orca)") + ":");
		pause(100);
		System.out.println("- Press Super + Alt + S to turn Orca on.");
		pause(100);
		System.out.println("- Or go to Settings → Accessibility → Screen Reader.");
		pause(100);
		System.out.println("- Use Orca + Up/Down Arrow to read lines.");
		pause(100);
		System.out.println();

	}

	/**
	 * Displays instructions on changing the game's font in Eclipse
	 */
	private void showFontInstructions() {

		pause(500);
		System.out.println("=== How to Change Eclipse Font Size ===");
		pause(200);
		System.out.println("\nClick on 'Window' or 'Eclipse' -> \nPreferences -> \nGeneral -> \nAppearance -> "
				+ "\nColours and Fonts -> \nScroll to Debug -> \nConsole Font -> \nChange -> \nSelect a suitable size -> \nApply and close.\n");

	}

	/**
	 * Displays the journal menu to screen
	 */
	private void showJournal() {
		while (true) {
			System.out.println();
			pause(500);
			printRainbowHeader("CONSERVATION JOURNAL");
			pause(500);
			System.out.println("\nWelcome to the " + bold("Conservation Journal") + "!\n");
			pause(500);
			System.out.println("=== Please select an option below.");
			pause(200);
			System.out.println("(s) 🔎 Search for " + bold("Species"));
			pause(200);
			System.out.println("(a) 🐾 Filter by " + bold("Animals"));
			pause(200);
			System.out.println("(p) 🌱 Filter by " + bold("Plants"));
			pause(200);
			System.out.println("(d) 📖 Display All");
			pause(200);
			System.out.println("(r) 🚪 Return to Menu");
			pause(200);
			prompt("Enter letter here: ");

			String choice = scanner.nextLine().trim().toLowerCase();

			if (SpeciesManager.speciesRegistry.isEmpty()) {
				System.out.println("Error. No data found.");
				return;
			}

			switch (choice) {

			case "d" -> {
				SoundManager.playSoundEffect("tiger.wav");
				displaySpeciesList(SpeciesManager.speciesRegistry, 1, 0);
				waitForContinue();
			}

			case "s" -> {

				String searchTerm;

				while (true) {
					pause(500);
					System.out.println();
					System.out.println("🤔 What's the species called?");
					pause(200);
					prompt("Enter name here: ");

					searchTerm = scanner.nextLine().trim().toLowerCase();

					if (searchTerm.length() < 3) {
						System.out.println("\n‼️ Please enter at least " + bold("3") + " letters to search.");
						pause(500);
						continue;
					}

					break;
				}

				List<Species> matches = new ArrayList<>();

				for (Species sp : SpeciesManager.speciesRegistry) {
					if (sp.getCommonName().toLowerCase().startsWith(searchTerm)
							|| sp.getLatinName().toLowerCase().startsWith(searchTerm)) {
						matches.add(sp);
					}
				}

				if (matches.isEmpty()) { // no match
					pause(500);
					System.out.println("\n🕵 Searching for species...");
					pause(2000);
					SoundManager.playSoundEffect("aww.wav");
					System.out.println("\n❌ No matching species found!");
					pause(800);

				} else { // match
					pause(500);
					System.out.println("\n🕵 Searching for species...");
					pause(2000);
					SoundManager.playSoundEffect("ding.wav");
					System.out.println("\n✅ Species found!");
					pause(1000);
					displaySpeciesList(matches, 0, 0);
					waitForContinue();
				}
			}

			case "a" -> {
				SoundManager.playSoundEffect("penguin.wav");
				List<Species> animals = new ArrayList<>();
				for (Species sp : SpeciesManager.speciesRegistry) {
					if (sp.getCategory().equalsIgnoreCase("Animal")) {
						animals.add(sp);
					}
				}

				if (animals.isEmpty()) {
					System.out.println("No animals found.");
				} else {
					displaySpeciesList(animals, 0, 0);
					waitForContinue();
				}
			}

			case "p" -> {
				SoundManager.playSoundEffect("birds.wav");
				List<Species> plants = new ArrayList<>();
				for (Species sp : SpeciesManager.speciesRegistry) {
					if (sp.getCategory().equalsIgnoreCase("Plant")) {
						plants.add(sp);
					}
				}

				if (plants.isEmpty()) {
					System.out.println("No plants found.");
				} else {
					displaySpeciesList(plants, 0, 0);
					waitForContinue();
				}
			}

			case "r" -> {
				System.out.println();
				SoundManager.playSoundEffect("door.wav");
				return;
			}

			default -> {
				pause(200);
				System.out.println();
				System.out.println("‼️ Invalid letter. Please enter " + bold("s") + "," + bold(" a") + "," + bold(" p")
						+ "," + bold(" d") + ", or " + bold("r") + ".");
			}
			}
		}
	}

	/**
	 * Displays the rules to screen, opens separate window
	 */
	private void showRules() {

		JFrame frame = new JFrame("Conservation Quest – Rules");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setAlwaysOnTop(true);

		URL imgUrl = getClass().getResource("/images/rules.png");
		if (imgUrl == null) {
			System.out.println("Could not find /images/rules.png");
			return;
		}

		ImageIcon icon = new ImageIcon(imgUrl);
		Image image = icon.getImage();

		int imgW = image.getWidth(null);
		int imgH = image.getHeight(null);

		// Same width as board window
		int baseWidth = 600;
		int baseHeight = (int) ((double) imgH / imgW * baseWidth);

		ImageAccessibility panel = new ImageAccessibility(image);
		frame.add(panel);

		// IMPORTANT: size the *content area*, not the frame
		frame.getContentPane().setPreferredSize(new Dimension(baseWidth, baseHeight));
		frame.pack();

		// Position to the right of the board window
		frame.setLocation(baseWidth + 10, 0);

		// Close window when Enter is pressed
		frame.getRootPane().registerKeyboardAction(e -> frame.dispose(), KeyStroke.getKeyStroke("ENTER"),
				JComponent.WHEN_IN_FOCUSED_WINDOW);

		frame.setVisible(true);
	}

	/**
	 * Creates players and ensures names are unique
	 */
	private void setupPlayers() {

		players.clear(); // reset players if game restarted
		Role.resetRoles();

		pause(250);
		int numPlayers = getValidNumber("\n=== How many " + bold("players") + "? (2-4)\n> Enter number here: ", 2, 4);

		for (int i = 0; i < numPlayers; i++) {

			String name;

			while (true) {

				pause(250);
				System.out.print("\n=== What's " + bold("Player " + (i + 1)) + " called?\n");
				pause(250);
				prompt("Enter name here: ");

				name = scanner.nextLine().trim();

				if (name.isEmpty()) {
					pause(250);
					System.out.println("‼️ Name cannot be empty.");
					continue;
				}

				if (name.length() < MIN_NAME_LENGTH) {
					pause(250);
					System.out.println("\n‼️ Name must be at least " + bold(MIN_NAME_LENGTH) + " characters long.");
					continue;
				}

				if (name.length() > MAX_NAME_LENGTH) {
					pause(250);
					System.out.println("\n‼️ Name must be no more than " + bold(MAX_NAME_LENGTH) + " characters long.");
					continue;
				}

				if (!isNameUnique(name)) {
					pause(250);
					System.out.println("\n‼️ Name already taken. Choose another.");
					continue;
				}

				break;

			}

			Role role = Role.getRandomRole();
			Player player = new Player(name, role);

			players.add(player);

			pause(500);
			SoundManager.playSoundEffect("hi.wav");
			System.out.println("👋 Hello, " + bold(name) + "!");
			pause(1000);
			System.out.println("✨ You are a " + bold(role) + ".");
			pause(1000);
			System.out.println("💼 " + role.getDescription());
			pause(500);
		}
	}

	/**
	 * Prevents invalid number input crashing the game
	 */
	private int getValidNumber(String message, int min, int max) {

		while (true) {

			System.out.print(message);
			String input = scanner.nextLine();

			try {

				int number = Integer.parseInt(input);

				if (number >= min && number <= max) {
					return number;
				}

				pause(250);
				System.out.println();
				System.out.println("‼️ Enter a number between " + bold(min) + " and " + bold(max) + ".");

			} catch (NumberFormatException e) {

				pause(250);
				System.out.println();
				System.out.println("‼️ Invalid number. Please try again.");
			}
		}
	}

	/**
	 * Checks if a player name has already been used
	 */
	private boolean isNameUnique(String name) {

		for (Player player : players) {

			if (player.getName().equalsIgnoreCase(name)) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Adds a player to the game
	 */
	public void addPlayer(Player player) {
		players.add(player);
	}

	/**
	 * Main game loop
	 */
	public void startGame() {
		gameRunning = true;
		currentRound = 1;
		System.out.println();
		printRainbowHeader("STARTING GAME...");

		// intro text
		pause(2000);
		System.out.println("\n🌍 The world is in danger! Animals and plants everywhere need saving!");
		pause(1500);
		System.out.println("💪 Go forth, conservationists! Build your " + bold("conservation centres") + "!");
		pause(1500);
		System.out.println(
				"✨ And don't forget to document all the " + bold("magical species") + " you meet on your journey.");
		pause(1500);
		SoundManager.playSoundEffect("ding.wav");
		System.out.println("🎁 All players receive their " + bold("start bonus") + "!");

		for (Player player : players) {
			player.updateEcoPointsSilent(200); // start square points
		}

		pause(1500);
		System.out.println();

		while (gameRunning) {
			for (Player player : players) {

				if (!gameRunning) {
					break;
				}

				if (player.isSkipTurn()) {
					pause(1000);
					System.out.println("⏩ " + bold(player.getName().toUpperCase()) + " must skip this turn.");
					player.setSkipTurn(false);

					if (gameRunning) {
						waitForContinue();
						System.out.println();
					}

					continue;
				}

				pause(1000);
				printRainbowHeader(player.getName().toUpperCase() + "'S TURN");
				pause(250);
				UIFormat.printTurnCounter(currentRound, getMaxRounds());
				UIFormat.printThinDivider();
				System.out.println();

				String message = TURN_MESSAGES[random.nextInt(TURN_MESSAGES.length)];
				System.out.println("=== " + message + bold(player.getName().toUpperCase()) + "!");
				playTurn(player);

				if (gameRunning) {
					waitForContinue();
					System.out.println();
				}
			}

			// Round finished
			if (!gameRunning) {
				return;
			}

			currentRound++;

			if (currentRound > getMaxRounds()) {
				pause(1000);
				printRainbowHeader("TURN LIMIT REACHED!");
				System.out.println();
				pause(1000);
				showFinalRankings();
				showPostGameMenu();
				gameRunning = false;
			}

		}
	}

	/**
	 * Shows post-game menu
	 */
	private void showPostGameMenu() {

		while (true) {
			System.out.println();
			printRainbowHeader("POST-GAME MENU");
			System.out.println();

			System.out.println("1. 📊 Show Stats");
			pause(200);
			System.out.println("2. 📜 View Passports");
			pause(200);
			System.out.println("0. 🚪 Return to Menu");
			pause(200);
			prompt("Enter number here: ");

			String choice = scanner.nextLine().trim();

			switch (choice) {
			case "1":
				SoundManager.playSoundEffect("book.wav");
				showStats();
				waitForContinue();
				break;

			case "2":
				SoundManager.playSoundEffect("eagle.wav");
				showPassportMenu();
				break;

			case "0":
				SoundManager.playSoundEffect("door.wav");
				System.out.println();
				return;

			default:
				System.out.println("\n‼️ Invalid option. Please try again.");
			}
		}
	}

	/**
	 * Shows player statistics
	 */
	private void showStats() {
		System.out.println();
		printRainbowHeader("GAME STATS");
		System.out.println();

		for (Player player : players) {
			pause(100);
			System.out.println(bold(player.getName()));
			pause(100);
			System.out.println("🔬 Role: " + player.getRole());
			pause(100);
			System.out.println("💰 Eco-Points: " + player.getEcoPoints());
			pause(100);
			System.out.println("🗺️ Habitats Owned: " + player.getOwnedAreas().size());
			pause(100);
			System.out.println("👟 Squares Travelled: " + player.getTotalDistanceTravelled());
			pause(100);
			System.out.println("🏗️ Upgrades Built: " + player.getUpgradesBuilt());
			pause(100);
			System.out.println("💸 Eco-Points Spent: " + player.getTotalSpent());
			pause(100);
			System.out.println();
			UIFormat.printThinDivider();
		}
	}

	/**
	 * Shows all player's passports
	 */
	private void showPassportMenu() {

		while (true) {
			System.out.println();
			printRainbowHeader("VIEW PASSPORTS");
			System.out.println();

			for (int i = 0; i < players.size(); i++) {
				System.out.println((i + 1) + ". 🛂 " + bold(players.get(i).getName()) + "'s Passport");
				pause(200);
			}

			System.out.println("0. 🚪 Return");
			pause(200);
			prompt("Enter option here: ");

			String input = scanner.nextLine().trim();

			if (input.equals("0")) {
				SoundManager.playSoundEffect("door.wav");
				return;
			}

			try {
				int choice = Integer.parseInt(input);

				if (choice >= 1 && choice <= players.size()) {
					Player selectedPlayer = players.get(choice - 1);
					System.out.println();
					SpeciesManager.printPassport(selectedPlayer);
					waitForContinue();
				} else {
					System.out.println();
					System.out.println("‼️ Invalid option. Please try again.");
				}

			} catch (NumberFormatException e) {
				System.out.println();
				System.out.println("‼️ Invalid option. Please enter a number.");
			}
		}
	}

	/**
	 * Controls what happens during a single player's turn
	 */
	private void playTurn(Player player) {

		extraRoll = true;
		boolean firstRollOfTurn = true;

		while (extraRoll && gameRunning) {

			boolean earnedExtraRoll = !firstRollOfTurn;
			firstRollOfTurn = false;
			extraRoll = false;

			if (earnedExtraRoll) {
				pause(1000);
				System.out.println("\n🎲 You get to " + bold("roll again") + "!\n");
			}

			// Turn menu
			while (true) {

				pause(200);
				System.out.println("(d) 🎲 Roll Dice");
				pause(200);
				System.out.println("(m) 🗺️ Check Map");
				pause(200);
				System.out.println("(l) 📊 Show Leaderboard");
				pause(200);
				System.out.println("(r) 📕 View Rules");
				pause(200);
				System.out.println("(q) 🚪 Quit Game");
				pause(200);
				prompt("Enter letter here: ");

				String input = scanner.nextLine().trim().toLowerCase();

				if (input.equals("d")) {
					break;
				}

				if (input.equals("m")) {
					SoundManager.playSoundEffect("map.wav");
					System.out.println();
					showMap(player);
					continue;
				}

				if (input.equals("l")) {
					System.out.println();
					SoundManager.playSoundEffect("trumpet.wav");
					showLeaderboard();
					continue;
				}

				if (input.equals("r")) {
					SoundManager.playSoundEffect("roar.wav");
					showRules();
					System.out.println();
					continue;
				}

				if (input.equals("q")) {
					SoundManager.playSoundEffect("gasp.wav");

					if (confirmQuitGame()) {
						SoundManager.playSoundEffect("door.wav");
						pause(500);
						System.out.println();
						System.out.println("🚪 Returning to the main menu...\n");
						pause(500);
						gameRunning = false;
						return;
					} else {
						pause(300);
						SoundManager.playSoundEffect("phew.wav");
						System.out.println("\n🌱 Quit cancelled. Back to your turn!\n");
						continue;
					}
				}

				pause(500);
				System.out.println("\n‼️ Invalid letter. Please enter " + bold("d") + "," + bold(" m") + ","
						+ bold(" l") + "," + bold(" r") + ", or " + bold("q") + ".\n");
			}

			// Roll movement dice
			SoundManager.playSoundEffect("dice.wav");
			int movement = dice.rollMovement();
			player.addDistanceTravelled(movement);

			// Roll colour dice
			ColourBiome colour = dice.rollColourDice();
			setCurrentColour(colour);

			pause(1000);
			System.out.println("\n=== You roll a " + bold(movement) + " and the colour dice lands on "
					+ AnsiColour.colourText(colour.name(), colour) + "!");

			// Move the player
			boolean passedStart = player.move(movement, board.getSize());

			if (passedStart) {
				pause(1000);
				SoundManager.playSoundEffect("ding.wav");
				player.updateEcoPoints(200,
						"\n🎁 You pass the " + bold("Starting Summit") + " and gain a " + bold("bonus") + "!");
				showConservationFact();
				pause(200);
			}

			// Get the square the player landed on
			Square square = board.getSquare(player.getPosition());

			pause(1000);

			if (square instanceof Area area) {

				if (area.getAmbientSound() != null && !area.getAmbientSound().isBlank()) {
					SoundManager.playSoundEffect(area.getAmbientSound());
				}

				System.out.println("\n" + bold(player.getName().toUpperCase()) + " lands on the "
						+ AnsiColour.colourText(area.getName(), area.getField().getBiome()) + ".");

			} else {
				System.out.println(
						"\n" + bold(player.getName().toUpperCase()) + " lands on the " + bold(square.getName()) + ".");
			}

			square.landOn(player, this);
		}
	}

	/**
	 * Displays map to screen
	 * 
	 * @param player
	 */
	private void showMap(Player player) {

		pause(500);
		printRainbowHeader("WORLD MAP");
		System.out.println();

		List<Square> squares = board.getSquares();
		Square current = board.getSquare(player.getPosition());

		for (Square square : squares) {

			boolean isCurrent = square == current;
			String marker = isCurrent ? " <--- [" + bold("YOU ARE HERE") + "]" : "";

			if (square instanceof Area area) {

				String status = (area.getOwner() == null) ? "For Sale!" : "Owned by " + area.getOwner().getName();

				String colouredName = AnsiColour.colourText(area.getName(), area.getField().getBiome());

				pause(50);
				System.out.println(colouredName + marker);
				pause(50);
				System.out.println("(Level " + area.getDevelopmentLevel() + " || " + status + ")");

			} else if (square instanceof StartSquare) {

				pause(50);
				System.out.println(bold(square.getName()) + marker);
				pause(50);
				System.out.println("(Pass and earn 200 Eco-Points!)");
			} else if (square instanceof NeutralSquare) {

				pause(50);
				System.out.println(bold(square.getName()) + marker);
				pause(50);
				System.out.println("(Relax; nothing happens here.)");

			} else {
				System.out.println(bold(square.getName()) + marker);
			}

			printDivider();
		}

		waitForContinue();
		System.out.println();
	}

	/**
	 * Displays players' final rankings
	 */
	private void showFinalRankings() {

		if (players.isEmpty()) {
			pause(500);
			System.out.println("\n=== No players to rank.");
			return;
		}

		List<Player> rankings = new ArrayList<>(players);
		rankings.sort(Comparator.comparingInt(Player::getEcoPoints).reversed());

		pause(500);
		printRainbowHeader("FINAL RANKINGS");
		System.out.println();
		SoundManager.playSoundEffect("drumRoll.wav");
		pause(5000);
		SoundManager.playSoundEffect("clapping.wav");

		for (int i = 0; i < rankings.size(); i++) {

			Player player = rankings.get(i);

			String position;
			if (i == 0)
				position = "🥇 1st";
			else if (i == 1)
				position = "🥈 2nd";
			else if (i == 2)
				position = "🥉 3rd";
			else
				position = "😭 " + (i + 1) + "th";

			pause(400);
			System.out.println(position + " - " + bold(player.getName()) + " (" + player.getRole() + ") with "
					+ bold(player.getEcoPoints()) + " Eco-Points!");
		}

		pause(3000);
		showBonusAwards();
		pause(1000);

		pause(2000);
		printRainbowHeader("THANK YOU FOR PLAYING!");
		waitForContinue();
	}

	/**
	 * Displays player rankings
	 */
	private void showLeaderboard() {

		if (players.isEmpty()) {
			pause(500);
			System.out.println("\n=== No players to display.");
			return;
		}

		List<Player> leaderboard = new ArrayList<>(players);
		leaderboard.sort(Comparator.comparingInt(Player::getEcoPoints).reversed());

		pause(500);
		printRainbowHeader("LEADERBOARD");
		System.out.println();

		for (int i = 0; i < leaderboard.size(); i++) {
			Player player = leaderboard.get(i);
			System.out.println(
					(i + 1) + ". " + bold(player.getName()) + ": " + bold(player.getEcoPoints()) + " Eco-Points");
			pause(200);
		}

		System.out.println();
	}

	/**
	 * Offers a player the chance to purchase an area
	 * 
	 * @param player
	 * @param area
	 */
	public void offerPurchase(Player player, Area area) {
		if (player.isSkipPurchase()) {
			pause(1000);
			System.out.println("\nYou " + bold("miss your chance") + " to buy here. Moving on...");
			player.setSkipPurchase(false);
			area.setForcedPurchase(false);
			area.resetPriceModifier();
			return;
		}

		System.out.println("\nThis site costs " + bold(area.getPrice() + " Eco-Points") + ".");
		pause(1000);
		System.out.println("💰 Your current balance is " + bold(player.getEcoPoints() + " Eco-Points") + ".");

		if (area.isForcedPurchase()) {
			pause(1000);
			System.out.println("\nYou are " + bold("forced") + " to buy this site!");
		} else {
			pause(1000);
			System.out.println("\n=== Do you want to " + bold("buy") + " this square? (y/n)");

			String choice;

			while (true) {
				pause(500);
				prompt("Enter letter here: ");
				choice = scanner.nextLine().trim().toLowerCase();

				if (choice.equals("y") || choice.equals("n")) {
					break;
				}

				pause(500);
				System.out.println();
				System.out.println("‼️ Invalid letter. Please enter " + bold("y") + " or " + bold("n") + ".\n");
			}

			if (choice.equals("n")) {
				pause(1000);
				System.out.println("\n🚫 You decide " + bold("not") + " to purchase this site.\n");
				pause(1000);
				System.out.println("⚖️ Your balance remains at " + bold(player.getEcoPoints() + " Eco-Points") + ".");
				area.resetPriceModifier();
				area.setForcedPurchase(false);
				return;
			}
		}

		if (player.getEcoPoints() < area.getPrice()) {
			pause(1000);
			SoundManager.playSoundEffect("gasp.wav");
			System.out.println("\n😱 You do not have enough " + bold("Eco-Points") + " for this purchase!");
			area.setForcedPurchase(false);
			area.resetPriceModifier();
			return;
		}

		String colouredName = AnsiColour.colourText(area.getName(), area.getField().getBiome());

		pause(1000);
		SoundManager.playSoundEffect("register.wav");
		player.updateEcoPoints(-area.getPrice(), "\n🤝 You purchase the " + colouredName + ".");

		area.setOwner(player);

		pause(1000);
		System.out.println(
				"\nYou now own the " + AnsiColour.colourText(area.getName(), area.getField().getBiome()) + "!");
		pause(1000);

		if (area.hasPurchaseBonus()) {
			pause(1000);
			SoundManager.playSoundEffect("radio.wav");
			player.updateEcoPoints(150, "\n📻 The local radio station is thrilled you've built a centre!");
			area.setPurchaseBonus(false);
		}

		area.setForcedPurchase(false);
		area.resetPriceModifier();
	}

	/**
	 * Offers a player the chance to develop an area they own
	 */
	public void offerDevelopment(Player player, Area area) {

		if (player.isSkipUpgrade()) {
			pause(1000);
			System.out.println("\n🛠️ Repairs ongoing! You cannot upgrade this turn.");
			player.setSkipUpgrade(false);
			return;
		}

		pause(1000);
		System.out.println("\n🏡 This is your conservation centre.");
		pause(1000);
		System.out.println("\nDeveloping this centre costs " + bold(area.getDevelopmentCost() + " Eco-Points") + ".");
		pause(1000);
		System.out.println("\nWould you like to " + bold("develop") + " it? (y/n)");

		String choice;

		while (true) {
			pause(200);
			prompt("Enter letter here: ");
			choice = scanner.nextLine().trim().toLowerCase();

			if (choice.equals("y") || choice.equals("n")) {
				break;
			}

			pause(500);
			System.out.println();
			System.out.println("‼️ Invalid letter. Please enter " + bold("y") + " or " + bold("n") + ".\n");
		}

		if (choice.equals("y")) {
			SoundManager.playSoundEffect("drill.wav");
			area.develop(player);
		} else {
			pause(1000);
			System.out.println("\n🚫 You decide " + bold("not") + " to develop your centre right now.");
			pause(1000);
			System.out.println("\n⚖️ Your balance remains at " + bold(player.getEcoPoints() + " Eco-Points") + ".");
			pause(1000);
		}

		area.resetPriceModifier();
	}

	/**
	 * Displays species list to screen
	 * 
	 * @param speciesList
	 * @param lineDelay
	 * @param entryDelay
	 */
	private void displaySpeciesList(List<Species> speciesList, int lineDelay, int entryDelay) {
		List<Species> sortedList = new ArrayList<>(speciesList);
		sortedList.sort(Comparator.comparing(Species::getCommonName, String.CASE_INSENSITIVE_ORDER));

		StringBuilder output = new StringBuilder();

		for (Species sp : sortedList) {
			output.append("\n");
			output.append("================================\n\n");

			output.append(bold("💬 Common Name")).append("\n").append(sp.getCommonName()).append("\n");

			output.append(bold("📜 Latin Name")).append("\n").append(sp.getLatinName()).append("\n");

			output.append(bold("🌍 Native Region")).append("\n").append(sp.getRegion()).append("\n");

			output.append(bold("⚠️ Risk Level")).append("\n").append(sp.getRiskLevel()).append("\n");

			output.append(bold("✨ Fun Fact")).append("\n").append(sp.getFunFact()).append("\n");
		}

		output.append("\n");
		output.append("================================\n");

		System.out.print(output.toString());
	}

	/**
	 * Picks a random species to display
	 */
	private void showRandomSpecies() {

		List<Species> list = SpeciesManager.speciesRegistry;

		if (list.isEmpty()) {
			return;
		}

		Random random = new Random();
		Species sp = list.get(random.nextInt(list.size()));

		System.out.println("\n😱 Look! You found an endangered species!\n");
		pause(800);
		printDivider();
		System.out.println();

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
		pause(200);

		System.out.println();
		printDivider();
		pause(1000);

		System.out.println();
		System.out.println("👉 Press (" + bold("c") + ") to continue.\n");

		while (true) {
			pause(500);
			prompt("Enter here: ");
			String input = scanner.nextLine().trim().toLowerCase();

			if (input.equals("c")) {
				break;
			}

			System.out.println("👉 Press (" + bold("c") + ") to continue.\n");
		}
	}

	/**
	 * Method that waits for the user to confirm continuations
	 */
	public void waitForContinue() {
		System.out.println();
		pause(1000);
		System.out.println("👉 Press (" + bold("c") + ") to continue.");

		while (true) {
			pause(500);
			prompt("Enter here: ");
			String input = scanner.nextLine().trim().toLowerCase();

			if (input.equals("c")) {
				break;
			}

			System.out.println("👉 Press (" + bold("c") + ") to continue.");
		}
	}

	/**
	 * When the player gets to roll again
	 * 
	 * @param value
	 */
	public void setExtraRoll(boolean value) {
		this.extraRoll = value;
	}

	public void setCurrentColour(ColourBiome colour) {
		this.currentColour = colour;
	}

	public ColourBiome getCurrentColour() {
		return currentColour;
	}

	public List<Player> getPlayers() {
		return players;
	}

	/**
	 * Helper class for end-game bonus awards
	 */
	private static class BonusAward {
		private final String title;
		private final String description;
		private final Player winner;

		public BonusAward(String title, String description, Player winner) {
			this.title = title;
			this.description = description;
			this.winner = winner;
		}

		public String getTitle() {
			return title;
		}

		public String getDescription() {
			return description;
		}

		public Player getWinner() {
			return winner;
		}
	}

	/**
	 * Getter for the player who has initiated the most scenarios
	 * 
	 * @return
	 */
	private Player getPlayerWithMostScenarios() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getScenariosTriggered() > best.getScenariosTriggered()) {
				best = p;
			}
		}

		if (best.getScenariosTriggered() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has upgraded the most
	 * 
	 * @return
	 */
	private Player getPlayerWithMostUpgrades() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getUpgradesBuilt() > best.getUpgradesBuilt()) {
				best = p;
			}
		}

		if (best.getUpgradesBuilt() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has landed on the start square the most
	 * 
	 * @return
	 */
	private Player getPlayerWithMostSummits() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getSummitVisits() > best.getSummitVisits()) {
				best = p;
			}
		}

		if (best.getSummitVisits() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has spent the most money
	 * 
	 * @return
	 */
	private Player getPlayerWithMostSpent() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getTotalSpent() > best.getTotalSpent()) {
				best = p;
			}
		}

		if (best.getTotalSpent() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has spent the least money
	 * 
	 * @return
	 */
	private Player getPlayerWithLeastSpent() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getTotalSpent() < best.getTotalSpent()) {
				best = p;
			}
		}

		if (best.getTotalSpent() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has moved the most around the board
	 * 
	 * @return
	 */
	private Player getPlayerWithMostMovement() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getTotalDistanceTravelled() > best.getTotalDistanceTravelled()) {
				best = p;
			}
		}

		if (best.getTotalDistanceTravelled() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has moved the least around the board
	 * 
	 * @return
	 */
	private Player getPlayerWithLeastMovement() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getTotalDistanceTravelled() < best.getTotalDistanceTravelled()) {
				best = p;
			}
		}

		if (best.getTotalDistanceTravelled() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Getter for the player who has landed the most on the neutral square
	 * 
	 * @return
	 */
	private Player getPlayerWithMostRests() {
		if (players.isEmpty())
			return null;

		Player best = players.get(0);

		for (Player p : players) {
			if (p.getTimesRested() > best.getTimesRested()) {
				best = p;
			}
		}

		if (best.getTimesRested() == 0) {
			return null;
		}

		return best;
	}

	/**
	 * Picks bonus award per player
	 * 
	 * @param allAwards
	 * @return
	 */
	private List<BonusAward> pickOneAwardPerPlayer(List<BonusAward> allAwards) {
		List<BonusAward> chosenAwards = new ArrayList<>();

		for (Player player : players) {
			List<BonusAward> playerAwards = new ArrayList<>();

			for (BonusAward award : allAwards) {
				if (award.getWinner() == player) {
					playerAwards.add(award);
				}
			}

			if (!playerAwards.isEmpty()) {
				BonusAward chosen = playerAwards.get(random.nextInt(playerAwards.size()));
				chosenAwards.add(chosen);
			}
		}

		return chosenAwards;
	}

	/**
	 * Prints bonus awards and displays results to screen
	 */
	private void showBonusAwards() {
		List<BonusAward> allAwards = calculateBonusAwards();
		List<BonusAward> chosenAwards = pickOneAwardPerPlayer(allAwards);

		if (chosenAwards.isEmpty()) {
			return;
		}

		System.out.println();
		printRainbowHeader("BONUS AWARDS");
		System.out.println();

		for (BonusAward award : chosenAwards) {
			pause(1000);
			System.out.println(bold(award.getTitle()));
			pause(500);
			System.out.println("(" + award.getDescription() + ")");
			SoundManager.playSoundEffect("drumRoll.wav");
			pause(5000);
			System.out.println();
			System.out.println("🏆 Winner: " + bold(award.getWinner().getName().toUpperCase()) + "!");
			SoundManager.playSoundEffect("clapping.wav");
			pause(3000);
			System.out.println();
		}
	}

	/**
	 * Calculates and distributes bonus awards
	 * 
	 * @return
	 */
	private List<BonusAward> calculateBonusAwards() {
		List<BonusAward> awards = new ArrayList<>();

		Player dramaMagnet = getPlayerWithMostScenarios();
		if (dramaMagnet != null) {
			awards.add(new BonusAward("🎭 Drama Magnet Award", "For triggering the most scenarios!", dramaMagnet));
		}

		Player architect = getPlayerWithMostUpgrades();
		if (architect != null) {
			awards.add(new BonusAward("🔨 Architect Award", "For building the most upgrades!", architect));
		}

		Player advocate = getPlayerWithMostSummits();
		if (advocate != null) {
			awards.add(new BonusAward("📢 Advocate Award", "For championing the most summits!", advocate));
		}

		Player bigSpender = getPlayerWithMostSpent();
		if (bigSpender != null) {
			awards.add(new BonusAward("🤑 Big Spender Award", "For spending the most Eco-Points!", bigSpender));
		}

		Player frugal = getPlayerWithLeastSpent();
		if (frugal != null) {
			awards.add(new BonusAward("🏷️ Cheapskate Award", "For spending the fewest Eco-Points!", frugal));
		}

		Player homebody = getPlayerWithLeastMovement();
		if (homebody != null) {
			awards.add(new BonusAward("🏡 Homebody Award", "For travelling the least!", homebody));
		}

		Player blissful = getPlayerWithMostRests();
		if (blissful != null) {
			awards.add(new BonusAward("✌ Blissful Award", "For spending the most time at the Relaxing Retreat!",
					blissful));
		}

		Player globetrotter = getPlayerWithMostMovement();
		if (globetrotter != null) {
			awards.add(new BonusAward("🌍 Globetrotter Award", "For travelling the farthest!", globetrotter));
		}

		return awards;
	}

	/**
	 * Whether scenarios are enabled
	 * 
	 * @return
	 */
	public boolean isScenariosEnabled() {
		return scenariosEnabled;
	}

	/**
	 * Whether sound effects are muted
	 * 
	 * @return
	 */
	public boolean isMuteSoundEffects() {
		return muteSoundEffects;
	}

	/**
	 * Confirms the user wants to quit the game or not
	 * 
	 * @return
	 */
	private boolean confirmQuitGame() {
		pause(500);
		System.out.println();
		System.out.println("⚠️ Are you sure you want to quit?\n");
		pause(300);
		System.out.println("👉 Press (" + bold("c") + ") to confirm, or (" + bold("r") + ") to return.");

		while (true) {
			pause(300);
			prompt("Enter here: ");
			String input = scanner.nextLine().trim().toLowerCase();

			if (input.equals("c")) {
				return true;
			}

			if (input.equals("r")) {
				return false;
			}

			System.out.println("\n‼️ Please enter " + bold("c") + " or " + bold("r") + ".\n");
		}
	}

}
