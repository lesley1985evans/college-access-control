package strategy;

import model.Room;
import model.RoomState;
import model.RoomType;
import java.time.LocalTime;

public class CleanerAccessStrategy implements AccessStrategy {
    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        if (state == RoomState.EMERGENCY) return false;

        boolean morningShift = currentTime.isAfter(LocalTime.of(5, 30)) && currentTime.isBefore(LocalTime.of(10, 30));
        boolean eveningShift = currentTime.isAfter(LocalTime.of(17, 30)) && currentTime.isBefore(LocalTime.of(22, 30));

        return (morningShift || eveningShift) && room.getType() != RoomType.SECURE_ROOM;
    }
}
