package homework15;

import java.util.ArrayList;

public class BoardGame {

    private String titleGame;
    private int minAgeOfPlayer;
    private int dailyRentalPrice;
    private boolean isRented;

    public void setRented(boolean rented) {
        isRented = rented;
    }


    public boolean isRented() {
        return isRented;
    }

    public BoardGame(String titleGame, int minAgeOfPlayer, int dailyRentalPrice) {

        if (titleGame == null ||
                titleGame.isEmpty() ||
                minAgeOfPlayer < 0 ||
                dailyRentalPrice <= 0) {
            throw new IllegalArgumentException();
        }

        this.titleGame = titleGame;
        this.minAgeOfPlayer = minAgeOfPlayer;
        this.dailyRentalPrice = dailyRentalPrice;
    }

    public String getTitleGame() {
        return titleGame;
    }

    public int getMinAgeOfPlayer() {
        return minAgeOfPlayer;
    }

    public int getDailyRentalPrice() {
        return dailyRentalPrice;
    }

    public boolean canBeRentedBy(int age) {
            return age >= minAgeOfPlayer;
        }


}
