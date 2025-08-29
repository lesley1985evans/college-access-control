package model;

import java.time.LocalTime;

/**
 * Abstract base class for all users
 */
public abstract class User {
    protected String name;
    protected SwipeCard card;

    public User(String name, SwipeCard card) {
        this.name = name;
        this.card = card;
    }

    public String getName() {
        return name;
    }

    public SwipeCard getCard() {
        return card;
    }
    public String getRoleName() {
    return "user";
}

    /**
     * Determines if the user can access a given room at the current time.
     * Strategy pattern will override this per role.
     */
    public abstract boolean canAccess(Room room, RoomState state, LocalTime currentTime);

    @Override
    public String toString() {
        return name + " [" + card.getCardId() + "]";
    }
}

