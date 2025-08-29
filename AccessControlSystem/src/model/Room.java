package model;

public class Room {

    private String buildingCode;
    private int floor;
    private int number;
    private RoomType type;
    private RoomState state;

    public Room(String buildingCode, int floor, int number, RoomType type) {
        this.buildingCode = buildingCode;
        this.floor = floor;
        this.number = number;
        this.type = type;
        this.state = RoomState.NORMAL; // Default state
    }

    public String getBuildingCode() {
        return buildingCode;
    }

    public int getFloor() {
        return floor;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getType() {
        return type;
    }

    public void setType(RoomType type) {
        this.type = type;
    }

    public RoomState getState() {
        return state;
    }

    public void setState(RoomState state) {
        this.state = state;
    }

    public String getFullRoomCode() {
        return buildingCode + floor + number;
    }

    @Override
    public String toString() {
        return getFullRoomCode() + " (" + type + ") - " + state;
    }
}
