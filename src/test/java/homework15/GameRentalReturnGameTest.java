package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameRentalReturnGameTest {

    @Test
    public void returnRentedGameSuccessfully() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        game.setRented(true);
        Assertions.assertTrue(
                rental.returnGame("Munchkin"),
                "Returning a rented game should return true"
        );
        Assertions.assertFalse(
                game.isRented(),
                "Game should become available after return"
        );
    }

    @Test
    public void returnNonexistentGame() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertFalse(
                rental.returnGame("Uno"),
                "Returning a nonexistent game should return false"
        );
    }

    @Test
    public void returnAvailableGame() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        game.setRented(false);
        Assertions.assertFalse(
                rental.returnGame("Munchkin"),
                "Returning an available game should return false"
        );
    }

}
