package model;

import strategy.AccessStrategy;
import strategy.EmergencyResponderAccessStrategy;
import java.time.LocalTime;

public class EmergencyResponder extends User {
    private final AccessStrategy accessStrategy = new EmergencyResponderAccessStrategy();

    public EmergencyResponder(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return accessStrategy.canAccess(room, state, currentTime);
    }
    @Override
public String getRoleName() {
    return "emergency";
}
}
