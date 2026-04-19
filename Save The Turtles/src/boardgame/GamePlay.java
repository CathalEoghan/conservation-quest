/**
 * 
 */
package boardgame;

/**
 * This class represents the Gameplay object
 */
public class GamePlay {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		SoundManager.startBackgroundMusic(); // start music
		new BoardWindow(); // show board image

		Game game = new Game();
		game.showMenu();

	}

}
