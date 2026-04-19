package boardgame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AreaTest {

	
	// Test constants
    private static final String TEST_AREA_NAME = "Test Area";
    private static final int BASE_PRICE = 300;

    // Test objects
    private Area area;
    private Field field;
    private Player owner;
    private Player otherPlayer;

    /**
     * Runs before every test
     */
    @BeforeEach
    void setUp() {

        field = new Field("Ocean", ColourBiome.BLUE);

        area = new Area(TEST_AREA_NAME, field, BASE_PRICE);

        owner = new Player("Owner", Role.WILDLIFE_SCIENTIST);
        otherPlayer = new Player("Visitor", Role.CONSERVATION_OFFICER);
    }

    /**
     * Test area initial state
     */
    @Test
    void testAreaInitialValues() {

        assertNull(area.getOwner());
        assertEquals(0, area.getDevelopmentLevel());
        assertEquals(BASE_PRICE, area.getPrice());
        assertEquals(field, area.getField());
    }

    /**
     * Test owner assignment
     */
    @Test
    void testSetOwner() {

        area.setOwner(owner);

        assertEquals(owner, area.getOwner());
    }

    /**
     * Test ownership transfer
     */
    @Test
    void testOwnerTransfer() {

        area.setOwner(owner);
        area.setOwner(otherPlayer);

        assertEquals(otherPlayer, area.getOwner());
    }

    /**
     * Test landing fee at base development
     */
    @Test
    void testLandingFeeBase() {

        int fee = area.getLandingFee();

        assertEquals(75, fee);
    }

    /**
     * Test landing fee increases with development
     */
    @Test
    void testLandingFeeIncreasesWithDevelopment() {

        area.developFree(owner);

        int fee = area.getLandingFee();

        assertEquals(150, fee);
    }

    /**
     * Test development level increases
     */
    @Test
    void testDevelopmentIncrease() {

        area.developFree(owner);

        assertEquals(1, area.getDevelopmentLevel());
    }

    /**
     * Test development cannot exceed max
     */
    @Test
    void testDevelopmentMaxLimit() {

        for (int i = 0; i < 10; i++) {
            area.developFree(owner);
        }

        assertEquals(4, area.getDevelopmentLevel());
    }

    /**
     * Test price modifier works
     */
    @Test
    void testPriceModifier() {

        area.setPriceModifier(2.0);

        int price = area.getPrice();

        assertEquals(BASE_PRICE * 2, price);
    }

    /**
     * Test price surcharge works
     */
    @Test
    void testPriceSurcharge() {

        area.setPriceSurcharge(100);

        int price = area.getPrice();

        assertEquals(BASE_PRICE + 100, price);
    }

    /**
     * Test price reset
     */
    @Test
    void testResetPriceModifier() {

        area.setPriceModifier(2.0);
        area.setPriceSurcharge(200);

        area.resetPriceModifier();

        assertEquals(BASE_PRICE, area.getPrice());
    }

    /**
     * Test purchase bonus flag
     */
    @Test
    void testPurchaseBonusFlag() {

        area.setPurchaseBonus(true);

        assertTrue(area.hasPurchaseBonus());

        area.setPurchaseBonus(false);

        assertFalse(area.hasPurchaseBonus());
    }

    /**
     * Test forced purchase flag
     */
    @Test
    void testForcedPurchaseFlag() {

        area.setForcedPurchase(true);

        assertTrue(area.isForcedPurchase());

        area.setForcedPurchase(false);

        assertFalse(area.isForcedPurchase());
    }

    /**
     * Test development cost calculation
     */
    @Test
    void testDevelopmentCost() {

        int cost = area.getDevelopmentCost();

        assertEquals(125, cost);
    }

    /**
     * Test ambient sound setter
     */
    @Test
    void testAmbientSound() {

        area.setAmbientSound("ocean.wav");

        assertEquals("ocean.wav", area.getAmbientSound());
    }
}
