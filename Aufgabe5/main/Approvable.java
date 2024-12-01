package main;

/**
 * Das Approvable-Interface ermöglicht die Genehmigung von Objekten basierend auf einem Kriterium.
 *
 * @param <P> Der Typ des Kriteriums, das für die Genehmigung verwendet wird.
 * @param <T> Der Typ des genehmigten Objekts.
 */
public interface Approvable<P, T> {
    /**
     * Gibt das genehmigte Objekt für das angegebene Kriterium zurück oder null, wenn keine Genehmigung existiert.
     *
     * @param p Das Kriterium für die Genehmigung.
     * @return Das genehmigte Objekt oder null, wenn nicht genehmigt.
     */
    T approved(P p);

    /**
     * Setzt das genehmigte Objekt für das angegebene Kriterium.
     *
     * @param p Das Kriterium für die Genehmigung.
     * @param t Das genehmigte Objekt.
     */
    void approve(P p, T t);
}
