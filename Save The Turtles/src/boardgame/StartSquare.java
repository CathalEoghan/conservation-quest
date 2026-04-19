package boardgame;

import java.util.Random;
import static boardgame.UIFormat.pause;

public class StartSquare extends Square {

	/**
	 * This class represents the StartSquare object
	 */
    private static final String STARTING_SQUARE_NAME = "🌐 Starting Summit";

    /**
     * Flavour text for when player lands on start square
     */
    private static final String[] START_TEXT = {
            "🚨 You attend an emergency summit to tackle climate change.",
            "📢 You make headlines after an inspiring speech at the summit!",
            "👏 You impress everyone with your work this year at the summit!",
            "🗣️ You share the work you've done this year at the summit.",
            "🌲 You attend a summit on deforestation and make plans to grow more trees this year.",
            "👏 You get a round of applause after a great speech at the summit!",
            "🎤 You give many interviews to journalists at this summit.",
            "📻 You speak on a radio show about how the summit went.",
            "🤲 You ask summit members for more emergency funding.",
            "🤲 You ask for more donations this year at the summit.",
            "🌊 You discuss rising sea levels due to climate change at the summit.",
            "🧳 You give a great presentation on ecotourism at the summit!",
            "🦌 You move everyone with your emotional presentation on illegal hunting at the summit.",
            "🗑️ You make a moving speech on land pollution and its impact on the environment at the summit!",
            "💬 You give an informative presentation on invasive species at the summit.",
            "💬 You deliver a memorable speech on poaching and the exotic pet trade at the summit!",
            "🥹 You give an inspiring speech on population fragmentation at the summit.",
            "🥹 You move people with your powerful speech on bee population decline at the summit.",
            "🗪 You offer ways to safely reintroduce species at the summit.",
            "📋 You organise an important meeting on land sparing vs. land sharing at the summit.",
            "😭 You make a stirring speech on the amphibian extinction crisis."
    };

    private static final Random random = new Random();

    public StartSquare() {
        super(STARTING_SQUARE_NAME);
    }

    @Override
    public void landOn(Player player, Game game) {
        
    	player.incrementSummitVisits();
        SoundManager.playSoundEffect("meeting.wav");
        
        pause(1000);

        String summitEvent = START_TEXT[random.nextInt(START_TEXT.length)];
        System.out.println("\n" + summitEvent);
    }
}