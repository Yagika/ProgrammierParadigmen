package contextA;

import contextB.Responsible;

@Responsible(author = "Yana")
public class HighTemperaturePump extends HeatPump {

    public HighTemperaturePump(double price) {
        super(price);
    }

    @Override
    public boolean isCompatible(Office office) {
        return office.getHeatingType().equals("Rippenheizkörper");
    }
}
