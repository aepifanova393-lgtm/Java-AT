package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameRentalCostTest {

    private GameRental rental;
    private BoardGame game;

    @BeforeEach
    public void setUp() {
        rental = new GameRental();
        game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
    }

    @Test
    public void calculateCostForValidDays() {
        Assertions.assertEquals(10500, rental.calculateCost("Munchkin", 7));
    }

    @Test
    public void calculateCostForMissingGameThrowsException() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.calculateCost("Uno", 15);},
                "Expected IllegalArgumentException when calculating cost for a missing game");
    }

    @Test
    public void calculateCostForNegativeDaysThrowsException() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.calculateCost("Munchkin", -2);},
                "Expected IllegalArgumentException when calculating cost for negative days");
    }

}
