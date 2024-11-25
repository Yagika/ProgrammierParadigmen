package tests;

import types.*;

import java.util.HashSet;
import java.util.Set;

public class SubtypesOfSpaceTest {
    public static void main(String[] args) {
        Room servantSpace = new ServantSpace(null, null, null, 0);
        Room servedSpace = new ServedSpace(null, null, null, 0);
        Set<Space> spaces = new HashSet<Space>();
        spaces.add(servantSpace);
        spaces.add(servedSpace);

        Room lift = new Lift(null, new Building(spaces), null);
        PublicRoad publicRoad = new PublicRoad(null);

        spaces.add(lift);
        spaces.add(publicRoad);

        Interior interior = new ServantSpace(null, null, null, 0);
        servantSpace = interior;

        System.out.println("Subtypes of Space are working");

    }



}

