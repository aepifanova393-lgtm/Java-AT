package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameRentalFindGameTest {

    private GameRental rental;
    private BoardGame game;

    @BeforeEach
    public void setUp() {
        rental = new GameRental();
        game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
    }

    @Test
    public void findExistingGameByTitle() {
        Assertions.assertEquals(game, rental.findGame("Munchkin"));
    }

    @Test
    public void findNonexistentGameReturnsNull() {
        Assertions.assertNull(
                rental.findGame("Uno"),
                "Searching for a nonexistent game should return null"
        );
    }
}
