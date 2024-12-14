package contextA;

import contextB.PostCondition;
import contextB.PreCondition;
import contextB.Responsible;

@Responsible(author = "Larissa")
public class RadiatorOffice  implements Office{
    private String size;
    private HeatPump installedHeatPump;

    @PostCondition("Floor Heating has size size")
    public RadiatorOffice(String size) {
        this.size = size;
        this.installedHeatPump = null;
    }

    public String getHeatingType() {
        return "Rippenheizkörper";
    }

    public String getSize() {
        return size;
    }

    public HeatPump getInstalledHeatPump() {
        return installedHeatPump;
    }

    @PreCondition("Pump is not null")
    @PostCondition("Pump should be set as installedHeatPump")
    public void installHeatPump(HeatPump pump) {
        this.installedHeatPump = pump;
    }

    @PostCondition("Pump should be deleted")
    public void removeHeatPump() {
        this.installedHeatPump = null;
    }

    @Override
    @PreCondition("installed HeatPump is not null and size is not empty")
    @PostCondition("should return String with Office size, heatingType and installed HeatPump")
    public String toString() {
        return "Office{" +
                "heatingType='" + "Rippenheizkörper" + '\'' +
                ", size='" + size + '\'' +
                ", installedHeatPump=" + installedHeatPump +
                '}';
    }

    @Override
    @PreCondition("HeatPump is not null")
    @PostCondition("should return false")
    public boolean accept(LowTemperaturePump heatPump) {
        return false;
    }

    @Override
    @PreCondition("HeatPump is not null")
    @PostCondition("should return true")
    public boolean accept(HighTemperaturePump heatPump) {
        return true;
    }
}
