package src.main.java.material.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.List;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Wrapper class for the list of materials.
 * <p>
 * This class serves as a container (or wrapper) for holding a list of Material objects, primarily for purposes of XML marshalling/unmarshalling.
 * It uses annotations from the Java Architecture for XML Binding (JAXB) to map the XML structure to Java objects.
 * <p>
 * GOOD: Simple and effective wrapper for a list of `Material` objects, providing easy XML serialization.
 * BAD: Assumes the list of materials is always non-null; needs validation or handling for null cases.
 * ERROR: If the list of materials is null when trying to access or set it, it might lead to `NullPointerException`.
 * SOLUTION: Validate the list for null values and ensure it's initialized before usage.
 */
@XmlRootElement(name = "materials")
public class MaterialListWrapper {

    private List<Material> materials;  // NOTE: the list of materials

    /**
     * Returns the list of Material objects.
     * <p>
     * PRECONDITION: The list of materials is initialized and can't be null.
     * POSTCONDITION: The list of materials is returned as is.
     *
     * @return a list of Material objects.
     */
    @XmlElement(name = "material")
    public List<Material> getMaterials() {
        return materials;
    }

    /**
     * Sets the list of Material objects.
     * <p>
     * PRECONDITION: The 'materials' parameter must be a valid list and not null.
     * POSTCONDITION: The list is assigned to the 'materials' field.
     *
     * @param materials the list of Material objects to be wrapped.
     */
    public void setMaterials(List<Material> materials) {
        this.materials = materials;
    }
}
