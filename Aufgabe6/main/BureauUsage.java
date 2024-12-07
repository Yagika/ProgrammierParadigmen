package main;

public class BureauUsage implements Usage {
    private final int numberOfEmployees;

    public BureauUsage(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    @Override
    public int getWorkPlaces() {
        return 0;
    }
}
