import java.time.Instant;
import java.util.List;

public class BookingController {

    private final BookingQueryService bookingQueryService;

    public BookingController(BookingQueryService bookingQueryService) {
        this.bookingQueryService = bookingQueryService;
    }

    public List<Booking> listBookings(
            String roomId,
            String userId,
            Instant from,
            Instant to,
            int limit,
            int offset) {

        BookingQuery query = new BookingQuery();
        query.setRoomId(roomId);
        query.setUserId(userId);
        query.setFrom(from);
        query.setTo(to);
        query.setLimit(limit);
        query.setOffset(offset);

        return bookingQueryService.listBookings(query);
    }
}
