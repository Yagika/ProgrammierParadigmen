package contextA;

import contextB.Invariant;
import contextB.PreCondition;
import contextB.PostCondition;
import contextB.Responsible;

import java.util.ArrayList;
import java.util.List;

@Responsible(author = "Yana")
public class OfficeManager {
    private List<HeatPump> inventory = new ArrayList<>();
    private List<Office> offices = new ArrayList<>();

    @PreCondition("Pump is not null")
    @PostCondition("Pump should be added to inventory")
    public void addHeatPump(HeatPump pump) {
        if (pump != null) {
            inventory.add(pump);
        }
    }

    @PreCondition("Pump is not null and exists in inventory")
    @PostCondition("Pump should be removed from inventory")
    public void deleteHeatPump(HeatPump pump) {
        inventory.remove(pump);
    }

    public HeatPump assignHeatPump(Office office) {
        for (HeatPump pump : inventory) {
            if (pump.isCompatible(office)) {
                office.installHeatPump(pump);
                inventory.remove(pump);
                return pump;
            }
        }
        return null;
    }

    @PostCondition("The heatPump is removed from the given office and added to the inventory")
    public void returnHeatPump(Office office) {
        HeatPump pump = office.getInstalledHeatPump();
        if (pump != null) {
            office.removeHeatPump();
            inventory.add(pump);
        }
    }

    @PostCondition("Prints the sum of the prices of the heat pumps in the inventory")
    public void priceAvailable() {
        double total = 0;
        for (HeatPump pump : inventory) {
            total += pump.getPrice();
        }
        System.out.println("Total price of available heat pumps: " + total);
    }

    @PostCondition("Prints the sum of the prices of the heat pumps installed in offices")
    public void priceInstalled() {
        double total = 0;
        for (Office office : offices) {
            HeatPump pump = office.getInstalledHeatPump();
            if (pump != null) {
                total += pump.getPrice();
            }
        }
        System.out.println("Total price of installed heat pumps: " + total);
    }

    @PostCondition("Prints all the information on all heatpumps in the inventory")
    public void showHeatPumps() {
        for (HeatPump pump : inventory) {
            System.out.println(pump);
        }
    }
    @PostCondition("Prints all offices of an office manager including information on the offices and its heatpumps")
    public void showOffices() {
        for (Office office : offices) {
            System.out.println(office);
        }
    }

    @PreCondition("Office must not be null")
    @PostCondition("Adds the given office to the list of offices")
    public void addOffice(Office office) {
        offices.add(office);
    }
}
