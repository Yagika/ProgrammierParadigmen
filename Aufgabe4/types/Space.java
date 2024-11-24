package types;

import java.util.List;

public interface Space {
    //TODO: Fände ich Sinnvoll um die Räume miteinander zu verbinden
    public List<Space> spaces(); //Angrenzende Spaces

    public Entity entity(); // die kleinstmögliche gebaute Einheit zurück, in die der Bereich eingebunden ist, oder null

    public Escape escape(); //gibt ein Objekt von Escape zurück, das kürzeste Wege beschreibt, oder null

    public void remove(); //entfernt den Bereich aus seiner Umgebung (macht ihnunbenutzbar) und
    // ebenso alle anderen Bereiche, die danach nichtmehr ausreichend gut erschlossen
}
