package src.main.java.material.exception;
/**
 * STYLE: OBJECT-ORIENTED
 *
 * Exception class used to indicate issues when loading materials.
 *
 * GOOD: The class provides constructors for both error messages and more detailed exceptions with a cause.
 */
public class MaterialLoadException extends Exception {
    /**
     * NOTE: Constructs a MaterialLoadException with the specified detail message.
     *
     * @param message the detail message that provides more information about the error.
     */
    public MaterialLoadException(String message) {
        super(message);
    }
    /**
     * NOTE: Constructs a MaterialLoadException with the specified detail message and cause.
     *
     * @param message the detail message explaining the error.
     * @param cause the cause of the exception (can be another throwable that triggered this exception).
     */
    public MaterialLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}