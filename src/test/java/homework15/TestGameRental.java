package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestGameRental {

    @Test
    public void addGame() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(game, rental.findGame("Munchkin"));
    }

    @Test
    public void addNullGame() {
        GameRental rental = new GameRental();
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.addGame(null);},
                "Adding null game should throw IllegalArgumentException");
    }

    @Test
    public void addDuplicateGame() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        BoardGame duplicateGame = new BoardGame("Munchkin", 12, 1500);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.addGame(duplicateGame);},
                "Adding duplicate game should throw IllegalArgumentException");

    }

    @Test
    public void findGamePass() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(game, rental.findGame("Munchkin"));
    }

    @Test
    public void findNullGame() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(null, rental.findGame("Uno"));
    }

    @Test
    public void rentGamePass() {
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
    public void rentGameException() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.rentGame("Uno", 15);},
                "текст");
    }

    @Test
    public void rentGameNotAllowed() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertFalse(rental.rentGame("Munchkin", 9));
    }

    @Test
    public void rentGameRentedYet() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        game.setRented(true);
        Assertions.assertFalse(rental.rentGame("Munchkin", 15));
    }

    @Test
    public void returnGamePass() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        game.setRented(true);
        Assertions.assertTrue(rental.returnGame("Munchkin"));
        Assertions.assertFalse(game.isRented(),"Game should become available after return"
        );
    }

    @Test
    public void returnGameMiss() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertFalse(rental.returnGame("Uno"));
    }

    @Test
    public void returnGameNotRent() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        game.setRented(false);
        Assertions.assertFalse(rental.returnGame("Munchkin"));
    }

    @Test
    public void calculateCostPass() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertEquals(10500, rental.calculateCost("Munchkin", 7));
    }

    @Test
    public void calculateCostException() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.calculateCost("Uno", 15);},
                "текст");
    }

    @Test
    public void calculateCostNegativeDaysException() {
        GameRental rental = new GameRental();
        BoardGame game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {rental.calculateCost("Munchkin", -2);},
                "текст");
    }

    @Test
    public void resetPass() {
        GameRental rental = new GameRental();
        BoardGame firstGame = new BoardGame("Munchkin", 12, 1500);
        BoardGame secondGame = new BoardGame("Uno", 7, 700);
        rental.addGame(firstGame);
        rental.addGame(secondGame);
        firstGame.setRented(true);
        secondGame.setRented(true);
        rental.reset();
        Assertions.assertFalse(firstGame.isRented());
        Assertions.assertFalse(secondGame.isRented());
    }
}
