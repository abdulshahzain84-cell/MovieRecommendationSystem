import java.util.ArrayList;
import java.util.List;

public class MovieLinkedList {
    public static void main(String[] args) {
        Main.main(args);
    }

    private static class Node {
        Movie movie;
        Node next;

        Node(Movie movie) {
            this.movie = movie;
        }
    }

    private Node head;

    public List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        Node current = head;
        while (current != null) {
            movies.add(current.movie);
            current = current.next;
        }
        return movies;
    }

    public boolean addMovie(Movie movie) {
        if (findById(movie.getId()) != null) {
            return false;
        }

        Node newNode = new Node(movie);
        if (head == null) {
            head = newNode;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        return true;
    }

    public void displayMovies() {
        if (head == null) {
            System.out.println("No movies available.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.movie);
            current = current.next;
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        Node current = head;

        while (current != null) {
            if (current.movie.getTitle().equalsIgnoreCase(title.trim())) {
                System.out.println(current.movie);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No movie found with that title.");
        }
    }

    public void searchByGenre(String genre) {
        boolean found = false;
        Node current = head;

        while (current != null) {
            if (current.movie.getGenre().equalsIgnoreCase(genre.trim())) {
                System.out.println(current.movie);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No movies found in that genre.");
        }
    }

    public void recommendMovies(String genre, double rating, String language) {
        boolean found = false;
        Node current = head;
        String preferredGenre = genre == null ? "" : genre.trim();
        String preferredLanguage = language == null ? "" : language.trim();

        while (current != null) {
            Movie movie = current.movie;
            boolean genreMatches = preferredGenre.isEmpty()
                    || movie.getGenre().equalsIgnoreCase(preferredGenre);
            boolean languageMatches = preferredLanguage.isEmpty()
                    || movie.getLanguage().equalsIgnoreCase(preferredLanguage);

            if (genreMatches && languageMatches && movie.getRating() >= rating) {
                System.out.println(movie);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No matching movies found.");
        }
    }

    public void sortByRating() {
        if (head == null || head.next == null) {
            return;
        }

        for (Node end = null; end != head; ) {
            Node current = head;
            boolean swapped = false;

            while (current.next != end) {
                if (current.movie.getRating() < current.next.movie.getRating()) {
                    Movie temp = current.movie;
                    current.movie = current.next.movie;
                    current.next.movie = temp;
                    swapped = true;
                }
                current = current.next;
            }
            end = current;

            if (!swapped) {
                break;
            }
        }
    }

    public boolean updateMovie(int id, String title, String genre,
                               String language, double rating) {
        Movie movie = findById(id);
        if (movie == null) {
            return false;
        }

        movie.setTitle(title);
        movie.setGenre(genre);
        movie.setLanguage(language);
        movie.setRating(rating);
        return true;
    }

    public boolean deleteMovie(int id) {
        if (head == null) {
            return false;
        }

        if (head.movie.getId() == id) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.movie.getId() == id) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    private Movie findById(int id) {
        Node current = head;
        while (current != null) {
            if (current.movie.getId() == id) {
                return current.movie;
            }
            current = current.next;
        }
        return null;
    }
}