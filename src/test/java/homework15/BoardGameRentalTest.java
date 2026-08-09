package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BoardGameRentalTest {

    @Test
    public void canBeRentedByCustomerOfAllowedAge() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        BoardGame game = new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice);
        Assertions.assertTrue(game.canBeRentedBy(12));
    }

    @Test
    public void cannotBeRentedByUnderageCustomer() {
        String titleGame = "Munchkin";
        int minAgeOfPlayer = 12;
        int dailyRentalPrice = 1500;

        BoardGame game = new BoardGame (titleGame, minAgeOfPlayer, dailyRentalPrice);
        Assertions.assertFalse(game.canBeRentedBy(10));
    }

}
