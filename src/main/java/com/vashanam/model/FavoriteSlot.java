package com.vashanam.model;

public class FavoriteSlot {

    private int slotNumber;
    private int songId;

    public FavoriteSlot() {
    }

    public FavoriteSlot(int slotNumber, int songId) {
        this.slotNumber = slotNumber;
        this.songId = songId;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(int slotNumber) {
        this.slotNumber = slotNumber;
    }

    public int getSongId() {
        return songId;
    }

    public void setSongId(int songId) {
        this.songId = songId;
    }
}