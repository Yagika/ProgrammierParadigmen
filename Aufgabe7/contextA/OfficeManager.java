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


    public void returnHeatPump(Office office) {
        HeatPump pump = office.getInstalledHeatPump();
        if (pump != null) {
            office.removeHeatPump();
            inventory.add(pump);
        }
    }

    public void priceAvailable() {
        double total = 0;
        for (HeatPump pump : inventory) {
            total += pump.getPrice();
        }
        System.out.println("Total price of available heat pumps: " + total);
    }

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

    @Invariant("Inventory list must never contain null elements")
    public void showHeatPumps() {
        for (HeatPump pump : inventory) {
            System.out.println(pump);
        }
    }
    @Invariant("Offices list must never contain null elements")
    public void showOffices() {
        for (Office office : offices) {
            System.out.println(office);
        }
    }

    public void addOffice(Office office) {
        offices.add(office);
    }
}
