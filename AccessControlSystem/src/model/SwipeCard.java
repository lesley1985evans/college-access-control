package model;

/**
 * Represents a user's swipe card used for room access.
 */
public class SwipeCard {
    private final String cardId;
    private boolean active;

    public SwipeCard(String cardId) {
        this.cardId = cardId;
        this.active = true;
    }

    public String getCardId() {
        return cardId;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    @Override
    public String toString() {
        return cardId + (active ? " [Active]" : " [Inactive]");
    }
}
