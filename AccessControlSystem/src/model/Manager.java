package model;

import strategy.AccessStrategy;
import strategy.ManagerAccessStrategy;
import java.time.LocalTime;

public class Manager extends User {
    private final AccessStrategy accessStrategy = new ManagerAccessStrategy();

    public Manager(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return accessStrategy.canAccess(room, state, currentTime);
    }
    
    @Override
public String getRoleName() {
    return "manager";
}
}
