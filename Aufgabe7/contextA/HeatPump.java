package contextA;

import contextB.PostCondition;
import contextB.PreCondition;
import contextB.Responsible;

@Responsible(author = "Moritz")
public abstract class HeatPump {
    private double price;

    public HeatPump(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
    @PreCondition(value = "Office must not be null")
    @PostCondition(value = "Returns true if the pump is compatible")
    public abstract boolean isCompatible(Office office);

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " (Price: " + price + ")";
    }
}