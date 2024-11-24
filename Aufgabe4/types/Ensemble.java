package types;

import java.util.List;
import java.util.Set;

// 1.Gebäude bilden ein Ensemble, wenn die Straße oder der Platz durch die Gebäude als eigener Bereich erkennbar
// wird; die Gebäude schließen den Bereich (unvollständig) ab, ohne Teil davon zu sein. -> ??
// 2. verstreut liegende, einander benachbarte Gebäude mit gemeinsamen Merkmalen ->??
// 3. bilden ein Ensemble, wenn sie als Einheit erkennbar sind. -> ??
public class Ensemble implements Entity{
    public Set<Building> buildings;
    public Set<Complex> complexes;

    //TODO: vlt Untertyp bei building oder complex? Tbd later.

    //OLD STUFF BELOW TODO delete all
    //List<Building> buildingsAndComplexes;

//    entities() gibt die Menge der Gebäude(komplexe)
//    zurück, die zum Ensemble gehören. Ein Gebäude(komplex) kann zu
//    mehreren Ensembles gehören (etwa Vorder- und Rückansicht zu unterschiedlichen).
//
//    space() gibt den Bereich zurück, der
//    durch das Ensemble umschlossen wird, oder null bei Nichtexistenz.
    public Set<Complex> entities() {
        return null;
    }

    //gibt den Bereich zurück, der durch das Ensemble umschlossen wird, oder null bei Nichtexistenz.
    public Set<Space> space() {
        return null;
    }

    //TODO: brauche ich diese Methode? Stammt (glaube ich) von Larissa.
    public Set<Space> spaces(){
        return null; //ToDo: All Spaces of buildings And Complexes
    }

    @Override
    public void addEntity(Entity entity) {

    }

    @Override
    public void removeEntity(Entity entity) {

    }

}
