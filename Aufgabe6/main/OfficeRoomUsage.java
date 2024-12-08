package main;

public class OfficeRoomUsage implements RoomUsage<Integer> {
    private final int seats;

    public OfficeRoomUsage(int seats) {
        if (seats < 0) throw new IllegalArgumentException("Sitzanzahl muss positiv sein.");
        this.seats = seats;
    }

    @Override
    public String getUsageType() {
        return "Office";
    }

    @Override
    public Integer getSize() {
        return seats;
    }

}
