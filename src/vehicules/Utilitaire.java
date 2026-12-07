package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien;

    public Utilitaire() {
        super();
        System.out.println("Constructeur Utilitaire par défaut appelé");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volume, double capacite) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Utilitaire appelé");
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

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

    public double getVolumeChargement() {
        return volumeChargement;
    }

    public void setVolumeChargement(double volumeChargement) {
        this.volumeChargement = volumeChargement;
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    public void setCapaciteCharge(double capaciteCharge) {
        this.capaciteCharge = capaciteCharge;
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours + 20.0;
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien effectué");
        this.kmProchainEntretien = this.kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    @Override
    public String toString() {
        return super.toString() + " | Utilitaire (" + volumeChargement + " m3, " + capaciteCharge + " kg)";
    }
}
