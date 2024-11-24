package types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Escape {
    private Space targetSpace;
    private List<Circulation> escapeRoute;
    private boolean includesLift;

    public Escape(Space targetSpace, List<Circulation> escapeRoute) {
        this.targetSpace = targetSpace;
        this.escapeRoute = new ArrayList<>(escapeRoute);
        this.includesLift = false;
    }


    public Space space() {
        return targetSpace;
    }

    public void setIncludeLift(boolean includeLift) {
        this.includesLift = includeLift;
    }

    public Iterator<Circulation> iterator(boolean lift, boolean enter) {
        List<Circulation> resultRoute = calculateEscapeRoute(lift, enter);

        if (resultRoute.size() > 10) {
            throw new IllegalStateException("The evacuation route is too long, and the space is not adequately accessible.");
        }

        return resultRoute.iterator();
    }

    public void addCirculation(Circulation circulation) {
        this.escapeRoute.add(circulation);
    }

    public boolean hasPublicRoad() {
        for (Circulation c : escapeRoute) {
            if (c.isPublicRoad()) {
                return true;
            }
        }
        return false;
    }

    public void printEscapeRoute() {
        System.out.println("Escape Route:");
        for (Circulation c : escapeRoute) {
            System.out.println(c);
        }
    }
    private List<Circulation> calculateEscapeRoute(boolean lift, boolean enter) {
        List<Circulation> resultRoute = new ArrayList<>();

        for (Circulation c : escapeRoute) {
            if (!c.isLift() || (lift && includesLift)) {
                resultRoute.add(c);
            }
        }

        if (enter && !resultRoute.isEmpty()) {
            Circulation first = resultRoute.get(0);
            if (!first.isPublicRoad()) {
                throw new IllegalStateException("The route must start from a public road when entering.");
            }
        }

        return resultRoute;
    }
    public List<Circulation> findAlternativeRoute() {
        List<Circulation> alternativeRoute = new ArrayList<>();

        for (Circulation c : escapeRoute) {
            if (!c.isLift()) {
                alternativeRoute.add(c);
            }
        }

        if (alternativeRoute.isEmpty()) {
            System.out.println("No alternative route found.");
        }

        return alternativeRoute;
    }

    public boolean canEvacuateUsingLift() {
        for (Circulation c : escapeRoute) {
            if (c.isLift() && includesLift) {
                return true;
            }
        }
        return false;
    }
}
/*
package types;

import java.util.List;

public class Building implements Entity {
    List<Space> spaces;
    private String name;
    private int floors;

    public Building(String name, int floors) {
        this.name = name;
        this.floors = floors;
    }

    public String getName() {
        return name;
    }

    public int getFloors() {
        return floors;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }
}*/
/*package types;

public interface Space {
    String getName();
    double getArea();
    void enter();
    void exit();
    double calculateCost();
    boolean isOccupied();

    Space escape();
    Entity entity();

    void lock();
    void unlock();
    boolean isLocked();
    void clean();
    String getSpaceInfo();

    String getSpaceType();
}*/
