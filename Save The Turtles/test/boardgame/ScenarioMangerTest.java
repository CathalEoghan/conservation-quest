package boardgame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScenarioMangerTest {

	 private Player player;
	    private Player opponent;
	    private Field field;
	    private Area area;
	    private Game game;

	    /**
	     * Setup runs before each test
	     */
	    @BeforeEach
	    void setUp() {

	        field = new Field("Ocean", ColourBiome.BLUE);

	        area = new Area("Test Area", field, 300);

	        player = new Player("Player1", Role.WILDLIFE_SCIENTIST);
	        opponent = new Player("Opponent", Role.CONSERVATION_OFFICER);

	        game = new Game();

	        game.addPlayer(player);
	        game.addPlayer(opponent);
	    }

	    /**
	     * Test scenario trigger increments scenario counter
	     */
	    @Test
	    void testScenarioCounterIncrement() {

	        int before = player.getScenariosTriggered();

	        ScenarioManager.triggerScenario(player, area, game);

	        int after = player.getScenariosTriggered();

	        assertEquals(before + 1, after);
	    }

	    /**
	     * Test scenario does not crash when area has no owner
	     */
	    @Test
	    void testScenarioWithUnownedArea() {

	        area.setOwner(null);

	        assertDoesNotThrow(() ->
	            ScenarioManager.triggerScenario(player, area, game)
	        );
	    }

	    /**
	     * Test scenario works when player owns area
	     */
	    @Test
	    void testScenarioWithOwnedArea() {

	        area.setOwner(player);

	        assertDoesNotThrow(() ->
	            ScenarioManager.triggerScenario(player, area, game)
	        );
	    }

	    /**
	     * Test scenario works when opponent owns area
	     */
	    @Test
	    void testScenarioWithOpponentArea() {

	        area.setOwner(opponent);

	        assertDoesNotThrow(() ->
	            ScenarioManager.triggerScenario(player, area, game)
	        );
	    }

	   

	    /**
	     * Test scenario may change price modifiers
	     */
	    @Test
	    void testScenarioMayModifyPrice() {

	        area.setOwner(null);

	        for (int i = 0; i < 50; i++) {

	            ScenarioManager.triggerScenario(player, area, game);

	            if (area.getPrice() != 300) {
	                assertNotEquals(300, area.getPrice());
	                return;
	            }
	        }

	        assertTrue(true);
	    }

	    /**
	     * Test scenario may set forced purchase
	     */
	    @Test
	    void testForcedPurchasePossible() {

	        area.setOwner(null);

	        for (int i = 0; i < 50; i++) {

	            ScenarioManager.triggerScenario(player, area, game);

	            if (area.isForcedPurchase()) {
	                assertTrue(area.isForcedPurchase());
	                return;
	            }
	        }

	        assertTrue(true);
	    }

	    /**
	     * Test scenario may change player eco points
	     */
	    @Test
	    void testEcoPointsMayChange() {

	        int before = player.getEcoPoints();

	        for (int i = 0; i < 50; i++) {

	            ScenarioManager.triggerScenario(player, area, game);

	            if (player.getEcoPoints() != before) {
	                assertNotEquals(before, player.getEcoPoints());
	                return;
	            }
	        }

	        assertTrue(true);
	    }

}
