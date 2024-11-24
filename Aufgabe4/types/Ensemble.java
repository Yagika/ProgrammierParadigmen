package types;

import java.util.List;

public class Ensemble extends Complex implements Entity{
    List<Building/*TODO Complex*/> buildingsAndComplexes;
    List<Entity> spacesNextTo;


    public List<Building/*TODO Complex*/> entities (){
        return buildingsAndComplexes;
    }

    public List<Space> space(){
       return null;  //TODO: Spaces of Entitys Next to it
    }
    public List<Space>spaces(){
        return null; //TODo: All Spaces of buildingsAndComplexes
    }

//    entities() gibt die Menge der Gebäude(komplexe)
//    zurück, die zum Ensemble gehören. Ein Gebäude(komplex) kann zu
//    mehreren Ensembles gehören (etwa Vorder- und Rückansicht zu unterschiedlichen).
//
//    space() gibt den Bereich zurück, der
//    durch das Ensemble umschlossen wird, oder null bei Nichtexistenz.
}
