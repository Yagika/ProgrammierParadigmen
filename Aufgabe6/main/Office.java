package main;

import java.util.ArrayList;
import java.util.List;

public class Office {
    private int officeNumber;
    private double sideRoomArea;
    private final List<Room> rooms;
    public Office(int officeNumber, double sideRoomArea) {
        this.officeNumber = officeNumber;
        this.sideRoomArea = sideRoomArea;
        this.rooms = new ArrayList<>();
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
    public String getRooms(){
        String rooms = "Rooms: ";
        int i = 0;
        for (Room room : this.rooms) {
            if(i == this.rooms.size()-1){
                rooms += room.getName();
            }else{
                rooms += (room.getName()+ ", ");
            }
        }
        return rooms;
    }

    public double getSideRoomArea() {
        return sideRoomArea;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }
    public void removeRoom(String roomName) {
        Room roomToRemove = null;
        for (Room room : rooms) {
            if (room.getName().equals(roomName)) {
                roomToRemove = room;
                break;
            }
        }

        if (roomToRemove != null) {
            rooms.remove(roomToRemove);
            System.out.println("Room removed: " + roomName);
        } else {
            System.out.println("Room with name " + roomName + " not found.");
        }
    }
    public void updateRoom(String oldRoomName, Room newRoom) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getName().equals(oldRoomName)) {
                rooms.set(i, newRoom);
                System.out.println("Room updated: " + oldRoomName);
                return;
            }
        }

        System.out.println("Room with name " + oldRoomName + " not found.");
    }

    public double getAverageRoomArea() {
        if (rooms.isEmpty()) return 0.0;

        double totalArea = 0.0;
        for (Room room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea / rooms.size();
    }
    public double averageRoomAreaWithWindows() {
        double totalArea = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.hasWindow()) {
                totalArea += room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalArea / count;
    }
    public double averageRoomAreaWithoutWindows() {
        double totalArea = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (!room.hasWindow()) {
                totalArea += room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalArea / count;
    }
    public double averageStorageVolume() {
        double totalVolume = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.getUsage().equals("Storage")) {
                totalVolume += room.getStorageSpace();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalVolume / count;
    }

    public double averageWorkplaces() {
        int totalWorkplaces = 0;
        int count = 0;

        for (Room room : rooms) {
            if (room.getUsage().equals("Office")) {
                totalWorkplaces += room.getWorkPlaces();
                count++;
            }
        }

        return count == 0 ? 0.0 : (double) totalWorkplaces / count;
    }

    public double averageWindowToAreaRatio() {
        double totalRatio = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.hasWindow()) {
                totalRatio += room.getWindowArea() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalRatio / count;
    }
    public double averageWindowToAreaRatioByUsage(String usageType) {
        double totalRatio = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.hasWindow() && room.getUsage().equals(usageType)) {
                totalRatio += room.getWindowArea() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalRatio / count;
    }

    public double averageIlluminationWithoutWindows() {
        double totalIllumination = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (!room.hasWindow()) {
                totalIllumination += (double) room.getLightPower() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalIllumination / count;
    }
    public double averageIlluminationWithoutWindowsByUsage(String usageType) {
        double totalIllumination = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (!room.hasWindow() && room.getUsage().equals(usageType)) {
                totalIllumination += (double) room.getLightPower() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalIllumination / count;
    }
}