package test.java.scenarios;

import src.main.java.scenarios.EcologicalScenario;

//import org.junit.Assert;
//import org.junit.Test;
import src.main.java.scenarios.Scenario;

/**
 * This class is designed to test the functionality of the EcologicalScenario class.
 */
public class EcologicalScenarioTest {
    //@Test
   /* public void testEcologicalScenario(EcologicalScenario scenario) {
        scenario.initiate();
        //assertTrue(scenario.getNumberOfResidents() >= 40 && scenario.getNumberOfResidents() <= 60);
        int constructionCosts = scenario.getConstructionCosts();
        //assertTrue(constructionCosts >= 124350 && constructionCosts <= 125650);
*/
    /**
     * Main method where all tests are executed. It tests various functionalities of the EcologicalScenario class.
     */
    public static void main(String[] args) {
        EcologicalScenario scenario = new EcologicalScenario();
        scenario.initiate();

        testGetName(scenario);
        testGetConstructionCosts(scenario);
        testGetConstructionEmissions(scenario);
        testGetRenovationCosts(scenario);
        testGetRenovationEmissions(scenario);
        testGetSatisfactionIncrease(scenario);
        testGetRenovationWaste(scenario);
        testGetOperatingEmissions(scenario);
        testGetOperatingCosts(scenario);
        testGetNumberOfResidents(scenario);
        testGetLifetime(scenario);
        testGetDemolitionCosts(scenario);
        testGetDemolitionEmissions(scenario);
        testGetDemolitionWaste(scenario);
        testGetInitialResidentSatisfaction(scenario);
        testGetAverageSatisfactionDeclinePerYear(scenario);
    }

