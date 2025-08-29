package strategy;

import model.Room;
import model.RoomState;

import java.time.LocalTime;

public interface AccessStrategy {
    boolean canAccess(Room room, RoomState state, LocalTime currentTime);
}
