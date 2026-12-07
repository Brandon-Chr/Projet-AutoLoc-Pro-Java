package interfaces;


/**
 * Comportement d'un élément pouvant être assuré.
 */
public interface Assurable {
    /** Taux de base utilisé pour calculer la prime d'assurance. */
    double TAUX_BASE_ASSURANCE = 0.03;

    /** Calcule la prime d'assurance journalière. */
    double calculerPrimeAssurance();
    /** Indique si une assurance a été souscrite. */
    boolean estAssure();
    /** Souscrit une assurance avec la franchise donnée. */
    void souscrireAssurance(double montantFranchise);
}