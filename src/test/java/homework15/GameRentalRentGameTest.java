package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameRentalRentGameTest {

    @Test
    public void rentGameForEligibleCustomer() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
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
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.rentGame("Uno", 15);},
                "Renting a nonexistent game should throw IllegalArgumentException");
    }

    @Test
    public void rentGameForUnderageCustomer() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertFalse(
                rental.rentGame("Munchkin", 9),
                "Game should not be rented when customer is underage"
        );
    }

    @Test
    public void rentAlreadyRentedGame() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        game.setRented(true);
        Assertions.assertFalse(
                rental.rentGame("Munchkin", 15),
                "Already rented game should not be rented again"
        );
    }

}
