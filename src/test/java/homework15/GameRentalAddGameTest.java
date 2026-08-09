package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameRentalAddGameTest {


    @Test
    public void addedGameCanBeFoundByTitle() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(game, rental.findGame("Munchkin"));
    }

    @Test
    public void addNullGameThrowsException() {
        GameRental rental = new GameRental();
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.addGame(null);},
                "Adding null game should throw IllegalArgumentException");
    }

    @Test
    public void addDuplicateGameThrowsException() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        BoardGame duplicateGame = new BoardGame("Munchkin", 12, 1500);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.addGame(duplicateGame);},
                "Adding duplicate game should throw IllegalArgumentException");

    }
}
