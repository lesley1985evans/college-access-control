package model;

import strategy.AccessStrategy;
import strategy.StaffAccessStrategy;

import java.time.LocalTime;

public class Staff extends User {
    private final AccessStrategy accessStrategy = new StaffAccessStrategy();

    public Staff(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return accessStrategy.canAccess(room, state, currentTime);
    }
    @Override
public String getRoleName() {
    return "Staff";
}
}
