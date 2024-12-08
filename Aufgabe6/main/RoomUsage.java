package main;

public interface RoomUsage<T> {
    String getUsageType(); // Liefert die Art der Nutzung (z. B. "Office" oder "Storage")
    T getSize();
}