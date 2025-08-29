package model;

import strategy.AccessStrategy;
import strategy.StudentAccessStrategy;

import java.time.LocalTime;

public class Student extends User {
    private final AccessStrategy accessStrategy = new StudentAccessStrategy();

    public Student(String name, SwipeCard card) {
        super(name, card);
    }

    @Override
    public boolean canAccess(Room room, RoomState state, LocalTime currentTime) {
        return accessStrategy.canAccess(room, state, currentTime);
    }
    @Override
public String getRoleName() {
    return "student";
}
}
