package strategy;

import model.Room;
import model.RoomState;
import model.RoomType;
import java.time.LocalTime;

public class VisitorAccessStrategy implements AccessStrategy {
    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        if (state == RoomState.EMERGENCY) return false;

        return room.getType() == RoomType.LECTURE_HALL &&
                currentTime.isAfter(LocalTime.of(8, 30)) &&
                currentTime.isBefore(LocalTime.of(22, 0));
    }
}
