package src.main.java.material.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.List;

/**
 * Wrapper class for the list of materials.
 */
@XmlRootElement(name = "materials")
public class MaterialListWrapper {

    private List<Material> materials;

    @XmlElement(name = "material")
    public List<Material> getMaterials() {
        return materials;
    }

    public void setMaterials(List<Material> materials) {
        this.materials = materials;
    }
}
