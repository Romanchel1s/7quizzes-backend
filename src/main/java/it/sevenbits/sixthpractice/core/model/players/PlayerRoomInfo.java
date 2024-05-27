package it.sevenbits.sixthpractice.core.model.players;

public class PlayerRoomInfo {
    private final String roomId;
    private final boolean isOwner;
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
