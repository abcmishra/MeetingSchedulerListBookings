import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class MeetingRoomSchedulerMain {

    public static void main(String[] args) {

        // Repository
        InMemoryBookingRepository bookingRepository = new InMemoryBookingRepository();

        // Service
        BookingQueryService bookingQueryService =
                new BookingQueryService(bookingRepository);

        // Controller
        BookingController bookingController =
                new BookingController(bookingQueryService);

        // Seed sample data
        seedBookings(bookingRepository);

        // ---- Use Case 1: List bookings for a room ----
        System.out.println("Bookings for Room R1:");
        List<Booking> roomBookings = bookingController.listBookings(
                "R1",
                null,
                Instant.now().minus(1, ChronoUnit.DAYS),
                Instant.now().plus(1, ChronoUnit.DAYS),
                10,
                0
        );
        roomBookings.forEach(System.out::println);

        // ---- Use Case 2: List bookings for a user ----
        System.out.println("\nBookings for User U2:");
        List<Booking> userBookings = bookingController.listBookings(
                null,
                "U2",
                null,
                null,
                10,
                0
        );
        userBookings.forEach(System.out::println);

        // ---- Use Case 3: List bookings in a time range ----
        System.out.println("\nBookings in next 2 hours:");
        List<Booking> timeBookings = bookingController.listBookings(
                null,
                null,
                Instant.now(),
                Instant.now().plus(2, ChronoUnit.HOURS),
                10,
                0
        );
        timeBookings.forEach(System.out::println);
    }

    private static void seedBookings(InMemoryBookingRepository repository) {

        repository.save(new Booking(
                "R1",
                "U1",
                List.of("U2", "U3"),
                Instant.now().plus(30, ChronoUnit.MINUTES),
                Instant.now().plus(90, ChronoUnit.MINUTES)
        ));

        repository.save(new Booking(
                "R1",
                "U2",
                List.of("U1"),
                Instant.now().plus(2, ChronoUnit.HOURS),
                Instant.now().plus(3, ChronoUnit.HOURS)
        ));

        repository.save(new Booking(
                "R2",
                "U3",
                List.of("U1", "U2"),
                Instant.now().minus(1, ChronoUnit.HOURS),
                Instant.now().plus(30, ChronoUnit.MINUTES)
        ));
    }
}
