import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.function.Predicate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings({"serial", "this-escape"})
public class MovieRecommendationGUI extends JFrame {
    private final MovieLinkedList movieList;
    private final DefaultTableModel tableModel;
    private final JTable table;

    public MovieRecommendationGUI(MovieLinkedList movieList) {
        super("Movie Recommendation System");
        this.movieList = movieList;
        this.tableModel = new DefaultTableModel(
                new Object[] {"ID", "Title", "Genre", "Language", "Rating"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createToolbar(), BorderLayout.NORTH);
        refreshTable(movie -> true);
    }

    private JPanel createToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addButton(toolbar, "Add", this::addMovie);
        addButton(toolbar, "Update", this::updateMovie);
        addButton(toolbar, "Delete", this::deleteMovie);
        addButton(toolbar, "Search", this::searchMovies);
        addButton(toolbar, "Recommend", this::recommendMovies);
        addButton(toolbar, "Sort by rating", this::sortMovies);
        addButton(toolbar, "Show all", () -> refreshTable(movie -> true));
        return toolbar;
    }

    private void addButton(JPanel panel, String label, Runnable action) {
        JButton button = new JButton(label);
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void addMovie() {
        Movie movie = showMovieForm(null);
        if (movie == null) {
            return;
        }
        if (!movieList.addMovie(movie)) {
            showError("A movie with that ID already exists.");
            return;
        }
        refreshTable(movieItem -> true);
    }

    private void updateMovie() {
        Movie selected = getSelectedMovie();
        if (selected == null) {
            showError("Select a movie to update.");
            return;
        }

        Movie updated = showMovieForm(selected);
        if (updated != null) {
            movieList.updateMovie(selected.getId(), updated.getTitle(), updated.getGenre(),
                    updated.getLanguage(), updated.getRating());
            refreshTable(movieItem -> true);
        }
    }

    private void deleteMovie() {
        Movie selected = getSelectedMovie();
        if (selected == null) {
            showError("Select a movie to delete.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,
                "Delete \"" + selected.getTitle() + "\"?", "Confirm deletion",
                JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            movieList.deleteMovie(selected.getId());
            refreshTable(movieItem -> true);
        }
    }

    private void searchMovies() {
        JTextField query = new JTextField();
        Object[] options = {"Title", "Genre"};
        int type = JOptionPane.showOptionDialog(this, query, "Search movies",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (type == 0) {
            String title = query.getText().trim();
            refreshTable(movie -> movie.getTitle().equalsIgnoreCase(title));
        } else if (type == 1) {
            String genre = query.getText().trim();
            refreshTable(movie -> movie.getGenre().equalsIgnoreCase(genre));
        }
    }

    private void recommendMovies() {
        JTextField genre = new JTextField();
        JTextField minimumRating = new JTextField("0");
        JTextField language = new JTextField();
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Genre (optional):"));
        form.add(genre);
        form.add(new JLabel("Minimum rating (0-10):"));
        form.add(minimumRating);
        form.add(new JLabel("Language (optional):"));
        form.add(language);

        if (JOptionPane.showConfirmDialog(this, form, "Recommend movies",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            double rating = Double.parseDouble(minimumRating.getText().trim());
            if (!Double.isFinite(rating) || rating < 0 || rating > 10) {
                showError("Rating must be between 0 and 10.");
                return;
            }
            String preferredGenre = genre.getText().trim();
            String preferredLanguage = language.getText().trim();
            refreshTable(movie ->
                    (preferredGenre.isEmpty()
                            || movie.getGenre().equalsIgnoreCase(preferredGenre))
                    && (preferredLanguage.isEmpty()
                            || movie.getLanguage().equalsIgnoreCase(preferredLanguage))
                    && movie.getRating() >= rating);
        } catch (NumberFormatException exception) {
            showError("Enter a valid minimum rating.");
        }
    }

    private void sortMovies() {
        movieList.sortByRating();
        refreshTable(movie -> true);
    }

    private Movie showMovieForm(Movie existing) {
        JTextField id = new JTextField(existing == null ? "" : String.valueOf(existing.getId()));
        JTextField title = new JTextField(existing == null ? "" : existing.getTitle());
        JTextField genre = new JTextField(existing == null ? "" : existing.getGenre());
        JTextField language = new JTextField(existing == null ? "" : existing.getLanguage());
        JTextField rating = new JTextField(existing == null ? "" : String.valueOf(existing.getRating()));
        if (existing != null) {
            id.setEditable(false);
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("ID:"));
        form.add(id);
        form.add(new JLabel("Title:"));
        form.add(title);
        form.add(new JLabel("Genre:"));
        form.add(genre);
        form.add(new JLabel("Language:"));
        form.add(language);
        form.add(new JLabel("Rating (0-10):"));
        form.add(rating);

        if (JOptionPane.showConfirmDialog(this, form,
                existing == null ? "Add movie" : "Update movie",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return null;
        }

        try {
            int movieId = Integer.parseInt(id.getText().trim());
            double movieRating = Double.parseDouble(rating.getText().trim());
            if (title.getText().trim().isEmpty()
                    || genre.getText().trim().isEmpty()
                    || language.getText().trim().isEmpty()) {
                showError("Movie details cannot be empty.");
                return null;
            }
            if (!Double.isFinite(movieRating) || movieRating < 0 || movieRating > 10) {
                showError("Rating must be between 0 and 10.");
                return null;
            }
            return new Movie(movieId, title.getText().trim(), genre.getText().trim(),
                    language.getText().trim(), movieRating);
        } catch (NumberFormatException exception) {
            showError("Enter a valid movie ID and rating.");
            return null;
        }
    }

    private Movie getSelectedMovie() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        int id = ((Number) tableModel.getValueAt(selectedRow, 0)).intValue();
        for (Movie movie : movieList.getMovies()) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    private void refreshTable(Predicate<Movie> filter) {
        tableModel.setRowCount(0);
        List<Movie> movies = movieList.getMovies();
        for (Movie movie : movies) {
            if (filter.test(movie)) {
                tableModel.addRow(new Object[] {
                        movie.getId(), movie.getTitle(), movie.getGenre(),
                        movie.getLanguage(), movie.getRating()
                });
            }
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Movie system",
                JOptionPane.ERROR_MESSAGE);
    }
}
