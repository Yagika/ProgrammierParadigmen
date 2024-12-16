package contextA;

import contextB.Responsible;

@Responsible(author = "Moritz")
public class HighTemperaturePump extends HeatPump {

    public HighTemperaturePump(double price) {
        super(price);
    }

    @Override
    public boolean isCompatible(Office office) {
        return office.accept(this);
    }
}
