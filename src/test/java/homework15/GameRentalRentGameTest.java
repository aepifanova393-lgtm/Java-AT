package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameRentalRentGameTest {

    private GameRental rental;
    private BoardGame game;

    @BeforeEach
    public void setUp() {
        rental = new GameRental();
        game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
    }

    @Test
    public void rentGameForEligibleCustomer() {
        Assertions.assertTrue(
                rental.rentGame("Munchkin", 15),
                "Game should be rented when customer meets age requirement"
        );
        Assertions.assertTrue(
                game.isRented(),
                "Game should be marked as rented after successful rental"
        );
    }

    @Test
    public void rentNonexistentGameThrowsException() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.rentGame("Uno", 15);},
                "Renting a nonexistent game should throw IllegalArgumentException");
    }

    @Test
    public void rentGameForUnderageCustomer() {
        Assertions.assertFalse(
                rental.rentGame("Munchkin", 9),
                "Game should not be rented when customer is underage"
        );
    }

    @Test
    public void rentAlreadyRentedGame() {
        game.setRented(true);
        Assertions.assertFalse(
                rental.rentGame("Munchkin", 15),
                "Already rented game should not be rented again"
        );
    }

}
