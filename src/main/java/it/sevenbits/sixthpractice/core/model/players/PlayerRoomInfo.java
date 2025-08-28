package it.sevenbits.sixthpractice.core.model.players;

/**
 * Player room information model
 */
public class PlayerRoomInfo {
    private final String roomId;
    private final boolean isOwner;

    /**
     * Constructor
     * @param roomId id of the room
     * @param isOwner is the player owner
     */
    public PlayerRoomInfo(final String roomId, final boolean isOwner) {
        this.roomId = roomId;
        this.isOwner = isOwner;
    }

    public String getRoomId() {
        return roomId;
    }

    public boolean isOwner() {
        return isOwner;
    }
}
