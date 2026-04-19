/**
 * 
 */
package boardgame;

import java.util.ArrayList;
import java.util.List;
import static boardgame.UIFormat.bold;
import static boardgame.UIFormat.pause;

/**
 * Represents a player within the game Stores their name, role,
 * position,'ecoPoints' and owned areas Starting EcoPoints are 1300
 */
public class Player {

	// Constants for starting values
	private static final int STARTING_POSITION = 0;
	private static final int STARTING_RESOURCES = 1300;

	// Variables representing Player state
	private String name;
	private int position;
	private int ecoPoints;
	private Role role;
	private List<Area> ownedAreas;

	private boolean skipTurn = false;

	// Counters for bonus awards
	private int totalDistanceTravelled;
	private int totalSpent;
	private int scenariosTriggered;
	private int upgradesBuilt;
	private int timesRested;
	private int summitVisits;

	/**
	 * Constructor used a the start of the game
	 * 
	 * @param name the player's name
	 * @param role the conservation role assigned to the player
	 */
	public Player(String name, Role role) {
		this.name = name;
		this.position = STARTING_POSITION;
		this.ecoPoints = STARTING_RESOURCES;
		this.role = role;
		this.ownedAreas = new ArrayList<Area>();
	}

	// Getters

	/**
	 * Getter for the name chosen by the player
	 * 
	 * @return name : Name chosen by the player
	 */
	public String getName() {
		return name;
	}

	/**
	 * Getter for the position of the player currently
	 * 
	 * @return position : Position currently occupied by the player
	 */
	public int getPosition() {
		return position;
	}

	/**
	 * Getter for the player's Eco-Points
	 * 
	 * @return ecoPoints : The amount of Eco-Points a player currently has
	 */
	public int getEcoPoints() {
		return ecoPoints;
	}

	/**
	 * @return the role
	 */
	public Role getRole() {
		return role;
	}

	/**
	 * @param role the role to set
	 */
	public void setRole(Role role) {
		this.role = role;
	}

	/**
	 * @return the ownedAreas
	 */
	public List<Area> getOwnedAreas() {
		return ownedAreas;
	}

	// Methods used to alter values for the player

	/**
	 * Moves the player around the board Follows requirement specifications (2.2,
	 * 3.1)
	 * 
	 * @param spaces    : Number of spaces to move
	 * @param boardSize : Total number of squares on the board
	 */
	public boolean move(int spaces, int boardSize) {
		int oldPosition = position;
		position = (position + spaces) % boardSize;
		return oldPosition + spaces >= boardSize;
	}

	public boolean updateEcoPoints(int amount, String reason) {

		if (amount < 0 && ecoPoints + amount < 0) {
			pause(1000);
			System.out.println("\n😱 Not enough " + bold("Eco-Points") + "!");
			pause(1000);
			System.out.println("Your current balance is " + bold(ecoPoints + " Eco-Points") + ".");
			return false;
		}

		if (amount < 0) {
			totalSpent += Math.abs(amount);
		}

		ecoPoints += amount;

		System.out.println(reason);

		if (amount > 0) {
			pause(1000);
			System.out.println("You gain " + bold(amount) + bold(" Eco-Points") + ".");
		} else if (amount < 0) {
			pause(1000);
			System.out.println("You spend " + bold(Math.abs(amount)) + bold(" Eco-Points") + ".");
		}

		pause(1000);
		System.out.println("\n⚖️ Your new balance is " + bold(ecoPoints + " Eco-Points") + ".");
		pause(1000);

		return true;
	}

	/**
	 * For developing, but can be used elsewhere
	 * 
	 * @param amount
	 * @param reason
	 * @param extraMessage
	 * @return true if transaction succeeded, false otherwise
	 */
	public boolean updateEcoPointsWithExtraMessage(int amount, String reason, String extraMessage) {

		if (amount < 0 && ecoPoints + amount < 0) {
			pause(1000);
			SoundManager.playSoundEffect("gasp.wav");
			System.out.println("\n😱 Not enough " + bold("Eco-Points") + "!");
			pause(1000);
			System.out.println("Your current balance is " + bold(ecoPoints + " Eco-Points") + ".");
			return false;
		}

		if (amount < 0) {
			totalSpent += Math.abs(amount);
		}

		ecoPoints += amount;

		System.out.println(reason);

		if (extraMessage != null && !extraMessage.isBlank()) {
			pause(1000);
			System.out.println(extraMessage);
		}

		if (amount > 0) {
			pause(1000);
			System.out.println("You gain " + bold(amount) + bold(" Eco-Points") + ".");
		} else if (amount < 0) {
			pause(1000);
			System.out.println("You spend " + bold(Math.abs(amount)) + bold(" Eco-Points") + ".");
		}

		pause(1000);
		System.out.println("Your new balance is " + bold(ecoPoints + " Eco-Points") + ".");

		return true;
	}

