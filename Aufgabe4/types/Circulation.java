package types;

import java.util.Set;

//all areas(/spaces??) of a building that can be used to move through the building
public interface Circulation {
    //TODO: innen- und außenräume als untertypen von circulation
    //public road ist kein circulation

    //invariant: if a space is "erschlossen", there is a path of circulations (not null) to it
    public Set<Space> returnCirculationPath();

    //invariant: if there is no space to be reached, a room is not a circulation
    //TODO: das macht wenig Sinn oder?? Aber irgendwie sowas brauchen wir doch?
    //Oder sollten wir Erschließungsflächen doch eher auf Räume zeigen lassen,
    // und Räume, die Teil von einem CirculatoinPath sind, sind Erschließungsflächen?
    public boolean isCirculation();
}
