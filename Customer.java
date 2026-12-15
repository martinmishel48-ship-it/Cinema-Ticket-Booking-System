package Shows;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Customer extends User {

    private int cvv;
    private String cardHolder;
    private boolean active;   // حالة الدخول الخاصة بالـ Customer
    private Map<Integer, List<String>> bookings = new HashMap<>();

    public Customer(String username, String password, int cvv, String cardHolder) {
        super(username, password);
        this.cvv = cvv;
        this.cardHolder = cardHolder;
    }

    // بيستخدم signup بتاعة User للفحوصات وحجز اليوزرنيم، وبعدين يعمل Customer
    public static Customer createAccount(String username, String password,
                                         int cvv, String cardHolder) {
        if (User.signup(username, password) == null) {
            return null;   // الرسالة اتطبعت من signup
        }
        return new Customer(username, password, cvv, cardHolder);
    }

    @Override
    public boolean login(String user, String pass) {
        boolean ok = super.login(user, pass);
        if (ok) active = true;
        return ok;
    }

    @Override
    public void logout() {
        super.logout();
        active = false;
    }

    public boolean isLoggedIn() {
        return active;
    }

    // بيحجز أول كرسي فاضي في الشو
    public boolean book(int showId) {
        if (!active) {
            System.out.println("Please login first");
            return false;
        }
        Shows show = Shows.findById(showId);
        if (show == null) {
            System.out.println("Show not found");
            return false;
        }
        for (Seats seat : show.getSeats()) {
            if (!seat.isBooked()) {
                seat.setBooked(true);
                bookings.computeIfAbsent(showId, k -> new ArrayList<>())
                        .add(seat.getSeatId());
                System.out.println(getUsername() + " booked seat "
                        + seat.getSeatId() + " in show " + showId);
                return true;
            }
        }
        System.out.println("No available seats in show " + showId);
        return false;
    }

    // بيلغي كرسي العميل ده بس
    public boolean cancel(int showId, String seatId) {
        if (!active) {
            System.out.println("Please login first");
            return false;
        }
        List<String> mySeats = bookings.get(showId);
        if (mySeats == null || !mySeats.contains(seatId)) {
            System.out.println("You have no booking for seat " + seatId
                    + " in show " + showId);
            return false;
        }
        Shows show = Shows.findById(showId);
        if (show != null) {
            for (Seats seat : show.getSeats()) {
                if (seat.getSeatId().equals(seatId)) {
                    seat.setBooked(false);
                    break;
                }
            }
        }
        mySeats.remove(seatId);
        if (mySeats.isEmpty()) bookings.remove(showId);
        System.out.println("Booking cancelled for seat " + seatId);
        return true;
    }
}

