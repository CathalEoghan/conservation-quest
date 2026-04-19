package boardgame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DiceTest {

	 // Test constants
    private static final int MIN_ROLL = 1;
    private static final int MAX_ROLL = 4;
    private static final int TEST_ITERATIONS = 100;

    // Test objects
    private Dice dice;

    /**
     * Runs before every test
     * Creates a fresh Dice instance
     */
    @BeforeEach
    void setUp() {
        dice = new Dice();
    }

    /**
     * Test that movement dice always returns a value between 1 and 4
     */
    @Test
    void testRollMovementRange() {

        for (int i = 0; i < TEST_ITERATIONS; i++) {

            int roll = dice.rollMovement();

            assertTrue(
                roll >= MIN_ROLL && roll <= MAX_ROLL,
                "Movement roll was outside expected range: " + roll
            );
        }
    }

    /**
     * Test that colour dice never returns null
     */
    @Test
    void testRollColourDiceNotNull() {

        for (int i = 0; i < TEST_ITERATIONS; i++) {

            ColourBiome result = dice.rollColourDice();

            assertNotNull(result, "Colour dice returned null");
        }
    }

    /**
     * Test that colour dice can produce all biome values
     */
    @Test
    void testColourDiceProducesAllBiomes() {

        boolean yellowSeen = false;
        boolean blueSeen = false;
        boolean purpleSeen = false;
        boolean greenSeen = false;

        for (int i = 0; i < TEST_ITERATIONS; i++) {

            ColourBiome result = dice.rollColourDice();

            switch (result) {

                case YELLOW -> yellowSeen = true;
                case BLUE -> blueSeen = true;
                case PURPLE -> purpleSeen = true;
                case GREEN -> greenSeen = true;
            }
        }

        assertTrue(yellowSeen, "Yellow biome was never rolled");
        assertTrue(blueSeen, "Blue biome was never rolled");
        assertTrue(purpleSeen, "Purple biome was never rolled");
        assertTrue(greenSeen, "Green biome was never rolled");
    }

    /**
     * Test that movement dice produces multiple values
     * (ensures randomness isn't stuck)
     */
    @Test
    void testMovementDiceVariety() {

        boolean oneSeen = false;
        boolean twoSeen = false;
        boolean threeSeen = false;
        boolean fourSeen = false;

        for (int i = 0; i < TEST_ITERATIONS; i++) {

            int roll = dice.rollMovement();

            switch (roll) {

                case 1 -> oneSeen = true;
                case 2 -> twoSeen = true;
                case 3 -> threeSeen = true;
                case 4 -> fourSeen = true;
            }
        }

        assertTrue(oneSeen && twoSeen && threeSeen && fourSeen,
            "Movement dice did not produce all possible values");
    }

}
