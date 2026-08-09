package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameRentalResetTest {

    @Test
    public void resetMakesAllGamesAvailable() {
        GameRental rental = new GameRental();
        BoardGame firstGame = new BoardGame("Munchkin", 12, 1500);
        BoardGame secondGame = new BoardGame("Uno", 7, 700);
        rental.addGame(firstGame);
        rental.addGame(secondGame);
        firstGame.setRented(true);
        secondGame.setRented(true);
        rental.reset();
        Assertions.assertFalse(
                firstGame.isRented(),
                "Game should be available after reset"
        );
        Assertions.assertFalse(
                secondGame.isRented(),
                "Game should be available after reset"
        );
    }

}
