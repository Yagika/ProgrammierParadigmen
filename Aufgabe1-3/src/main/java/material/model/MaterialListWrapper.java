package src.main.java.material.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.List;

/**
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Wrapper class for the list of materials.
 * <p>
 * This class serves as a container (or wrapper) for holding a list of Material objects, primarily for purposes of XML marshalling/unmarshalling.
 * It uses annotations from the Java Architecture for XML Binding (JAXB) to map the XML structure to Java objects.
 */
@XmlRootElement(name = "materials")
public class MaterialListWrapper {

    private List<Material> materials;  // NOTE: the list of materials

    /**
     * NOTE: Returns the list of Material objects.
     *
     * @return a list of Material objects.
     * <p>
     * PRECONDITION: The list of materials is initialized and can't be null.
     * POSTCONDITION: The list of materials is returned as is.
     */
    @XmlElement(name = "material")
    public List<Material> getMaterials() {
        return materials;
    }

    /**
     * NOTE: Sets the list of Material objects.
     *
     * @param materials the list of Material objects to be wrapped.
     * <p>
     * PRECONDITION: The 'materials' parameter must be a valid list and not null.
     * POSTCONDITION: The list is assigned to the 'materials' field.
     */
    public void setMaterials(List<Material> materials) {
        this.materials = materials;
    }
}
