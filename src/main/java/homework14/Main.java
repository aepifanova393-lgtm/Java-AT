package homework14;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Movie movie1 = new Movie("Interstellar", 8.7);
        Movie movie2 = new Movie("Shrek", 8.1);
        Movie movie3 = new Movie("Inseption", 8.8);
        Movie movie4 = new Movie("Venom", 6.6);

        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(movie1);
        movies.add(movie2);
        movies.add(movie3);
        movies.add(movie4);

        System.out.println("Before sort: " + movies);

        movies.sort(new MovieRatingComparator());

        System.out.println("After sort: " + movies);

    }


}
