import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryBookingRepository implements BookingRepository {

    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();

    @Override
    public List<Booking> findByRoom(String roomId, BookingQuery query) {
        return bookings.values()
                .stream()
                .filter(b -> b.getRoomId().equals(roomId))
                .filter(b -> withinRange(b, query))
                .sorted(Comparator.comparing(Booking::getStartTime))
                .skip(query.getOffset())
                .limit(query.getLimit())
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findByUser(String userId, BookingQuery query) {
        return bookings.values()
                .stream()
                .filter(b -> b.getOrganizerId().equals(userId)
                        || b.getParticipants().contains(userId))
                .filter(b -> withinRange(b, query))
                .sorted(Comparator.comparing(Booking::getStartTime))
                .skip(query.getOffset())
                .limit(query.getLimit())
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findByTimeRange(BookingQuery query) {
        return bookings.values()
                .stream()
                .filter(b -> withinRange(b, query))
                .sorted(Comparator.comparing(Booking::getStartTime))
                .skip(query.getOffset())
                .limit(query.getLimit())
                .collect(Collectors.toList());
    }

    private boolean withinRange(Booking b, BookingQuery q) {
        return (q.getFrom() == null || !b.getEndTime().isBefore(q.getFrom())) &&
                (q.getTo() == null || !b.getStartTime().isAfter(q.getTo()));
    }

    // helper for test data
    public void save(Booking booking) {
        bookings.put(booking.getBookingId(), booking);
    }
}
