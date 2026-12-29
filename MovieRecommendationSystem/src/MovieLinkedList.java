
public class MovieLinkedList {

    private static class Node {
        Movie movie;
        Node next;

        Node(Movie movie) {
            this.movie = movie;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    // Check whether movie ID already exists
    public boolean idExists(int id) {
        Node current = head;

        while (current != null) {
            if (current.movie.getId() == id) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    // Add movie - O(1) with tail pointer
    public boolean addMovie(Movie movie) {
        if (idExists(movie.getId())) {
            return false;
        }

        Node newNode = new Node(movie);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        return true;
    }

    // Display all movies
    public void displayMovies() {
        if (head == null) {
            System.out.println("No movies available.");
            return;
        }

        Node current = head;

        while (current != null) {
            current.movie.display();
            current = current.next;
        }
    }

    // Search movie by title
    public void searchByTitle(String title) {
        Node current = head;
        boolean found = false;

        while (current != null) {
            if (current.movie.getTitle()
                    .toLowerCase().contains(title.toLowerCase())) {
                current.movie.display();
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("Movie not found.");
        }
    }

    // Search movies by genre
    public void searchByGenre(String genre) {
        Node current = head;
        boolean found = false;

        while (current != null) {
            if (current.movie.getGenre()
                    .equalsIgnoreCase(genre)) {
                current.movie.display();
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No movies found in this genre.");
        }
    }

    // Recommend movies based on preferences
    public void recommendMovies(String genre,
                                double minRating,
                                String language) {
        Node current = head;
        boolean found = false;

        while (current != null) {
            Movie movie = current.movie;

            boolean genreMatch =
                    movie.getGenre().equalsIgnoreCase(genre);

            boolean ratingMatch =
                    movie.getRating() >= minRating;

            boolean languageMatch =
                    language.isEmpty() ||
                    movie.getLanguage().equalsIgnoreCase(language);

            if (genreMatch && ratingMatch && languageMatch) {
                movie.display();
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No matching recommendations found.");
        }
    }

    // Update movie information using ID
    public boolean updateMovie(int id, String title,
                               String genre, String language,
                               double rating) {
        Node current = head;

        while (current != null) {
            if (current.movie.getId() == id) {
                current.movie.setTitle(title);
                current.movie.setGenre(genre);
                current.movie.setLanguage(language);
                current.movie.setRating(rating);
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Delete movie using ID
    public boolean deleteMovie(int id) {
        if (head == null) {
            return false;
        }

        if (head.movie.getId() == id) {
            head = head.next;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.movie.getId() == id) {
                if (current.next == tail) {
                    tail = current;
                }

                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Sort movies by rating using Merge Sort
    public void sortByRating() {
        head = mergeSort(head);

        tail = head;

        if (tail != null) {
            while (tail.next != null) {
                tail = tail.next;
            }
        }

        System.out.println("Movies sorted by rating (highest first).");
    }

    private Node mergeSort(Node node) {
        if (node == null || node.next == null) {
            return node;
        }

        Node middle = getMiddle(node);
        Node secondHalf = middle.next;
        middle.next = null;

        Node left = mergeSort(node);
        Node right = mergeSort(secondHalf);

        return merge(left, right);
    }

    private Node getMiddle(Node node) {
        Node slow = node;
        Node fast = node.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    private Node merge(Node left, Node right) {
        Node dummy = new Node(null);
        Node current = dummy;

        while (left != null && right != null) {
            if (left.movie.getRating() >=
                    right.movie.getRating()) {
                current.next = left;
                left = left.next;
            } else {
                current.next = right;
                right = right.next;
            }

            current = current.next;
        }

        if (left != null) {
            current.next = left;
        } else {
            current.next = right;
        }

        return dummy.next;
    }
}