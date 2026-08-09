package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class BoardGameRentalTest {

    private BoardGame game;

    @BeforeEach
    public void setUp() {
        game = new BoardGame("Munchkin", 12, 1500);
    }


    @ParameterizedTest
    @CsvSource({
            "12, true",
            "27, true",
            "11, false",
            "13, true",
            "5, false"
    })
    public void canBeRentedByCustomerOfAllowedAge(int age,  boolean expectedResult) {
        boolean actualResult = game.canBeRentedBy(age);
        Assertions.assertEquals(expectedResult, actualResult);
    }
}
