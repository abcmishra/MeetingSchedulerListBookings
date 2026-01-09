import java.util.List;

public class BookingQueryService {

    private final BookingRepository bookingRepository;

    public BookingQueryService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> listBookings(BookingQuery query) {
        if (query.getRoomId() != null) {
            return bookingRepository.findByRoom(query.getRoomId(), query);
        }
        if (query.getUserId() != null) {
            return bookingRepository.findByUser(query.getUserId(), query);
        }
        return bookingRepository.findByTimeRange(query);
    }
}
