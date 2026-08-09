package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameRentalFindGameTest {

    @Test
    public void findExistingGameByTitle() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(game, rental.findGame("Munchkin"));
    }

    @Test
    public void findNonexistentGameReturnsNull() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertNull(
                rental.findGame("Uno"),
                "Searching for a nonexistent game should return null"
        );
    }
}
