package src.main.java.material.model;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Represents different types of materials used in construction.
 * This enum serves as a type-safe way to categorize construction materials, ensuring that only valid material types can
 * be used in the system.
 * <p>
 * GOOD: The use of Enum allows for type safety, ensuring that only predefined materials can be selected and preventing
 * invalid material types from being used.
 * GOOD: The Enum structure makes the code more readable and maintainable by providing clear, consistent material categories.
 * BAD: If new material types are added frequently, maintaining this enum could become cumbersome as it requires manual
 * updates and redeployments.
 * <p>
 * ERROR: If a material type is mistakenly misspelled or an invalid material is referenced, the system might fail to
 * handle it properly since the enum does not offer an automatic error handling mechanism.
 * <p>
 * SOLUTION: Consider adding methods or attributes to each enum constant, which could simplify extending the enum in the
 * future. Furthermore, introduce error handling or fallback logic for cases where the enum might be used incorrectly.
 */
public enum MaterialClass {
    BETON,
    STAHL,
    DOPPELGLAS,
    DREIFACHGLAS,
    HOLZ,
    ZIEGEL,
    DAEMMUNG,
    FENSTERRAHMEN,
    GIPSKARTONPLATTEN,
    FLIESEN,
    DACHZIEGEL,
    SANITAERANLAGEN,
    VERKABELUNG,
    WASSERLEITUNG,
    PUTZ,
    LAMINATBODEN,
    HOLZBODEN,
    AUSSENPUTZ,
    FARBE,
    DICHTUNGEN
}
