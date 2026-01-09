public class MeetingRoom {
    private final String roomId;
    private final String buildingId;
    private  final int floor;
    private final int building;

    public MeetingRoom(String roomId,String buildingId,int floor,int building){
        this.roomId=roomId;
        this.buildingId=buildingId;
        this.floor=floor;
        this.building=building;
    }

    public String getBuildingId() {
        return buildingId;
    }

    public int getFloor() {
        return floor;
    }

    public int getBuilding() {
        return building;
    }

    public String getRoomId(){
        return roomId;
    }

}
