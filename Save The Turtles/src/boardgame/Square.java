/**
 * 
 */
package boardgame;

/**
 * This class represents the Square object.
 */
public abstract class Square {

	protected String name;

	/**
	 * @param name
	 */
	public Square(String name) {
		this.name = name;
	}

	/**
	 * No need to set name as will be taken from area class
	 * 
	 * @return the name the name of the square currently on
	 */
	public String getName() {
		return name;
	}

	/**
	 * The square the player has landed on
	 * 
	 * @param player The name of the player that has landed on the square
	 * @param game   The game currently being played
	 */
	public abstract void landOn(Player player, Game game);

}
