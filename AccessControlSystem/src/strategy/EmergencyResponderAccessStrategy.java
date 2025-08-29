package strategy;

import model.Room;
import model.RoomState;
import java.time.LocalTime;

public class EmergencyResponderAccessStrategy implements AccessStrategy {
    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return state == RoomState.EMERGENCY;
    }
}
