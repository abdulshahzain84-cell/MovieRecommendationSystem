
public class Movie {
    private int id;
    private String title;
    private String genre;
    private String language;
    private double rating;

    public Movie(int id, String title, String genre,
                 String language, double rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getLanguage() {
        return language;
    }

    public double getRating() {
        return rating;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void display() {
        System.out.println("----------------------------");
        System.out.println("ID       : " + id);
        System.out.println("Title    : " + title);
        System.out.println("Genre    : " + genre);
        System.out.println("Language : " + language);
        System.out.println("Rating   : " + rating);
    }

    public void setId(int id) {
        this.id = id;
    }
}
