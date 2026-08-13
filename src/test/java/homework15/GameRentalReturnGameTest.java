package homework15;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class GameRentalReturnGameTest {

    private GameRental rental;
    private BoardGame game;

    @BeforeEach
    public void setUp() {
        rental = new GameRental();
        game = new BoardGame("Munchkin", 12, 1500);
        rental.addGame(game);
    }

    @ParameterizedTest
    @MethodSource("returnGameData")

    public void returnGameDependingOnRentalStatus (boolean rented, boolean expectedResult) {
        game.setRented(rented);

        boolean actualResult = rental.returnGame("Munchkin");

        Assertions.assertEquals(
                expectedResult,
                actualResult
        );
    }

    static Stream<Arguments> returnGameData() {
        return Stream.of(
                Arguments.of(true, true),
                Arguments.of(false, false)
        );
    }

    @Test
    public void returnNonexistentGame() {
        Assertions.assertFalse(
                rental.returnGame("Uno"),
                "Returning a nonexistent game should return false"
        );
    }

}
