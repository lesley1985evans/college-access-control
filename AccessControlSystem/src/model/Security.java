package model;

import java.time.LocalTime;

public class Security extends User {
    public Security(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return true; // Security has full access all the time
    }
    @Override
public String getRoleName() {
    return "security";
}
}
