package src.main.java.material.exception;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Exception class for errors when loading materials.
 * Extends `Exception` for custom error handling during material loading failures.
 * <p>
 * GOOD: Provides constructors for error messages and optional cause.
 * BAD: Limited functionality—does not include material-specific details or error codes.
 * <p>
 * ERROR: Must be caught and handled to prevent program failure.
 * SOLUTION: Consider adding more context, such as material ID or name.
 */
public class MaterialLoadException extends Exception {
    /**
     * Constructs a MaterialLoadException with the specified detail message.
     * <p>
     * PRECONDITION: The message must describe the error clearly.
     * POSTCONDITION: A MaterialLoadException is created with the provided message.
     *
     * @param message the detail message that provides more information about the error.
     */
    public MaterialLoadException(String message) {
        super(message);
    }

    /**
     * Constructs a MaterialLoadException with the specified detail message and cause.
     * <p>
     * PRECONDITION: The message must explain the error, and cause must be a valid Throwable.
     * POSTCONDITION: Exception is created with the message and cause for detailed error handling.
     *
     * @param message the detail message explaining the error.
     * @param cause   the cause of the exception (can be another throwable that triggered this exception).
     */
    public MaterialLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}