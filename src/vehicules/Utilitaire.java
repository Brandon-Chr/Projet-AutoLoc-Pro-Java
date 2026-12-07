package vehicules;

import interfaces.Maintenable;

/** Véhicule utilitaire de l'agence, soumis à un entretien régulier. */
public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien;

    /** Construit un utilitaire par défaut. */
    public Utilitaire() {
        super();
        System.out.println("Constructeur Utilitaire par défaut appelé");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /** Construit un utilitaire avec tous ses attributs. */
    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volume, double capacite) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Utilitaire appelé");
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /** Constructeur de copie. */
    public Utilitaire(Utilitaire u) {
        super(u);
        System.out.println("Constructeur de copie Utilitaire appelé");
        if (u != null) {
            this.volumeChargement = u.volumeChargement;
            this.capaciteCharge = u.capaciteCharge;
            this.kmProchainEntretien = u.kmProchainEntretien;
        } else {
            this.volumeChargement = 0.0;
            this.capaciteCharge = 0.0;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        }
    }

    /** Retourne le volume de chargement en m3. */
    public double getVolumeChargement() {
        return volumeChargement;
    }

    /** Modifie le volume de chargement. */
    public void setVolumeChargement(double volumeChargement) {
        this.volumeChargement = volumeChargement;
    }

    /** Retourne la capacité de charge en kg. */
    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    /** Modifie la capacité de charge. */
    public void setCapaciteCharge(double capaciteCharge) {
        this.capaciteCharge = capaciteCharge;
    }

    /** Retourne le kilométrage du prochain entretien. */
    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    /** Indique si l'utilitaire peut transporter ce poids. */
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    /** Retourne la catégorie : Utilitaire. */
    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    /** Calcule le tarif : tarif x jours + 20 EUR de frais fixes. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours + 20.0;
    }

    /** Fixe le kilométrage du prochain entretien. */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /** Indique si le seuil d'entretien est atteint. */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /** Effectue l'entretien et fixe le prochain seuil. */
    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien effectué");
        this.kmProchainEntretien = this.kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    /** Retourne une description de l'utilitaire. */
    @Override
    public String toString() {
        return super.toString() + " | Utilitaire (" + volumeChargement + " m3, " + capaciteCharge + " kg)";
    }
}
