package contextA;

import contextB.Invariant;
import contextB.PostCondition;
import contextB.PreCondition;
import contextB.Responsible;

@Responsible(author = "Moritz")
@Invariant("FloorHeatingOffice accepts only LowTemperaturePumps")
public class FloorHeatingOffice implements Office{

    private String size;
    private HeatPump installedHeatPump;

    @PostCondition("Floor Heating has size size")
    public FloorHeatingOffice(String size) {
        this.size = size;
        this.installedHeatPump = null;
    }

    public String getSize() {
        return size;
    }

    public HeatPump getInstalledHeatPump() {
        return installedHeatPump;
    }

    @PreCondition("Pump is not null")
    @PostCondition("The given Heatpump is installed in the office")
    public void installHeatPump(HeatPump pump) {
        this.installedHeatPump = pump;
    }

    @PostCondition("The HeatPump is deleted")
    public void removeHeatPump() {
        this.installedHeatPump = null;
    }

    @Override
    @PreCondition("installed HeatPump is not null and size is not empty")
    @PostCondition("returns a String with basic information on the office: size, heatingType and installed HeatPump")
    public String toString() {
        return "Office{" +
                "heatingType='" + "Fußboden" + '\'' +
                ", size='" + size + '\'' +
                ", installedHeatPump=" + installedHeatPump +
                '}';
    }

    @Override
    @PreCondition("HeatPump is not null")
    @PostCondition("returns true")
    public boolean accept(LowTemperaturePump heatPump) {
        return true;
    }

    @Override
    @PreCondition("HeatPump is not null")
    @PostCondition("returns false")
    public boolean accept(HighTemperaturePump heatPump) {
        return false;
    }
}
