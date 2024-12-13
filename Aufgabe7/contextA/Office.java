package contextA;

import contextB.Responsible;

@Responsible(author = "Yana")
public class Office {
    private String heatingType;
    private String size;
    private HeatPump installedHeatPump;

    public Office(String heatingType, String size) {
        this.heatingType = heatingType;
        this.size = size;
        this.installedHeatPump = null;
    }

    public String getHeatingType() {
        return heatingType;
    }

    public String getSize() {
        return size;
    }

    public HeatPump getInstalledHeatPump() {
        return installedHeatPump;
    }

    public void installHeatPump(HeatPump pump) {
        this.installedHeatPump = pump;
    }

    public void removeHeatPump() {
        this.installedHeatPump = null;
    }

    @Override
    public String toString() {
        return "Office{" +
                "heatingType='" + heatingType + '\'' +
                ", size='" + size + '\'' +
                ", installedHeatPump=" + installedHeatPump +
                '}';
    }
}

