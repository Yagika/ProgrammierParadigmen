package main;

public interface Approvable<P, T> {
    /**
     * hat einen Parameter p vom Typ P und gibt ein Ergebnis vom Typ T zurück. Ein Aufruf gibt ein im Zusammenhang mit this und dem Kriterium p genehmigtes Objekt zurück, oder null wenn kein solches Objekt existiert. Ist this
     * beispielsweise ein Innenraum und steht p für „Fluchtweg“,
     * dann wird eine Beschreibung des genehmigten Fluchtwegs aus
     * dem Raum zurückgegeben, oder null wenn es keine Benutzungsbewilligung für den Raum mit Fluchtweg gibt. this, p
     * und das Ergebnis können aber auch etwas ganz anderes sein.
     * Das Ergebnis hängt nur von Werten in this und p ab
     * @param p
     * @return
     */
    T approved(P p);
    void approve(P p, T t);
}
