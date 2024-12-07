package main;

public class StorageUsage implements Usage {
    private final float storageArea;

    public StorageUsage(float storageArea) {
        this.storageArea = storageArea;
    }

    public float getStorageArea() {
        return storageArea;
    }

    @Override
    public int getWorkPlaces() {
        return 0;
    }
}
