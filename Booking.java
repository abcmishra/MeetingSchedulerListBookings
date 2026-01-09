import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Booking {
    private final String bookingID;
    private final String roomId;
    private final String organiserID;
    private final List<String> participants;
    private final Instant starTime;
    private final Instant endTime;
    private final BookingStatus status;
    private final Instant createdAt;

    public Booking(String bookingID,String organiserID,String roomId,List<String>participants,Instant starTime,Instant endTime,Instant createdAt){
        this.roomId=roomId;
        this.bookingID= UUID.randomUUID().toString();
        this.organiserID=organiserID;
        this.participants = new ArrayList<>();
        this.starTime=starTime;
        this.endTime=endTime;
        this.status=BookingStatus.CONFIRMED;
        this.createdAt=Instant.now();

    }

    public String getBookingID() {
        return bookingID;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getOrganiserID() {
        return organiserID;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public Instant getStarTime() {
        return starTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
