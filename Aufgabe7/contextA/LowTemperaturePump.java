package contextA;

import contextB.Responsible;

@Responsible(author = "Yana")
public class LowTemperaturePump extends HeatPump {

    public LowTemperaturePump(double price) {
        super(price);
    }

    @Override
    public boolean isCompatible(Office office) {
        return office.getHeatingType().equals("Fußboden");
    }
}