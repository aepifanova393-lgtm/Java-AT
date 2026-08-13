package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameRentalAddGameTest {

    private GameRental rental;

    @BeforeEach
    public void setUp() {
        rental = new GameRental();
    }

    @Test
    public void addedGameCanBeFoundByTitle() {
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(game, rental.findGame("Munchkin"));
    }

    @Test
    public void addNullGameThrowsException() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.addGame(null);},
                "Adding null game should throw IllegalArgumentException");
    }

    @Test
    public void addDuplicateGameThrowsException() {
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        BoardGame duplicateGame = new BoardGame("Munchkin", 12, 1500);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.addGame(duplicateGame);},
                "Adding duplicate game should throw IllegalArgumentException");

    }
}
