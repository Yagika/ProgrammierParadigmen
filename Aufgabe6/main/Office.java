package main;

class Office {
    private int officeNumber;
    private double sideRoomArea;
    private Room[] rooms;

    public Office(int officeNumber, double sideRoomArea) {
        this.officeNumber = officeNumber;
        this.sideRoomArea = sideRoomArea;
        this.rooms = new Room[0];
    }

    public int getOfficeNumber() {
        return officeNumber;
    }

    public double getTotalArea() {
        double totalArea = sideRoomArea;
        for (Room room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea;
    }

    public void addRoom(Room room) {
        Room[] newRooms = new Room[rooms.length + 1];
        System.arraycopy(rooms, 0, newRooms, 0, rooms.length);
        newRooms[rooms.length] = room;
        rooms = newRooms;
    }

    public double getAverageRoomArea() {
        if (rooms.length == 0) return 0;
        double totalArea = 0;
        for (Room room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea / rooms.length;
    }
}