	/*
	 * Adds an area to the player's list of owned areas. Follows requirement
	 * specification (6.1)
	 * 
	 * @param area : Area to be added to the player's owned areas
	 */
	public void addArea(Area area) {
		ownedAreas.add(area);
	}

	/**
	 * Removes area from player's owned areas
	 * 
	 * @param area
	 */
	public void removeArea(Area area) {
		ownedAreas.remove(area);
	}

	/**
	 * Skips the purchase - player cannot buy this turn
	 */
	private boolean skipPurchase = false;

	/**
	 * Sets the skip purchase flag
	 * 
	 * @param value
	 */
	public void setSkipPurchase(boolean value) {
		this.skipPurchase = value;
	}

	/**
	 * Whether the purchase is skipped or not
	 * 
	 * @return
	 */
	public boolean isSkipPurchase() {
		return skipPurchase;
	}

	/**
	 * Skips the upgrade - player cannot buy this turn
	 */
	private boolean skipUpgrade = false;

	public void setSkipUpgrade(boolean value) {
		this.skipUpgrade = value;
	}

	/**
	 * Whether the upgrade is skipped this turn for the player
	 * 
	 * @return
	 */
	public boolean isSkipUpgrade() {
		return skipUpgrade;
	}

	/**
	 * Cancels the visiting fee for the player this turn
	 */
	private boolean cancelLandingFee = false;

	/**
	 * Setter for the 'cancel landing fee' condition
	 * 
	 * @param value
	 */
	public void setCancelLandingFee(boolean value) {
		this.cancelLandingFee = value;
	}

	/**
	 * Whether the visiting fee is cancelled or not this turn
	 * 
	 * @return
	 */
	public boolean isCancelLandingFee() {
		return cancelLandingFee;
	}

	/**
	 * Updates points for a player without displaying a message in the terminal
	 * 
	 * @param amount
	 */
	public void updateEcoPointsSilent(int amount) {
		if (amount < 0) {
			totalSpent += Math.abs(amount);
		}
		ecoPoints = Math.max(0, ecoPoints + amount);
	}

	/**
	 * Whether the turn is skipped or not
	 * 
	 * @return
	 */
	public boolean isSkipTurn() {
		return skipTurn;
	}

	/**
	 * Setter for the 'turn skipped' condition
	 * 
	 * @param value
	 */
	public void setSkipTurn(boolean value) {
		this.skipTurn = value;
	}

	/**
	 * Gets the total distance travelled across the board by the player
	 * 
	 * @return
	 */
	public int getTotalDistanceTravelled() {
		return totalDistanceTravelled;
	}

	/**
	 * Gets how many points the player has spent
	 */
	public int getTotalSpent() {
		return totalSpent;
	}

	/**
	 * Gets the amount of scenarios triggered by the player
	 * 
	 * @return
	 */
	public int getScenariosTriggered() {
		return scenariosTriggered;
	}

	/**
	 * Gets the amount of upgrades built by the player
	 * 
	 * @return
	 */
	public int getUpgradesBuilt() {
		return upgradesBuilt;
	}

	/**
	 * Gets the amount of times the player has rested
	 * 
	 * @return
	 */
	public int getTimesRested() {
		return timesRested;
	}

	/**
	 * Gets the amount of times the player has landed on the start square
	 * 
	 * @return
	 */
	public int getSummitVisits() {
		return summitVisits;
	}

	/**
	 * Counts the total distance travelled by the player
	 * 
	 * @param amount
	 */
	public void addDistanceTravelled(int amount) {
		totalDistanceTravelled += amount;
	}

	/**
	 * Counts how many points the player has spent
	 * 
	 * @param amount
	 */
	public void addSpent(int amount) {
		totalSpent += amount;
	}

	/**
	 * Counts how many scenarios the player has triggered
	 */
	public void incrementScenariosTriggered() {
		scenariosTriggered++;
	}

	/**
	 * Counts how many upgrades the player has built
	 */
	public void incrementUpgradesBuilt() {
		upgradesBuilt++;
	}

	/**
	 * Counts how many times the player has landed on the neutral square
	 */
	public void incrementTimesRested() {
		timesRested++;
	}

	/**
	 * Counts how many times the player has landed on the start square
	 */
	public void incrementSummitVisits() {
		summitVisits++;
	}

	// Cancel landing fee methods
	private boolean silentCancelLandingFee = false;

	public void setSilentCancelLandingFee(boolean value) {
		this.silentCancelLandingFee = value;
	}

	public boolean isSilentCancelLandingFee() {
		return silentCancelLandingFee;
	}

	/**
	 * If a player cannot pay, takes the amount of points they can pay
	 * 
	 * @param amount
	 * @return
	 */
	public int takeEcoPointsUpTo(int amount) {
		int taken = Math.min(ecoPoints, amount);
		ecoPoints -= taken;
		totalSpent += taken;
		return taken;
	}

}
