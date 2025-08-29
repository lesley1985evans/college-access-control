package model;

import strategy.AccessStrategy;
import strategy.CleanerAccessStrategy;
import java.time.LocalTime;

public class Cleaner extends User {
    private final AccessStrategy accessStrategy = new CleanerAccessStrategy();

    public Cleaner(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return accessStrategy.canAccess(room, state, currentTime);
    }
    @Override
public String getRoleName() {
    return "cleaner";
}
}



