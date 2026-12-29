public class Movie {
    public static void main(String[] args) {
        Main.main(args);
    }

    private int id;
    private String title;
    private String genre;
    private String language;
    private double rating;

    public Movie(int id, String title, String genre, String language, double rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Title: %s | Genre: %s | Language: %s | Rating: %.1f",
                id, title, genre, language, rating);
    }
}