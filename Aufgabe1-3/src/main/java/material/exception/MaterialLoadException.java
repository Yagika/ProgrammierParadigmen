package src.main.java.material.exception;

public class MaterialLoadException extends Exception {
    public MaterialLoadException(String message) {
        super(message);
    }

    public MaterialLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}