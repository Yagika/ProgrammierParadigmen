package src.main.java.material.repository;

import src.main.java.material.model.MaterialClass;

import java.util.HashMap;
import java.util.Map;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: PROZEDURAL
 * <p>
 * Maps the name of a material class to the corresponding enum value.
 * <p>
 * GOOD: The map provides a simple way to map material names to their enum values.
 * BAD: The material name mappings are hardcoded, which makes it error-prone and difficult to update as new materials are added.
 * ERROR: The method mapNameToClass may return null if the name doesn't exist in the map, potentially causing null pointer exceptions.
 * SOLUTION: The mapNameToClass method should throw an exception or return an Optional to handle missing values more gracefully.
 */
public class MaterialClassMapper {
    private static final Map<String, MaterialClass> nameToClassMap = new HashMap<>();

    // NOTE: Static block to initialize the map with material names and their corresponding classes
    static {
        nameToClassMap.put("Beton", MaterialClass.BETON);
        nameToClassMap.put("Stahl", MaterialClass.STAHL);
        nameToClassMap.put("Doppelglas", MaterialClass.DOPPELGLAS);
        nameToClassMap.put("Dreifachglas", MaterialClass.DREIFACHGLAS);
        nameToClassMap.put("Holz", MaterialClass.HOLZ);
        nameToClassMap.put("Ziegel", MaterialClass.ZIEGEL);
        nameToClassMap.put("Dämmung", MaterialClass.DAEMMUNG);
        nameToClassMap.put("Fensterrahmen", MaterialClass.FENSTERRAHMEN);
        nameToClassMap.put("Gipskartonplatten", MaterialClass.GIPSKARTONPLATTEN);
        nameToClassMap.put("Fliesen", MaterialClass.FLIESEN);
        nameToClassMap.put("Dachziegel", MaterialClass.DACHZIEGEL);
        nameToClassMap.put("Sanitäreinrichtungen", MaterialClass.SANITAERANLAGEN);
        nameToClassMap.put("Verkabelung", MaterialClass.VERKABELUNG);
        nameToClassMap.put("Wasserleitung", MaterialClass.WASSERLEITUNG);
        nameToClassMap.put("Putz", MaterialClass.PUTZ);
        nameToClassMap.put("Laminatboden", MaterialClass.LAMINATBODEN);
        nameToClassMap.put("Holzboden", MaterialClass.HOLZBODEN);
        nameToClassMap.put("Außenputz", MaterialClass.AUSSENPUTZ);
        nameToClassMap.put("Farbe", MaterialClass.FARBE);
        nameToClassMap.put("Dichtungen", MaterialClass.DICHTUNGEN);
    }

    /**
     * Maps a material name to its corresponding MaterialClass enum.
     * <p>
     * PRECONDITION: The input 'name' must be a non-null string.
     * POSTCONDITION: The method returns a valid MaterialClass associated with the name, or throws an IllegalArgumentException if not found.
     *
     * @return the matching MaterialClass if the name exists in the map, or null if the name is not found.
     */
    public static MaterialClass mapNameToClass(String name) {
        return nameToClassMap.get(name);
    }
}
