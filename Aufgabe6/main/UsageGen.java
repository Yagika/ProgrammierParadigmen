package main;

/**
 * A generic interface representing the usage of a room with a specific type of size and usage classification.
 * This interface is designed to work with different types of rooms where the size is a number and the usage type
 * can be switched dynamically.
 * <p>
 * Invariants:
 * - A room can either be a storage type or another usage type, which can be switched.
 * - The size of the room is represented by a numerical value of type T (e.g., Integer, Float, etc.).
 * <p>
 * Methods:
 * - `isStorage()`: Determines if the room is of storage type.
 * - `getSize()`: Returns the size of the room as an object of type T (which extends `Number`).
 * - `switchType()`: Switches the usage type of the room and returns the updated room usage.
 *
 * @param <T> The type of the size value (extends `Number`). This could be Integer, Float, etc.
 * @param <X> The type of the usage that extends this interface. It represents the specific room usage type.
 */
public interface UsageGen<T extends Number, X extends UsageGen> {

    boolean isStorage();

    T getSize();

    X switchType();
}

