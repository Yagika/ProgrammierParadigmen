package src.main.java.material.repository;

import src.main.java.material.model.Material;
import src.main.java.material.exception.MaterialLoadException;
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

    /**
     * Lädt Materialien aus einer XML-Datei oder von der API
     * @return Liste von Materialien
     * @throws MaterialLoadException
     */
    public List<Material> loadMaterialList() throws MaterialLoadException, JAXBException {
        System.out.println("XML-Datei gefunden und wird eingelesen: " + materialPath.toAbsolutePath());
        if(Files.exists(materialPath)){
            try (InputStream xmlStream = new FileInputStream(materialPath.toFile())) {
                // Lesen des Datei-Inhalts
                return unmarshalMaterials(xmlStream);
            } catch (IOException e) {
                System.out.println("Datei nicht gefunden oder konnte nicht gelesen werden!");
                throw new MaterialLoadException(e.getMessage());
            }
        } else {
            System.out.println("Datei nicht gefunden oder konnte nicht gelesen werden!");
            return new ArrayList<>();
        }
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
