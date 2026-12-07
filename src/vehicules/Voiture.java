package vehicules;

import interfaces.Maintenable;

/** Voiture de l'agence, soumise à un entretien régulier. */
public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;

    /** Construit une voiture par défaut. */
    public Voiture() {
        super();
        System.out.println("Constructeur Voiture par défaut appelé");
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /** Construit une voiture avec tous ses attributs. */
    public Voiture(String immat, String marque, String modele, double tarif,
                   int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Voiture appelé");
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /** Constructeur de copie. */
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

    /** Retourne le nombre de places. */
    public int getNombrePlaces() {
        return nombrePlaces;
    }

    /** Modifie le nombre de places. */
    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    /** Retourne le type de carburant. */
    public String getTypeCarburant() {
        return typeCarburant;
    }

    /** Modifie le type de carburant. */
    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }

    /** Indique si la boîte est automatique. */
    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    /** Modifie le type de boîte. */
    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    /** Retourne le kilométrage du prochain entretien. */
    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    /** Retourne la catégorie : Voiture. */
    @Override
    public String getCategorie() {
        return "Voiture";
    }

    /** Calcule le tarif : tarif x jours, -10 % à partir de 7 jours. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total = total * 0.9;
        }
        return total;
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

    /** Retourne une description de la voiture. */
    @Override
    public String toString() {
        String boite = boiteAutomatique ? "Boîte auto" : "Boîte manuelle";
        return super.toString() + " | Voiture (" + nombrePlaces + " places, " + typeCarburant + ", " + boite + ")";
    }
}
