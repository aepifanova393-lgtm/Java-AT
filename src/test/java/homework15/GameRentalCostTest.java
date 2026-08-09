package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameRentalCostTest {

    @Test
    public void calculateCostForValidDays() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(10500, rental.calculateCost("Munchkin", 7));
    }

    @Test
    public void calculateCostForMissingGameThrowsException() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.calculateCost("Uno", 15);},
                "Expected IllegalArgumentException when calculating cost for a missing game");
    }

    @Test
    public void calculateCostForNegativeDaysThrowsException() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.calculateCost("Munchkin", -2);},
                "Expected IllegalArgumentException when calculating cost for negative days");
    }

}
