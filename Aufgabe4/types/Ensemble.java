package types;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

// 1.Gebäude bilden ein Ensemble, wenn die Straße oder der Platz durch die Gebäude als eigener Bereich erkennbar
// wird; die Gebäude schließen den Bereich (unvollständig) ab, ohne Teil davon zu sein. -> ??
// 2. verstreut liegende, einander benachbarte Gebäude mit gemeinsamen Merkmalen ->??
// 3. bilden ein Ensemble, wenn sie als Einheit erkennbar sind. -> ??
public class Ensemble implements Entity{
    private Set<Building> buildings;
    private Set<Complex> complexes;
    private Set<Space> spaces;

    public Ensemble(Set<Building> buildings) {
        this.buildings = buildings;
    }


    //OLD STUFF BELOW TODO delete all
    //List<Building> buildingsAndComplexes;

//    entities() gibt die Menge der Gebäude(komplexe)
//    zurück, die zum Ensemble gehören. Ein Gebäude(komplex) kann zu
//    mehreren Ensembles gehören (etwa Vorder- und Rückansicht zu unterschiedlichen).
//
//    space() gibt den Bereich zurück, der
//    durch das Ensemble umschlossen wird, oder null bei Nichtexistenz.


    //gibt den Bereich zurück, der durch das Ensemble umschlossen wird, oder null bei Nichtexistenz.
    public Set<Space> space() {
        return spaces;
    }


    public Set<Building> buildings() {
        return buildings;
    }


    public void addEntity(Building building) {
        buildings.add(building);
    }
    public void addEntity(Complex complex) {
        complexes.add(complex);
    }

    public void removeEnity(Building building) {
        buildings.remove(building);
    }
    public void removeEnity(Complex complex) {
        complexes.remove(complex);
    }

}
