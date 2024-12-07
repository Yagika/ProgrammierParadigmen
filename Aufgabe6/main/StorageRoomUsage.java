package main;

public class StorageRoomUsage implements RoomUsage {
    private final float volume;

    public StorageRoomUsage(float volume) {
        if (volume < 0) throw new IllegalArgumentException("Volumen muss positiv sein.");
        this.volume = volume;
    }

    @Override
    public String getUsageType() {
        return "Storage";
    }

    public float getVolume() {
        return volume;
    }
}
