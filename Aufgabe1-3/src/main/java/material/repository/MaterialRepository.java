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
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Repository for loading materials from a file or API.
 *
 * GOOD: Proper error handling for file I/O issues and JAXB unmarshalling problems.
 */
public class MaterialRepository {
    private static final String FILE_PATH = "Aufgabe1-3/resources/materialData.xml";
    Path materialPath = Paths.get(FILE_PATH);
    List<Material> materials = new ArrayList<>();

    /**
     * NOTE: Loads materials from an XML file or API.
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
     * NOTE: Returns a material based on its material class.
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
     * NOTE: Unmarshals materials from an XML stream.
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
