package src.main.java.scenarios;

public abstract class  Scenario {
    public abstract String getName();
    public abstract void initiate();

    //Construction Costs and Emissions
    public abstract int getConstructionCosts();
    public abstract int getConstructionEmissions();



    //Renovations
    public abstract int getRenovationCosts();
    public abstract int getRenovationEmissions();
    public abstract int getSatisfactionIncrease();
    public abstract int getRenovationWaste();


    // Operating Costs
    public abstract int getOperatingEmissions();
    public abstract int getOperatingCosts();


    // Other Metrics
    public abstract int getNumberOfResidents();
    public abstract int getLifetime();


    // Demolition
    public abstract int getDemolitionCosts();
    public abstract int getDemolitionEmissions();
    public abstract int getDemolitionWaste();



    // Satisfaction
    public abstract int getInitialResidentSatisfaction();
    public abstract int getAverageSatisfactionDeclinePerYear();


}
