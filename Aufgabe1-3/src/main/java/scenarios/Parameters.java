package src.main.java.scenarios;

public class Parameters {
    private int numberOfResidents = 50;
    private int constructionCosts;
    private int constructionEmissions;
    private int renovationCosts;
    private int renovationEmissions;
    private int renovationWaste;
    private int operatingEmissions;
    private int operatingCosts;
    private int lifetime;
    private int demolitionCosts;
    private int demolitionEmissions;
    private int demolitionWaste;
    private int initialResidentSatisfaction;
    private int averageSatisfactionDeclinePerYear;
    private int satisfactionIncrease;
    private int renovationCycle;
    private int renovationStdDev;

    public Parameters(
            int numberOfResidents,
            int constructionCosts,
            int constructionEmissions,
            int renovationCosts,
            int renovationEmissions,
            int renovationWaste,
            int operatingEmissions,
            int operatingCosts,
            int demolitionCosts,
            int demolitionEmissions,
            int demolitionWaste) {
        this.numberOfResidents = numberOfResidents;
        this.constructionCosts = constructionCosts * numberOfResidents;
        this.constructionEmissions = constructionEmissions * numberOfResidents;
        this.renovationCosts = renovationCosts * numberOfResidents;
        this.renovationEmissions = renovationEmissions * numberOfResidents;
        this.renovationWaste = renovationWaste * numberOfResidents;
        this.operatingEmissions = operatingEmissions * numberOfResidents;
        this.operatingCosts = operatingCosts * numberOfResidents;
        this.demolitionCosts = demolitionCosts * numberOfResidents;
        this.demolitionEmissions = demolitionEmissions * numberOfResidents;
        this.demolitionWaste = demolitionWaste * numberOfResidents;
    }

    public void setLifetime(int lifetime) {
        this.lifetime = lifetime;
    }

    public void setInitialResidentSatisfaction(int initialResidentSatisfaction) {
        this.initialResidentSatisfaction = initialResidentSatisfaction;
    }

    public void setAverageSatisfactionDeclinePerYear(int averageSatisfactionDeclinePerYear) {
        this.averageSatisfactionDeclinePerYear = averageSatisfactionDeclinePerYear;
    }

    public void setSatisfactionIncrease(int satisfactionIncrease) {
        this.satisfactionIncrease = satisfactionIncrease;
    }

    public void setRenovationCycle(int renovationCycle) {
        this.renovationCycle = renovationCycle;
    }

    public void setRenovationStdDev(int renovationStdDev) {
        this.renovationStdDev = renovationStdDev;
    }

    public int getNumberOfResidents() {
        return numberOfResidents;
    }

    public int getConstructionCosts() {
        return constructionCosts;
    }

    public int getConstructionEmissions() {
        return constructionEmissions;
    }

    public int getRenovationCosts() {
        return renovationCosts;
    }

    public int getRenovationEmissions() {
        return renovationEmissions;
    }

    public int getRenovationWaste() {
        return renovationWaste;
    }

    public int getOperatingEmissions() {
        return operatingEmissions;
    }

    public int getOperatingCosts() {
        return operatingCosts;
    }

    public int getLifetime() {
        return lifetime;
    }

    public int getDemolitionCosts() {
        return demolitionCosts;
    }

    public int getDemolitionEmissions() {
        return demolitionEmissions;
    }

    public int getDemolitionWaste() {
        return demolitionWaste;
    }

    public int getInitialResidentSatisfaction() {
        return initialResidentSatisfaction;
    }

    public int getAverageSatisfactionDeclinePerYear() {
        return averageSatisfactionDeclinePerYear;
    }

    public int getSatisfactionIncrease() {
        return satisfactionIncrease;
    }

    public int getRenovationCycle() {
        return renovationCycle;
    }

    public int getRenovationStdDev() {
        return renovationStdDev;
    }
}
