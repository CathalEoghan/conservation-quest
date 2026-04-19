package boardgame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest {

	private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("Alice", Role.MARINE_BIOLOGIST);
    }

    @Test
    void testConstructor() {
        assertEquals("Alice", player.getName());
        assertEquals(0, player.getPosition());
        assertEquals(1300, player.getEcoPoints());
        assertEquals(Role.MARINE_BIOLOGIST, player.getRole());
        assertTrue(player.getOwnedAreas().isEmpty());
    }

    @Test
    void testMoveWithoutPassingStart() {
        boolean passedStart = player.move(3, 10);

        assertEquals(3, player.getPosition());
        assertFalse(passedStart);
    }

    @Test
    void testMovePassingStart() {
        player.move(8, 10);
        boolean passedStart = player.move(5, 10);

        assertEquals(3, player.getPosition());
        assertTrue(passedStart);
    }

    @Test
    void testUpdateEcoPointsGain() {
        boolean result = player.updateEcoPoints(200, "Reward");

        assertTrue(result);
        assertEquals(1500, player.getEcoPoints());
    }

    @Test
    void testUpdateEcoPointsSpend() {
        boolean result = player.updateEcoPoints(-300, "Purchase");

        assertTrue(result);
        assertEquals(1000, player.getEcoPoints());
    }

    @Test
    void testUpdateEcoPointsNotEnough() {
        boolean result = player.updateEcoPoints(-2000, "Too expensive");

        assertFalse(result);
        assertEquals(1300, player.getEcoPoints());
    }

    @Test
    void testSkipTurnSetterGetter() {
        player.setSkipTurn(true);
        assertTrue(player.isSkipTurn());

        player.setSkipTurn(false);
        assertFalse(player.isSkipTurn());
    }

    @Test
    void testTakeEcoPointsUpToEnough() {
        int taken = player.takeEcoPointsUpTo(500);

        assertEquals(500, taken);
        assertEquals(800, player.getEcoPoints());
    }

    @Test
    void testTakeEcoPointsUpToNotEnough() {
        int taken = player.takeEcoPointsUpTo(2000);

        assertEquals(1300, taken);
        assertEquals(0, player.getEcoPoints());
    }

    @Test
    void testCountersIncrease() {
        player.addDistanceTravelled(10);
        player.addSpent(200);
        player.incrementScenariosTriggered();
        player.incrementUpgradesBuilt();
        player.incrementTimesRested();
        player.incrementSummitVisits();

        assertEquals(10, player.getTotalDistanceTravelled());
        assertEquals(200, player.getTotalSpent());
        assertEquals(1, player.getScenariosTriggered());
        assertEquals(1, player.getUpgradesBuilt());
        assertEquals(1, player.getTimesRested());
        assertEquals(1, player.getSummitVisits());
    }
}


