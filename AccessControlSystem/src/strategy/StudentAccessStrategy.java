package strategy;

import model.Room;
import model.RoomState;
import model.RoomType;

import java.time.LocalTime;

public class StudentAccessStrategy implements AccessStrategy {
    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        if (state == RoomState.EMERGENCY) return false;

        if (room.getType() == RoomType.LECTURE_HALL || room.getType() == RoomType.TEACHING_ROOM) {
            return currentTime.isAfter(LocalTime.of(8, 30)) &&
                   currentTime.isBefore(LocalTime.of(22, 0));
        }

        return false;
    }
}
