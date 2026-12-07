package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien;

    public Moto() {
        super();
        System.out.println("Constructeur Moto par défaut appelé");
        this.cylindree = 125;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Moto appelé");
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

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

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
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
        return super.toString() + " | Moto (" + cylindree + " cm3)";
    }
}
