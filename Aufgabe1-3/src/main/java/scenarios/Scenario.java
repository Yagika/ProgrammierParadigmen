package src.main.java.scenarios;

public abstract class  Scenario {
    public abstract String getName();

    //Construction Costs and Emissions

    //Costs
    public abstract int getConstructionCosts();
    abstract int calculateShellConstructionCosts();
    abstract int calculateFinishingConstructionCosts();

    //Emissions
    public abstract int getConstructionEmissions();
    abstract int calculateShellConstructionEmissions();
    abstract int calculateFinishingConstructionEmissions();


    //Renovations
    public abstract int getRenovationCosts();
    public abstract int getRenovationEmissions();
    public abstract int getNegativeCO2EmissionsFromReuse();
    public abstract int getSatisfactionIncrease();


    // Operating Costs
    public abstract int getOperatingEnergyConsumption();


    // Other Metrics
    public abstract int getNumberOfResidents();
    public abstract int getLifetime();


    // Demolition
    public abstract int getNegativeEmissionsFromDemolitionReuse();
    public abstract int getDemolitionCosts();
    public abstract int getDemolitionEmissions();


    // Satisfaction
    public abstract int getInitialResidentSatisfaction();
    public abstract int getAverageSatisfactionDeclinePerYear();


}
