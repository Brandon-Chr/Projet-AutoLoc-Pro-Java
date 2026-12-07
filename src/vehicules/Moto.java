package vehicules;

import interfaces.Maintenable;

/** Moto de l'agence, soumise à un entretien régulier. */
public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien;

    /** Construit une moto par défaut. */
    public Moto() {
        super();
        System.out.println("Constructeur Moto par défaut appelé");
        this.cylindree = 125;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /** Construit une moto avec tous ses attributs. */
    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Moto appelé");
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /** Constructeur de copie. */
    public Moto(Moto m) {
        super(m);
        System.out.println("Constructeur de copie Moto appelé");
        if (m != null) {
            this.cylindree = m.cylindree;
            this.kmProchainEntretien = m.kmProchainEntretien;
        } else {
            this.cylindree = 125;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        }
    }

    /** Retourne la cylindrée en cm3. */
    public int getCylindree() {
        return cylindree;
    }

    /** Modifie la cylindrée en cm3. */
    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    /** Retourne le kilométrage du prochain entretien. */
    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    /** Indique si le permis A2 ou A est requis (cylindrée > 125). */
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    /** Retourne la catégorie : Moto. */
    @Override
    public String getCategorie() {
        return "Moto";
    }

    /** Calcule le tarif : tarif x jours, sans remise. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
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

    /** Retourne une description de la moto. */
    @Override
    public String toString() {
        return super.toString() + " | Moto (" + cylindree + " cm3)";
    }
}
