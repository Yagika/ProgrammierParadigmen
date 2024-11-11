package src.main.java.material.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Represents a material. Used for unmarshalling XML data.
 * <p>
 * GOOD: This class encapsulates a material with its properties. Each instance of Material
 * is responsible for its own data, and the class has high cohesion.
 * BAD: The class does not perform validation on some fields such as ID, name, price, emissions.
 * These can potentially lead to incorrect or invalid data being set.
 * ERROR: A `null` or empty name, a negative price, or negative emissions would break the class's integrity and could lead to inconsistent or invalid state.
 * SOLUTION: Introduce validation logic within the setters for fields like `id`, `name`, `price`, `productionEmissions`, and `demolitionEmissions`.
 * Ensure that the material class is always set, and that these fields contain valid data before being assigned.
 * INVARIANT: A Material must always have an ID, a name, and a valid material class. Price, production emissions, and
 * demolition emissions should also be reasonable.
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
     * NOTE: Default constructor required by JAXB for unmarshalling XML data.
     * <p>
     * INVARIANT: This constructor ensures that the Material object is
     * correctly instantiated. All attributes are later set through
     * getters and setters.
     * <p>
     * GOOD: A no-arg constructor is often required when libraries
     * like JAXB create objects via reflection.
     */
    public Material() {
        // NOTE: No-arg constructor required by JAXB
    }

    /**
     * NOTE: Returns the ID of the material.
     * <p>
     * PRECONDITION: The ID has been set and is positive.
     * POSTCONDITION: Returns the ID of the material.
     *
     * @return the ID of the material, must be positive.
     */
    @XmlElement(name = "id")
    public int getId() {
        return id;
    }

    /**
     * NOTE: Sets the ID of the material.
     *
     * @param id the ID of the material, must be positive.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * NOTE: Returns the name of the material.
     * <p>
     * PRECONDITION: The name has been set and is not empty.
     * POSTCONDITION: Returns the name of the material.
     *
     * @return the name of the material, cannot be null or empty.
     */
    @XmlElement(name = "name")
    public String getName() {
        return name;
    }

    /**
     * NOTE: Sets the name of the material.
     * <p>
     * BAD: method doesn't validate the length of the string ( " " might pass as valid)
     * ERROR: A null or empty name would make the material invalid.
     *
     * @param name the name of the material, cannot be null or empty.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * NOTE: Returns the price of the material.
     * <p>
     * PRECONDITION: The price has been set and is non-negative.
     * POSTCONDITION: Returns the price of the material.
     *
     * @return the price of the material, must be non-negative.
     */
    @XmlElement(name = "price")
    public double getPrice() {
        return price;
    }

    /**
     * NOTE: Sets the price of the material.
     *
     * @param price the price of the material, must be non-negative.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * NOTE: Returns the production emissions of the material.
     * <p>
     * PRECONDITION: The production emissions have been set and are non-negative.
     * POSTCONDITION: Returns the material's production emissions.
     *
     * @return the production emissions of the material, must be non-negative.
     */
    @XmlElement(name = "productionEmissions")
    public double getProductionEmissions() {
        return productionEmissions;
    }

    /**
     * NOTE: Sets the production emissions of the material.
     *
     * @param productionEmissions the production emissions of the material, must be non-negative.
     */
    public void setProductionEmissions(double productionEmissions) {
        this.productionEmissions = productionEmissions;
    }

    /**
     * NOTE: Returns the demolition emissions of the material.
     * <p>
     * PRECONDITION: The demolition emissions have been set and are non-negative.
     * POSTCONDITION: Returns the demolition emissions of the material.
     *
     * @return the demolition emissions of the material, must be non-negative.
     */
    @XmlElement(name = "demolitionEmissions")
    public double getDemolitionEmissions() {
        return demolitionEmissions;
    }

    /**
     * NOTE: Sets the demolition emissions of the material.
     *
     * @param demolitionEmissions the demolition emissions of the material, must be non-negative.
     */
    public void setDemolitionEmissions(double demolitionEmissions) {
        this.demolitionEmissions = demolitionEmissions;
    }

    /**
     * NOTE: Returns the material class of the material.
     * <p>
     * PRECONDITION: The material class has been set.
     * POSTCONDITION: Returns the material class.
     *
     * @return the material class of the material, cannot be null.
     */
    public MaterialClass getMaterialClass() {
        return materialClass;
    }

    /**
     * NOTE: Sets the material class of the material.
     *
     * @param materialClass the material class of the material, cannot be null.
     */
    public void setMaterialClass(MaterialClass materialClass) {
        this.materialClass = materialClass;
    }
}