    //It compares the returned name with the expected name and prints the result.
    public static void testGetName(EcologicalScenario scenario) {
        String eName = "Ecological-Scenario";
        if (scenario.getName().equals(eName)) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetName failed. Expected: " + eName + ", current: " + scenario.getName());
        }
    }

    //Checks if the returned construction costs match the expected value.
    public static void testGetConstructionCosts(EcologicalScenario scenario) {
        int eCosts = 0;
        if (scenario.getConstructionCosts() == eCosts) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetConstructionCosts failed. Expected: " + eCosts + ", current: " + scenario.getConstructionCosts());
        }
    }

    //Checks if the returned construction emissions match the expected value.
    public static void testGetConstructionEmissions(EcologicalScenario scenario) {
        int eEmissions = 0;
        if (scenario.getConstructionEmissions() == eEmissions) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetConstructionEmissions failed. Expected: " + eEmissions + ", current: " + scenario.getConstructionEmissions());
        }
    }

    //Checks if the returned renovation costs match the expected value.
    public static void testGetRenovationCosts(EcologicalScenario scenario) {
        int eRenovationCosts = 0;
        if (scenario.getRenovationCosts() == eRenovationCosts) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetRenovationCosts failed. Expected: " + eRenovationCosts + ", current: " + scenario.getRenovationCosts());
        }
    }

    // Checks if the returned renovation emissions match the expected value.
    public static void testGetRenovationEmissions(EcologicalScenario scenario) {
        int eRenovationEmissions = 0;
        if (scenario.getRenovationEmissions() == eRenovationEmissions) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetRenovationEmissions failed. Expected: " + eRenovationEmissions + ", current: " + scenario.getRenovationEmissions());
        }
    }

    // Checks if the returned satisfaction increase matches the expected value.
    public static void testGetSatisfactionIncrease(EcologicalScenario scenario) {
        int eSatisfactionIncrease = 0;
        if (scenario.getSatisfactionIncrease() == eSatisfactionIncrease) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetSatisfactionIncrease failed. Expected: " + eSatisfactionIncrease + ", current: " + scenario.getSatisfactionIncrease());
        }
    }

    // Checks if the returned renovation waste matches the expected value.
    public static void testGetRenovationWaste(EcologicalScenario scenario) {
        int eRenovationWaste = 0;
        if (scenario.getRenovationWaste() == eRenovationWaste) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetSatisfactionIncrease failed. Expected: " + eRenovationWaste + ", current: " + scenario.getRenovationWaste());
        }
    }

    // Checks if the returned operating emissions match the expected value.
    public static void testGetOperatingEmissions(EcologicalScenario scenario) {
        int eOperatingEmissions = 0;
        if (scenario.getOperatingEmissions() == eOperatingEmissions) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetOperatingEmissions failed. Expected: " + eOperatingEmissions + ",current: " + scenario.getOperatingEmissions());
        }
    }

    //Checks if the returned operating costs match the expected value.
    public static void testGetOperatingCosts(EcologicalScenario scenario) {
        int eOperatingCosts = 0;
        if (scenario.getOperatingCosts() == eOperatingCosts) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetOperatingCosts failed. Expected: " + eOperatingCosts + ", current: " + scenario.getOperatingCosts());
        }
    }

    //Checks if the returned number of residents matches the expected value.
    public static void testGetNumberOfResidents(EcologicalScenario scenario) {
        int eNumberOfResidents = 0;
        if (scenario.getNumberOfResidents() == eNumberOfResidents) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetNumberOfResidents failed. Expected: " + eNumberOfResidents + ", current: " + scenario.getNumberOfResidents());
        }
    }

    //Checks if the returned lifetime matches the expected value.
    public static void testGetLifetime(EcologicalScenario scenario) {
        int eLifetime = 75;
        if (scenario.getLifetime() == eLifetime) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetLifetime failed. Expected: " + eLifetime + ", current: " + scenario.getLifetime());
        }
    }

    //Checks if the returned demolition costs match the expected value.
    public static void testGetDemolitionCosts(EcologicalScenario scenario) {
        int eDemolitionCosts = 0;
        if (scenario.getDemolitionCosts() == eDemolitionCosts) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetDemolitionCosts failed. Expected: " + eDemolitionCosts + ", current: " + scenario.getDemolitionCosts());
        }
    }

    //Checks if the returned demolition emissions match the expected value.
    public static void testGetDemolitionEmissions(EcologicalScenario scenario) {
        int eDemolitionEmissions = 0;
        if (scenario.getDemolitionEmissions() == eDemolitionEmissions) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetDemolitionEmissions failed. Expected: " + eDemolitionEmissions + ", current: " + scenario.getDemolitionEmissions());
        }
    }

    //Checks if the returned demolition waste matches the expected value.
    public static void testGetDemolitionWaste(EcologicalScenario scenario) {
        int eDemolitionWaste = 0;
        if (scenario.getDemolitionWaste() == eDemolitionWaste) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetDemolitionWaste failed. Expected: " + eDemolitionWaste + ", current: " + scenario.getDemolitionWaste());
        }
    }

    // Checks if the returned initial resident satisfaction matches the expected value.
    public static void testGetInitialResidentSatisfaction(EcologicalScenario scenario) {
        int eInitialSatisfaction = 0;
        if (scenario.getInitialResidentSatisfaction() == eInitialSatisfaction) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetInitialResidentSatisfaction failed. Expected: " + eInitialSatisfaction + ", current: " + scenario.getInitialResidentSatisfaction());
        }
    }

    // Checks if the returned average resident satisfaction per year matches the expected value.
    public static void testGetAverageSatisfactionDeclinePerYear(EcologicalScenario scenario) {
        int eDeclinePerYear = 0;
        if (scenario.getAverageSatisfactionDeclinePerYear() == eDeclinePerYear) {
            System.out.println("Successful test");
        } else {
            System.out.println("testGetAverageSatisfactionDeclinePerYear failed. Expected: " + eDeclinePerYear + ", current: " + scenario.getAverageSatisfactionDeclinePerYear());
        }
    }
}