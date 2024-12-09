import main.*;
/**
 * Aufgabenaufteilung:
 * Container ohne Generizität richtig und wiederverwendbar implementiert, Typumwandlungen korrekt: Larissa
 * Container unter Verwendung von Generizität wiederverwendbar implementiert: Moritz
 * geforderte Funktionalität vorhanden: Larissa, Moritz
 * Lösung wie vorgeschrieben und sinnvoll getestet: Larissa
 * Zusicherungen richtig und sinnvoll eingesetzt: Yana
 * Sichtbarkeit auf kleinstmögliche Bereiche beschränkt: Larissa, Moritz
 */
//TODO: rename to Test.java
public class Test {
    public static void main(String[] args) {
        System.out.println("-------------------------------------------------");
        System.out.println("-------------------------------------------------");

        System.out.println("START TESTS");
//      Erzeugen eines Raums mit Name, Länge, Breite und Fensterfläche bei einem Raum mit
//          Fenster oder Lichtstrom bei einem fensterlosen Raum und Setzen der entsprechenden Nutzungsart.

//      Auslesen des Namens eines Raums.

        System.out.println("-------------------------------------------------");
        System.out.println("Create Rooms");
        RoomUsage storageUsage = new StorageRoomUsage(20);
        Room room1 = new Room("WithoutWindows", 4, 5, 100, storageUsage);
        RoomUsage officeUsage = new OfficeRoomUsage(15);
        Room room2 = new Room("WithWindows", 7, 8, (float) 30.5, officeUsage);
        System.out.println("Room 1 created: " + room1.getName());
        System.out.println("Room 2 created: " + room2.getName());

//      Auslesen der Länge und der Breite eines Raums.
        System.out.println("-------------------------------------------------");
        System.out.println("Size of Rooms");
        System.out.println("Room 1 Size -> Length: " + room1.getLength() + ", Width: " + room1.getWidth());
        System.out.println("Room 2 Size -> Length: " + room2.getLength() + ", Width: " + room2.getWidth());


//      Auslesen des Lichtstroms bei einem fensterlosen Raum.
        System.out.println("LightPower");
        System.out.println("-------------------------------------------------");
        System.out.println("Room 1 light power -> " + room1.getLightPower() + " Lumen");

//      Auslesen der Fensterfläche bei einem Raum mit Fenstern.
        System.out.println("-------------------------------------------------");
        System.out.println("WindowArea");
        System.out.println("Room 2 window area -> " + room2.getWindowArea() + " m²");


//      Ändern der Nutzungsart eines Raumes, wobei Informationen über frühere Nutzungen verloren gehen.
        System.out.println("-------------------------------------------------");
        System.out.println("Change Usage of Rooms");
        System.out.println("Room 1 usage: " + room1.getUsage());
        System.out.println("Room 2 usage: " + room2.getUsage());
        room1.setUsage(new OfficeRoomUsage(8));
        room2.setUsage(new StorageRoomUsage((float) 40.5));
        System.out.println("Room 1 usage: " + room1.getUsage());
        System.out.println("Room 2 usage: " + room2.getUsage());

//      Auslesen der Anzahl der Arbeitsplätze bei Nutzung als Büroraum.
        System.out.println("-------------------------------------------------");
        System.out.println("WorkPlaces in the room");
        System.out.println("Room 1 seats: " + room1.getWorkPlaces());


//      Auslesen des Lagervolumens bei Nutzung als Lagerraum
        System.out.println("-------------------------------------------------");
        System.out.println("StorageSpace in the room");
        System.out.println("Room 2 volume: " + room2.getStorageSpace());

//      Erzeugen einer Büroeinheit mit gleichzeitigem Setzen einer eindeutigen Nummer und der Fläche der Nebenräume.
        System.out.println("-------------------------------------------------");
        System.out.println("Create Office");
        Office office = new Office(1, 20);
        OfficeGen<Room> officeGen = new OfficeGen<Room>(2, 19);
        System.out.println("created Offices office and officeGen ");

//      Auslesen der Nummer einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("Number of Offices");
        System.out.println("office number: " + office.getOfficeNumber());
        System.out.println("officeGen number: " + officeGen.getOfficeNumber());

//      Hinzufügen von Räumen zu einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("Add rooms to offices");
        officeGen.addRoom(room1);
        officeGen.addRoom(room2);
        office.addRoom(room1);
        office.addRoom(room2);
        System.out.println("office rooms: " + office.getRooms());
        System.out.println("officeGen rooms: " + officeGen.getRooms());

//      Auslesen der Fläche der Nebenräume einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AuxiliaryArea of Offices");
        System.out.println("office area: " + office.getSideRoomArea());
        System.out.println("officeGen area: " + officeGen.getAuxiliaryArea());

//      Berechnen der Gesamtfläche einer Büroeinheit (Nebenräume + Fläche der nutzbaren Räume).
        System.out.println("-------------------------------------------------");
        System.out.println("TotalArea of Offices");
        System.out.println("office area: " + office.getTotalArea());
        System.out.println("officeGen area: " + officeGen.getTotalArea());

//      Entfernen von Räumen von einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("Delete Rooms");
        System.out.println("office rooms: " + office.getRooms());
        System.out.println("officeGen rooms: " + officeGen.getRooms());
        officeGen.removeRoom(room1);
        office.removeRoom(room2.getName());
        System.out.println("office rooms: " + office.getRooms());
        System.out.println("officeGen rooms: " + officeGen.getRooms());


//      Ändern der Informationen von Räumen wie oben beschrieben.
        System.out.println("-------------------------------------------------");
        System.out.println("Update Rooms");
        Room room3 = new Room("Updated Room", 7, 7, 7, officeUsage);
        officeGen.updateRoom(room2, room3);
        office.updateRoom(room1.getName(), room3);
        System.out.println("Office rooms " + office.getRooms());
        System.out.println("OfficeGen rooms " + officeGen.getRooms());


        officeGen.addRoom(room1);
        officeGen.addRoom(room2);
        office.addRoom(room1);
        office.addRoom(room2);

//      Die durchschnittliche Fläche aller Räume (ohne Nebenräume) einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AverageRoomArea");
        System.out.println("office: " + office.getAverageRoomArea());
        System.out.println("officeGen: " + officeGen.averageBureauArea());


//      Die durchschnittliche Fläche aller Räume mit Fenstern (ohne Nebenräume) einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AverageRoomAreaWithWindows");
        System.out.println("office: " + office.averageRoomAreaWithWindows());
        System.out.println("officeGen: " + officeGen.averageWindowedRoomArea());

//      Die durchschnittliche Fläche aller fensterlosen Räume (ohne Nebenräume) einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AverageRoomAreaWithoutWindows");
        System.out.println("office: " + office.averageRoomAreaWithoutWindows());
        System.out.println("officeGen: " + officeGen.averageAreaWindowlessRoom());

//      Das durchschnittliche Lagervolumen pro Raum aller Lagerräume einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AverageStorageVolume");
        System.out.println("office: " + office.averageStorageVolume());
        System.out.println("officeGen: " + officeGen.averageVolumeStorageRooms());

//      Die durchschnittliche Anzahl der Arbeitsplätze pro Raum aller Büroräume einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AverageWorkplaces");
        System.out.println("office: " + office.averageWorkplaces());
        System.out.println("officeGen: " + officeGen.averageSeatsPerBureauRoom());

//      Das durchschnittliche Verhältnis von Fensterfläche zu Raumfläche aller Räume mit Fenstern (ohne Nebenräume) einer Büroeinheit.
        System.out.println("-------------------------------------------------");
        System.out.println("AverageWindowToAreaRatio");
        System.out.println("office: " + office.averageWindowToAreaRatio());
        System.out.println("officeGen: " + officeGen.WindowToRoomRatio());

//      Das durchschnittliche Verhältnis von Lichtstrom zu Raumfläche
        System.out.println("-------------------------------------------------");
        System.out.println("AverageIlluminationWithoutWindows");
        System.out.println("office: " + office.averageIlluminationWithoutWindows());
        System.out.println("officeGen: " + officeGen.LightToRoomRatio());

//      Erzeugen eines Gebäudes (Objekt von Building).
        System.out.println("-------------------------------------------------");
        System.out.println("Create Building");
        Building building = new Building("Building");
        BuildingGen<OfficeGen<Room>> buildingGen = new BuildingGen<OfficeGen<Room>> ("BuildingGen");
        System.out.println("created Buildings building and buildingGen ");

//      Hinzufügen von Büroeinheiten (Office) zu einem Gebäude.
        System.out.println("-------------------------------------------------");
        System.out.println("Add Offices");
        building.addOffice(office);
        buildingGen.addOffice(officeGen);
        System.out.println("added offices");

//      Anzeigen aller Büroeinheiten eines Gebäude mit allen Informationen auf dem Bildschirm.
        System.out.println("-------------------------------------------------");
        System.out.println("----");
        System.out.println("Display Offices");
        building.displayOffices();
        System.out.println("----");
        System.out.println("Display Offices Gen");
        buildingGen.displayAllOffices();

//      Entfernen von Büroeinheiten eines Gebäude.
        System.out.println("-------------------------------------------------");
        System.out.println("Add Offices");
        building.deleteOffice(office.getOfficeNumber());
        buildingGen.removeOffice(officeGen);
        System.out.println("added offices");

//      Anzeigen aller Büroeinheiten eines Gebäude mit allen Informationen auf dem Bildschirm.
        System.out.println("-------------------------------------------------");
        System.out.println("----");
        System.out.println("Display Offices");
        building.displayOffices();
        System.out.println("----");
        System.out.println("Display Offices Gen");
        buildingGen.displayAllOffices();

//      Erzeugen eines Betreibers (Objekt von Company bzw. CompanyGen).
        System.out.println("-------------------------------------------------");
        System.out.println("Create Company");
        Company company = new Company("TU Wien");
        System.out.println("Company created: " + company.getCompanyName());
        CompanyGen<BuildingGen<OfficeGen<Room>>> companyGen = new CompanyGen<BuildingGen<OfficeGen<Room>>>("TU Wien GEN ");
        System.out.println("CompanyGen created: " + companyGen.getName());

//      Hinzufügen von Gebäuden (Building bzw. BuildingGen) zu einem Betreiber.
        System.out.println("-------------------------------------------------");
        System.out.println("Add Building");
        company.addBuilding(building);
        companyGen.addBuilding(buildingGen);
        System.out.println("----");
        System.out.println("Buildings of the company: ");
        company.displayBuildings();
        System.out.println("----");
        System.out.println("Buildings of the companyGen: ");
        companyGen.displayAllBuildings();

//      Entfernen von Gebäuden eines Betreibers.
        System.out.println("-------------------------------------------------");
        System.out.println("Delete Building");
        company.deleteBuilding(building);
        companyGen.removeBuilding(buildingGen);
        System.out.println("----");
        System.out.println("Buildings of the company: ");
        company.displayBuildings();
        System.out.println("----");
        System.out.println("Buildings of the companyGen: ");
        companyGen.displayAllBuildings();
    }
}

