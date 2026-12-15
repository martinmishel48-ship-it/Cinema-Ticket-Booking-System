import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/** The admin: manages movies and their shows. */
public class Admin extends User {
    private static final ArrayList<Movies> movies = new ArrayList<>();
    private static final ArrayList<Shows> shows = new ArrayList<>();
    private static int nextMovieId = 1;

    public Admin(String username, String password) {
        super(username, password);
    }

    public String getRole() { return "ADMIN"; }

    public String toFileLine() { return "ADMIN;" + username + ";" + password; }

    public Movies addMovie(String name) {
        Movies movie = new Movies(name, nextMovieId++);
        movies.add(movie);
        return movie;
    }

    public void deleteMovie(int movieId) {
        Movies movie = findMovie(movieId);
        if (movie == null) {
            return;
        }

        movies.remove(movie);
        shows.removeAll(movie.shows);
    }

    public Shows addShow(int movieId, int hallId, String date, String time, int price) {
        Movies movie = findMovie(movieId);
        if (movie == null) {
            throw new IllegalArgumentException("Movie not found: " + movieId);
        }

        LocalDate showDate = LocalDate.parse(date);
        LocalTime showTime = LocalTime.parse(time);
        Shows show = new Shows(
            hallId,
            price,
            showTime.getMinute(),
            showTime.getHour(),
            showDate.getDayOfMonth(),
            showDate.getMonthValue(),
            showDate.getYear()
        );

        movie.shows.add(show);
        shows.add(show);
        return show;
    }

    public void updateShow(int showId, String date, String time, int price) {
        Shows show = findShow(showId);
        if (show == null) {
            throw new IllegalArgumentException("Show not found: " + showId);
        }

        LocalDate showDate = LocalDate.parse(date);
        LocalTime showTime = LocalTime.parse(time);
        show.setDate(showDate.getDayOfMonth(), showDate.getMonthValue(), showDate.getYear());
        show.setTime(showTime.getHour(), showTime.getMinute());
        show.setPrice(price);
    }

    public void deleteShow(int showId) {
        Shows show = findShow(showId);
        if (show == null) {
            return;
        }

        shows.remove(show);
        for (Movies movie : movies) {
            movie.shows.remove(show);
        }
    }

    private Movies findMovie(int movieId) {
        for (Movies movie : movies) {
            if (movie.getMovieID() == movieId) {
                return movie;
            }
        }
        return null;
    }

    private Shows findShow(int showId) {
        for (Shows show : shows) {
            if (show.getId() == showId) {
                return show;
            }
        }
        return null;
    }
}
