package Shows;
import java.util.ArrayList;
/** The admin: manages movies, halls and shows,date,price, and reads the reports. */
public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    public String getRole() { return "ADMIN"; }

    public String toFileLine() { return "ADMIN;" + username + ";" + password; }

    public Movies addMovie(String name) { return Movies.addMovie(name); }
    public void deleteMovie(int movieId) { Movies.deleteMovie(movieId); }

    public Hall addHall(int rows, int cols) { return Shows.addHall(rows, cols); }
    public void updateHall(int hallId, int rows, int cols) { Shows.updateHall(hallId, rows, cols); }
    public void deleteHall(int hallId) { Shows.deleteHall(hallId); }

    public Shows addShow(int movieId, int hallId, String date, String time, double price) {
        return Shows.addShow(movieId, hallId, date, time, price);
    }
    public void updateShow(int showId, String date, String time, double price) {
        Shows.updateShow(showId, date, time, price);
    }
    public void deleteShow(int showId) { Shows.deleteShow(showId); }

    public void markUsed(int bookingId) { Shows.markUsed(bookingId); }

    public ArrayList<Booking> bookingReport(String movie, String showId, String date) {
        return Shows.filterBookings(movie, showId, date);
    }
    public double revenue(String fromDate, String toDate) { return Shows.revenue(fromDate, toDate); }
    public ArrayList<String> popularMovies() { return Shows.popularMovies(); }
}
