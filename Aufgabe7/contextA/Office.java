package contextA;

import contextB.Responsible;

@Responsible(author = "Larissa")
public interface Office {

    String getHeatingType();

    String getSize();

    HeatPump getInstalledHeatPump();

    void installHeatPump(HeatPump pump);

    void removeHeatPump();

    @Override
    String toString();

    boolean accept(LowTemperaturePump heatPump);

    boolean accept(HighTemperaturePump heatPump);
}

