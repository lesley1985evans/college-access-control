package model;

import strategy.AccessStrategy;
import strategy.VisitorAccessStrategy;
import java.time.LocalTime;

public class Visitor extends User {
    private final AccessStrategy accessStrategy = new VisitorAccessStrategy();

    public Visitor(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return accessStrategy.canAccess(room, state, currentTime);
    }
    @Override
public String getRoleName() {
    return "visitor";
}
}
