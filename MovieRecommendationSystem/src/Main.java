
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class 
Main {

    static Scanner input = new Scanner(System.in);
    static MovieLinkedList movieList = new MovieLinkedList();

    public static void main(String[] args) {

        // Add some sample movies
        movieList.addMovie(new Movie(
                1, "Inception", "Sci-Fi", "English", 8.8));

        movieList.addMovie(new Movie(
                2, "The Dark Knight", "Action", "English", 9.0));

        movieList.addMovie(new Movie(
                3, "The Matrix", "Action", "English", 8.7));

        movieList.addMovie(new Movie(
                4, "Interstellar", "Sci-Fi", "English", 8.7));

        movieList.addMovie(new Movie(
                5, "Parasite", "Thriller", "Korean", 8.5));

        if (args.length > 0 && "--console".equals(args[0])) {
            runConsole();
            return;
        }

        SwingUtilities.invokeLater(() -> new MovieRecommendationGUI(movieList).setVisible(true));
    }

    private static void runConsole() {
        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   MOVIE RECOMMENDATION SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Movie");
            System.out.println("2. Display All Movies");
            System.out.println("3. Search Movie by Title");
            System.out.println("4. Search Movie by Genre");
            System.out.println("5. Recommend Movies");
            System.out.println("6. Sort Movies by Rating");
            System.out.println("7. Update Movie");
            System.out.println("8. Delete Movie");
            System.out.println("9. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1 -> addMovie();

                case 2 -> movieList.displayMovies();

                case 3 -> {
                    System.out.print("Enter movie title: ");
                    String title = input.nextLine();
                    movieList.searchByTitle(title);
                }

                case 4 -> {
                    System.out.print("Enter genre: ");
                    String genre = input.nextLine();
                    movieList.searchByGenre(genre);
                }

                case 5 -> recommendMovies();

                case 6 -> {
                    movieList.sortByRating();
                    movieList.displayMovies();
                }

                case 7 -> updateMovie();

                case 8 -> deleteMovie();

                case 9 -> System.out.println("Application closed.");

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 9);

        input.close();
    }

    // Read integer safely
    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Read rating between 0 and 10
    static double readRating() {
        while (true) {
            try {
                System.out.print("Enter rating (0-10): ");
                double rating = Double.parseDouble(input.nextLine());

                if (rating >= 0 && rating <= 10) {
                    return rating;
                }

                System.out.println("Rating must be between 0 and 10.");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid rating.");
            }
        }
    }

    // Add movie
    static void addMovie() {
        int id = readInt("Enter movie ID: ");

        System.out.print("Enter movie title: ");
        String title = input.nextLine();

        System.out.print("Enter genre: ");
        String genre = input.nextLine();

        System.out.print("Enter language: ");
        String language = input.nextLine();

        double rating = readRating();

        if (title.trim().isEmpty() ||
                genre.trim().isEmpty() ||
                language.trim().isEmpty()) {
            System.out.println("Movie details cannot be empty.");
            return;
        }

        Movie movie = new Movie(
                id, title, genre, language, rating);

        if (movieList.addMovie(movie)) {
            System.out.println("Movie added successfully.");
        } else {
            System.out.println("Movie ID already exists.");
        }
    }

    // Recommend movies
    static void recommendMovies() {
        System.out.print("Enter preferred genre: ");
        String genre = input.nextLine();

        double rating = readRating();

        System.out.print("Enter preferred language (or press Enter for any): ");
        String language = input.nextLine();

        // ArrayList stores user preferences
        ArrayList<String> preferences = new ArrayList<>();
        preferences.add(genre);
        preferences.add(language);

        System.out.println("\nRecommended Movies:");

        movieList.recommendMovies(
                preferences.get(0),
                rating,
                preferences.get(1));
    }

    // Update movie
    static void updateMovie() {
        int id = readInt("Enter movie ID to update: ");

        System.out.print("Enter new title: ");
        String title = input.nextLine();

        System.out.print("Enter new genre: ");
        String genre = input.nextLine();

        System.out.print("Enter new language: ");
        String language = input.nextLine();

        double rating = readRating();

        if (title.trim().isEmpty() ||
                genre.trim().isEmpty() ||
                language.trim().isEmpty()) {
            System.out.println("Details cannot be empty.");
            return;
        }

        if (movieList.updateMovie(
                id, title, genre, language, rating)) {
            System.out.println("Movie updated successfully.");
        } else {
            System.out.println("Movie ID not found.");
        }
    }

    // Delete movie
    static void deleteMovie() {
        int id = readInt("Enter movie ID to delete: ");

        if (movieList.deleteMovie(id)) {
            System.out.println("Movie deleted successfully.");
        } else {
            System.out.println("Movie ID not found.");
        }
    }
}