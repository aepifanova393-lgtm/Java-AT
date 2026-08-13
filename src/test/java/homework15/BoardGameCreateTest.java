package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BoardGameCreateTest {

    @Test
    public void createBoardGameWithValidData() {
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
    public void createBoardGameWithNullTitle() {
        String titleGame = null;
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Title game is null");
    }

    @Test
    public void createBoardGameWithEmptyTitle() {
        String titleGame = "";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Title game is empty");

    }

    @Test
    public void createBoardGameWithNegativeMinAge() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = -1;
        int dailyRentalPrice = 1500;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Minimum age of player less than 0");

    }

    @Test
    public void createBoardGameWithZeroRentalPrice() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 0;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Daily rental price is 0");
    }

    @Test
    public void createBoardGameWithNegativeRentalPrice() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = -5;

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> { new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice); },
                "Daily rental price is 0");
    }

}
