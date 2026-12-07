package interfaces;

/** Comportement d'un élément qui nécessite un entretien régulier. */
public interface Maintenable {
    /** Nombre de kilomètres entre deux entretiens. */
    int KM_ENTRE_ENTRETIENS = 10000;

    /** Fixe le kilométrage du prochain entretien. */
    void planifierEntretien(int kmProchainEntretien);
    /** Indique si l'entretien est nécessaire. */
    boolean necessiteEntretien();
    /** Effectue l'entretien et remet l'élément à disponible. */
    void effectuerEntretien();
}