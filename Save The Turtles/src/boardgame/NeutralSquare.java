package boardgame;

import java.util.Random;
import static boardgame.UIFormat.pause;
import static boardgame.UIFormat.bold;

/**
 * This class represents the NeutralSquare object
 */
public class NeutralSquare extends Square {

	// Constant values for square messages
	private static final String NEUTRAL_SQUARE_MESSAGE = "\n😌 Nothing happens here. You take a moment to relax.";

	// Array of relaxing scenarios
	private static final String[] RELAXING_SCENARIOS = { "🐦 You pause to listen to birds singing in the trees.",
			"🍃 A gentle breeze cools the air as you take a deep breath.",
			"🛶 You sit beside a peaceful stream and watch the water flow.",
			"☀️ Sunlight filters through the leaves, creating dancing patterns on the ground.",
			"🦋 You spot a family of butterflies drifting lazily past.",
			"🌿 You rest on a soft patch of grass and enjoy the quiet moment.",
			"💬 A friendly forest ranger shares a calming nature story with you.",
			"☁️ You watch clouds drift slowly across the sky.",
			"🌳 You take a mindful moment to appreciate the beauty of nature.",
			"🌊 A gentle wave laps at the shore as you relax by the water." };

	private static final Random r = new Random();

	public NeutralSquare(String name) {
		super(name);
	}

	@Override
	public void landOn(Player player, Game game) {
		player.incrementTimesRested();
		SoundManager.playSoundEffect("birds.wav");
		pause(1000);
		System.out.println(NEUTRAL_SQUARE_MESSAGE);

		// Pick a random scenario
		int index = r.nextInt(RELAXING_SCENARIOS.length);
		pause(1000);
		String scenario = RELAXING_SCENARIOS[index];

		System.out.println(scenario);
		pause(1000);
	}

}