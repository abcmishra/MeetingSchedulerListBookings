import java.util.List;

public interface BookingRepository {
    List<Booking> findByRoom(String roomId,BookingQuery query);
    List<Booking> findByUser(String userId, BookingQuery query);
    List<Booking> findByTImeRange(BookingQuery query);
}
