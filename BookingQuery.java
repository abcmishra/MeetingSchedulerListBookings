import java.time.Instant;

public class BookingQuery {
    private String roomId;
    private String userId;
    private Instant from;
    private Instant to;
    private int limit=20;
    private int offset=0;

    public BookingQuery(String roomId,String userId,Instant from,Instant to){
        this.roomId=roomId;
        this.userId=userId;
        this.from=from;
        this.to=to;
    }

    public void setRoomId(String roomId){
        this.roomId=roomId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Instant getFrom() {
        return from;
    }

    public Instant getTo() {
        return to;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setFrom(Instant from) {
        this.from = from;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public void setTo(Instant to) {
        this.to = to;
    }

}
