package homework15;

import java.util.ArrayList;

public class GameRental {

    private ArrayList<BoardGame> catalog = new ArrayList<>();

    public void addGame(BoardGame game) {
        if (game == null) {
            throw new IllegalArgumentException();
        }
        for (BoardGame existingGame : catalog) {
            String title = existingGame.getTitleGame();
            if (title.equals(game.getTitleGame())) {
                throw new IllegalArgumentException();
            }
        }
        catalog.add(game);
    }

    public BoardGame findGame(String titleGame) {
        for (BoardGame game : catalog) {
            if (game.getTitleGame().equals(titleGame)) {
                return game;
            }
        }
        return null;
    }

    public boolean rentGame(String name, int customerAge) {
        BoardGame game = findGame(name);
        if (game == null) {
            throw new IllegalArgumentException();
        }
        if (!game.canBeRentedBy(customerAge)) {
            return false;
        }
        if (game.isRented()) {
            return false;
        }
        game.setRented(true);
        return true;
    }

    public boolean returnGame(String name) {
        BoardGame game = findGame(name);
        if (game == null) {
            return false;
        }
        if (game.isRented()) {
            game.setRented(false);
            return true;
        }
     return false;
}

    public int calculateCost(String name, int days) {
        BoardGame game = findGame(name);
        if (game == null) {
            throw new IllegalArgumentException();
        }
        if (days <= 0) {
            throw new IllegalArgumentException();
        }
        return days * game.getDailyRentalPrice();
    }

    public void reset() {
        for (BoardGame game : catalog) {
            game.setRented(false);
        }
    }


}

