package src.main.java.material.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * Represents a material. Used for unmarshalling XML data.
 * STYLE: OBJECT-ORIENTED
 */
@XmlRootElement(name = "material")
public class Material {

    private int id;
    private String name;
    private double price;
    private double productionEmissions;
    private double demolitionEmissions;
    private MaterialClass materialClass;

    public Material() {
        // No-arg constructor required by JAXB
    }

    @XmlElement(name = "id")
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @XmlElement(name = "name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @XmlElement(name = "price")
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @XmlElement(name = "productionEmissions")
    public double getProductionEmissions() {
        return productionEmissions;
    }

    public void setProductionEmissions(double productionEmissions) {
        this.productionEmissions = productionEmissions;
    }

    @XmlElement(name = "demolitionEmissions")
    public double getDemolitionEmissions() {
        return demolitionEmissions;
    }

    public void setDemolitionEmissions(double demolitionEmissions) {
        this.demolitionEmissions = demolitionEmissions;
    }

    public MaterialClass getMaterialClass() {
        return materialClass;
    }

    public void setMaterialClass(MaterialClass materialClass) {
        this.materialClass = materialClass;
    }
}
