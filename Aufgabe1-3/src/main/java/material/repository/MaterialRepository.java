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

public class MaterialRepository {
    private static final String FILE_PATH = "Aufgabe1-3/resources/materialData.xml";
    Path materialPath = Paths.get(FILE_PATH);
    List<Material> materials = new ArrayList<>();

    /**
     * Lädt Materialien aus einer XML-Datei oder von der API
     * @return Liste von Materialien
     * @throws MaterialLoadException wenn die Materialien nicht geladen werden können
     */
    public List<Material> loadMaterialList() throws MaterialLoadException {
        if(Files.exists(materialPath)){
            try (InputStream xmlStream = new FileInputStream(materialPath.toFile())) {
                // Lesen des Datei-Inhalts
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

    public Material getMaterialByClass(MaterialClass materialClass) {
        if (materials.isEmpty()) {
            try {
                materials = loadMaterialList();
            } catch (MaterialLoadException e) {
                System.out.println("Materialien konnten nicht geladen werden: " + e.getMessage());
                //TODO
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

    public List<Material> unmarshalMaterials(InputStream xmlStream) throws JAXBException{
            // Erstellen des JAXBContext und Unmarshaller
            JAXBContext context = JAXBContext.newInstance(MaterialListWrapper.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            // Unmarshalling des XML-Streams in MaterialListWrapper
            MaterialListWrapper wrapper = (MaterialListWrapper) unmarshaller.unmarshal(xmlStream);

            List<Material> materials = wrapper.getMaterials();

        for (int i = 0; i < materials.size(); i++) {
            Material material = materials.get(i);
            material.setMaterialClass(MaterialClassMapper.mapNameToClass(material.getName()));
        }
            // Rückgabe der Material-Liste
            return materials;
    }
}
