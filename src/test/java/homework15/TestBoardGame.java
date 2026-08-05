package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestBoardGame {

    @Test
    public void createValidBoardGameTest() {
         String titleGame = "Munchkin";
         int minAgeOfPlayer = 12;
         int dailyRentalPrice = 1500;

        BoardGame game = new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice);

        Assertions.assertEquals("Munchkin", game.getTitleGame(), "Title expected Munchkin");
        Assertions.assertEquals(12, game.getMinAgeOfPlayer(), "A minimum player age is expected 12");
        Assertions.assertEquals(1500, game.getDailyRentalPrice(), "Expected rental price 1500");
        Assertions.assertFalse(game.isRented());
    }

    @Test
    public void createInvalidBoardGameWithNullTest() {
        String titleGame = null;
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Title game is null");
    }

    @Test
    public void createInvalidBoardGameWithEmptyTest() {
        String titleGame = "";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Title game is empty");

    }

    @Test
    public void createInvalidBoardGameWithLessZeroAgeTest() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = -1;
        int dailyRentalPrice = 1500;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Minimum age of player less than 0");

    }

    @Test
    public void createInvalidBoardGameWithLessZeroRentalTest() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 0;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Daily rental price is 0");
    }

    @Test
    public void canBeRentedByTest() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        BoardGame game = new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice);
        Assertions.assertTrue(game.canBeRentedBy(12));
    }

    @Test
    public void canNotBeRentedByTest() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        BoardGame game = new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice);
        Assertions.assertFalse(game.canBeRentedBy(10));
    }

}
