import contextA.*;
import contextB.ReflectionUtil;

/**
 * Aufgabenaufteilung:
 * <p>
 * (mehrfaches) dynamisches Binden richtig verwendet, sinnvolle minimale Typhierarchie, möglichst geringe
 * Anzahl von Methoden und gute Wiederverwendung: Yana, Larissa
 * Annotationen und Reflexion richtig verwendet: Moitz
 * Lösung wie vorgeschrieben und sinnvoll getestet: Yana
 * Geforderte Funktionalität vorhanden (so wie in der Aufgabenstellung beschrieben): Yana
 * Zusicherungen richtig und sinnvoll eingesetzt: Moritz
 * Sichtbarkeit auf kleinstmögliche Bereiche beschränkt: Larissa
 */

public class Test {
    public static void main(String[] args) {
        HeatPump lowPump1 = new LowTemperaturePump(300);
        HeatPump lowPump2 = new LowTemperaturePump(420);
        HeatPump lowPump3 = new LowTemperaturePump(500);
        HeatPump lowPump4 = new LowTemperaturePump(200);

        HeatPump highPump1 = new HighTemperaturePump(800);
        HeatPump highPump2 = new HighTemperaturePump(1000);
        HeatPump highPump3 = new HighTemperaturePump(1300);
        HeatPump highPump4 = new HighTemperaturePump(700);

        Office office1 = new FloorHeatingOffice("klein");
        Office office2 = new FloorHeatingOffice( "mittel");
        Office office3 = new FloorHeatingOffice("groß");
        Office office4 = new RadiatorOffice("klein");
        Office office5 = new RadiatorOffice("mittel");
        Office office6 = new RadiatorOffice("groß");


        OfficeManager manager = new OfficeManager();
        manager.addHeatPump(lowPump1);
        manager.addHeatPump(lowPump2);
        manager.addHeatPump(lowPump3);
        manager.addHeatPump(lowPump4);
        manager.addHeatPump(highPump1);
        manager.addHeatPump(highPump2);
        manager.addHeatPump(highPump3);
        manager.addHeatPump(highPump4);

        manager.addOffice(office1);
        manager.addOffice(office2);
        manager.addOffice(office3);
        manager.addOffice(office4);
        manager.addOffice(office5);
        manager.addOffice(office6);

        manager.assignHeatPump(office1);
        manager.assignHeatPump(office2);
        manager.assignHeatPump(office3);
        manager.assignHeatPump(office4);
        manager.assignHeatPump(office5);
        manager.assignHeatPump(office6);

        manager.priceAvailable();
        manager.priceInstalled();

        manager.showHeatPumps();
        manager.showOffices();

        Class<?>[] classes = {
                OfficeManager.class,
                Office.class,
                HeatPump.class,
                LowTemperaturePump.class,
                HighTemperaturePump.class,
                FloorHeatingOffice.class,
                RadiatorOffice.class
        };

        for (Class<?> clazz : classes) {
            System.out.println("\n*********************************************************");
            ReflectionUtil.extractData(clazz);
            System.out.println("*********************************************************\n");
        }

        ReflectionUtil.countGroupMemberData(classes, "Yana");
        System.out.println("\n*********************************************************\n");
        ReflectionUtil.countGroupMemberData(classes, "Larissa");
        System.out.println("\n*********************************************************\n");
        ReflectionUtil.countGroupMemberData(classes, "Moritz");
    }
}

