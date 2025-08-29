package strategy;

import model.Room;
import model.RoomState;
import model.RoomType;

import java.time.LocalTime;

public class StaffAccessStrategy implements AccessStrategy {
    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        if (state == RoomState.EMERGENCY) return false;

        RoomType type = room.getType();
        if (type == RoomType.LECTURE_HALL ||
            type == RoomType.TEACHING_ROOM ||
            type == RoomType.STAFF_ROOM) {
            return currentTime.isAfter(LocalTime.of(5, 30)) &&
                   currentTime.isBefore(LocalTime.of(23, 59));
        }

        return false;
    }
}
