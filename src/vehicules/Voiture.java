package vehicules;

public class Voiture extends Vehicule {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    public Voiture() {
        super();
        System.out.println("Constructeur Voiture par défaut appelé");
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
    }

    public Voiture(String immat, String marque, String modele, double tarif,
                   int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Voiture appelé");
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
    }

    public Voiture(Voiture v) {
        super(v);
        System.out.println("Constructeur de copie Voiture appelé");
        if (v != null) {
            this.nombrePlaces = v.nombrePlaces;
            this.typeCarburant = v.typeCarburant;
            this.boiteAutomatique = v.boiteAutomatique;
        } else {
            this.nombrePlaces = 5;
            this.typeCarburant = "Essence";
            this.boiteAutomatique = false;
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

    @Override
    public String toString() {
        String boite = boiteAutomatique ? "Boîte auto" : "Boîte manuelle";
        return super.toString() + " | Voiture (" + nombrePlaces + " places, " + typeCarburant + ", " + boite + ")";
    }
}
