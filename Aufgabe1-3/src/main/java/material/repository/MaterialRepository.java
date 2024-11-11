package src.main.java.material.repository;

import src.main.java.material.model.Material;
import src.main.java.material.exception.MaterialLoadException;
import src.main.java.material.model.MaterialClass;
import src.main.java.material.model.MaterialListWrapper;

import javax.xml.bind.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Repository for loading materials from a file or API.
 * <p>
 * GOOD: Proper error handling for file I/O issues and JAXB unmarshalling problems.
 * BAD: The path to the file is hardcoded, making it less flexible if the file location changes.
 * ERROR: If the XML format is incorrect or the file is not available, it may result in exceptions.
 * SOLUTION: Consider adding fallback mechanisms or configurable paths for better flexibility.
 */
public class MaterialRepository {
    private static final String FILE_PATH = "Aufgabe1-3/resources/materialData.xml";
    Path materialPath = Paths.get(FILE_PATH);
    List<Material> materials = new ArrayList<>();

    /**
     * Loads materials from an XML file or API.
     * <p>
     * PRECONDITION: The file at the path specified in FILE_PATH must exist and be accessible.
     * POSTCONDITION: The method returns a list of materials loaded from the XML file. If loading fails, throws a MaterialLoadException.
     *
     * @return List of materials
     * @throws MaterialLoadException if the materials cannot be loaded
     */
    public List<Material> loadMaterialList() throws MaterialLoadException {
        if (Files.exists(materialPath)) {
            try (InputStream xmlStream = new FileInputStream(materialPath.toFile())) {
                // NOTE: Reads file contents and calls a helper function to unmarshal materials.
                materials = unmarshalMaterials(xmlStream);
                return materials;
            } catch (IOException e) {
                System.out.println("Datei nicht gefunden oder konnte nicht gelesen werden!");
                throw new MaterialLoadException(e.getMessage());
            } catch (JAXBException e) {
                System.out.println("Fehler beim Unmarshalling der Materialien!");
                throw new MaterialLoadException(e.getMessage());
            }
        } else {
            System.out.println("Datei nicht gefunden oder konnte nicht gelesen werden!");
            return new ArrayList<>();
        }
    }

    /**
     * Returns a material based on its material class.
     * <p>
     * PRECONDITION: The `materialClass` parameter must not be null. The materials list must be loaded before this method is called.
     * POSTCONDITION: If a matching material is found, it is returned. Otherwise, `null` is returned.
     *
     * @param materialClass the material class
     * @return the material
     */
    public Material getMaterialByClass(MaterialClass materialClass) {
        if (materials.isEmpty()) {
            try {
                materials = loadMaterialList();
            } catch (MaterialLoadException e) {
                System.out.println("Materialien konnten nicht geladen werden: " + e.getMessage());
            }
        }
        for (int i = 0; i < materials.size(); i++) {
            Material material = materials.get(i);
            if (material.getMaterialClass() == materialClass) {
                return material;
            }
        }
        return null;
    }

    /**
     * Unmarshals materials from an XML stream.
     * <p>
     * PRECONDITION: The input `xmlStream` must be a valid stream of XML data.
     * POSTCONDITION: The method returns a list of materials unmarshalled from the XML stream.
     *
     * @param xmlStream the XML stream
     * @return List of materials
     * @throws JAXBException if unmarshalling fails
     */
    List<Material> unmarshalMaterials(InputStream xmlStream) throws JAXBException {
        //NOTE: Creating JAXBContext and Unmarshaller.
        JAXBContext context = JAXBContext.newInstance(MaterialListWrapper.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        //NOTE: Properly unmarshalling the XML stream into a MaterialListWrapper object.
        MaterialListWrapper wrapper = (MaterialListWrapper) unmarshaller.unmarshal(xmlStream);

        List<Material> materials = wrapper.getMaterials();

        for (int i = 0; i < materials.size(); i++) {
            Material material = materials.get(i);
            material.setMaterialClass(MaterialClassMapper.mapNameToClass(material.getName()));
        }
        //NOTE: Returns the list of materials.
        return materials;
    }
}
