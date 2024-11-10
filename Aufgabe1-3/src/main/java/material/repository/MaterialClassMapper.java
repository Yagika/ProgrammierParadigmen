package src.main.java.material.repository;

import src.main.java.material.model.MaterialClass;

import java.util.HashMap;
import java.util.Map;

/**
 * STYLE: PROZEDURAL
 * <p>
 * Maps the name of a material class to the corresponding enum value.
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
     * NOTE: Maps a material name to its corresponding MaterialClass enum.
     *
     * @return the matching MaterialClass if the name exists in the map, or null if the name is not found.
     */
    public static MaterialClass mapNameToClass(String name) {
        return nameToClassMap.get(name);
    }
}
