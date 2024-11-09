package src.main.java.material.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
/**
 * STYLE: OBJECT-ORIENTED
 *
 * Represents a material. Used for unmarshalling XML data.
 *
 * GOOD: This class encapsulates a material with its properties. Each instance of Material
 * is responsible for its own data, and the class has high cohesion.
 *
 * INVARIANT: A Material must always have an ID, a name, and a valid
 * material class. Price, production emissions, and demolition emissions
 * should also be reasonable.
 */
@XmlRootElement(name = "material")
public class Material {

    private int id; // NOTE: Material ID, must be unique and positive
    private String name;// NOTE: Name of the material, cannot be null or empty
    private double price;// NOTE: Price of the material, must be non-negative
    private double productionEmissions; // NOTE: Production emissions, must be non-negative
    private double demolitionEmissions; // NOTE: Demolition emissions, must be non-negative
    private MaterialClass materialClass; // NOTE: Material classification, cannot be null

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Default constructor required by JAXB for unmarshalling XML data.
     *
     * INVARIANT: This constructor ensures that the Material object is
     * correctly instantiated. All attributes are later set through
     * getters and setters.
     *
     * GOOD: A no-arg constructor is often required when libraries
     * like JAXB create objects via reflection.
     */
    public Material() {
        // NOTE: No-arg constructor required by JAXB
    }
    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Returns the ID of the material.
     * @return the ID of the material, must be positive.
     *
     * PRECONDITION: The ID has been set and is positive.
     * POSTCONDITION: Returns the ID of the material.
     */
    @XmlElement(name = "id")
    public int getId() {
        return id;
    }
    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Sets the ID of the material.
     * @param id the ID of the material, must be positive.
     *
     * ERROR: If a negative ID is provided, the system could become inconsistent.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Returns the name of the material.
     * @return the name of the material, cannot be null or empty.
     *
     * PRECONDITION: The name has been set and is not empty.
     * POSTCONDITION: Returns the name of the material.
     */
    @XmlElement(name = "name")
    public String getName() {
        return name;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Sets the name of the material.
     * @param name the name of the material, cannot be null or empty.
     *
     * ERROR: A null or empty name would make the material invalid.
     *
     * BAD: method doesn't validate the length of the string ( " " might pass as valid)
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Returns the price of the material.
     * @return the price of the material, must be non-negative.
     *
     * PRECONDITION: The price has been set and is non-negative.
     * POSTCONDITION: Returns the price of the material.
     */
    @XmlElement(name = "price")
    public double getPrice() {
        return price;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Sets the price of the material.
     * @param price the price of the material, must be non-negative.
     *
     * ERROR: A negative price would be incorrect and disrupt the data flow.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Returns the production emissions of the material.
     * @return the production emissions of the material, must be non-negative.
     *
     * PRECONDITION: The production emissions have been set and are non-negative.
     * POSTCONDITION: Returns the material's production emissions.
     */
    @XmlElement(name = "productionEmissions")
    public double getProductionEmissions() {
        return productionEmissions;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Sets the production emissions of the material.
     * @param productionEmissions the production emissions of the material, must be non-negative.
     *
     * ERROR: Negative emissions make no sense and must be avoided.
     */
    public void setProductionEmissions(double productionEmissions) {
        this.productionEmissions = productionEmissions;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Returns the demolition emissions of the material.
     * @return the demolition emissions of the material, must be non-negative.
     *
     * PRECONDITION: The demolition emissions have been set and are non-negative.
     * POSTCONDITION: Returns the demolition emissions of the material.
     */
    @XmlElement(name = "demolitionEmissions")
    public double getDemolitionEmissions() {
        return demolitionEmissions;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Sets the demolition emissions of the material.
     * @param demolitionEmissions the demolition emissions of the material, must be non-negative.
     *
     * ERROR: Negative demolition emissions make no sense and would lead to inconsistent data.
     */
    public void setDemolitionEmissions(double demolitionEmissions) {
        this.demolitionEmissions = demolitionEmissions;
    }

    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Returns the material class of the material.
     * @return the material class of the material, cannot be null.
     *
     * PRECONDITION: The material class has been set.
     * POSTCONDITION: Returns the material class.
     */
    public MaterialClass getMaterialClass() {
        return materialClass;
    }
    /**
     * STYLE: OBJECT-ORIENTED
     *
     * Sets the material class of the material.
     * @param materialClass the material class of the material, cannot be null.
     *
     * ERROR: A null material class would be incorrect and invalidate the material.
     */
    public void setMaterialClass(MaterialClass materialClass) {
        this.materialClass = materialClass;
    }
}
