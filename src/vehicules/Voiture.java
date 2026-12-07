package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;

    public Voiture() {
        super();
        System.out.println("Constructeur Voiture par défaut appelé");
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(String immat, String marque, String modele, double tarif,
                   int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Voiture appelé");
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(Voiture v) {
        super(v);
        System.out.println("Constructeur de copie Voiture appelé");
        if (v != null) {
            this.nombrePlaces = v.nombrePlaces;
            this.typeCarburant = v.typeCarburant;
            this.boiteAutomatique = v.boiteAutomatique;
            this.kmProchainEntretien = v.kmProchainEntretien;
        } else {
            this.nombrePlaces = 5;
            this.typeCarburant = "Essence";
            this.boiteAutomatique = false;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        }
    }

    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    public String getTypeCarburant() {
        return typeCarburant;
    }

    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }

    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    @Override
    public String getCategorie() {
        return "Voiture";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total = total * 0.9;
        }
        return total;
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
        String boite = boiteAutomatique ? "Boîte auto" : "Boîte manuelle";
        return super.toString() + " | Voiture (" + nombrePlaces + " places, " + typeCarburant + ", " + boite + ")";
    }
}
