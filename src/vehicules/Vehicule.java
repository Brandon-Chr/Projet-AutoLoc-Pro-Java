package vehicules;

public class Vehicule {
    private String immatriculation;
    private String marque;
    private String modele;
    private int kilometrage;
    private double tarifJournalier;
    private boolean disponible;

    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";

    public Vehicule() {
        System.out.println("Constructeur par defaut appele");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.disponible = true;
        compteurVehicules++;
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Constructeur d'initialisation appele");
        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = 0;
        if (tarif >= 0) {
            this.tarifJournalier = tarif;
        } else {
            System.out.println("Erreur : le tarif ne peut pas etre negatif.");
            this.tarifJournalier = 0.0;
        }
        this.disponible = true;
        compteurVehicules++;
    }

    public Vehicule(Vehicule v) {
        System.out.println("Constructeur de copie appele");
        if (v != null) {
            this.immatriculation = v.immatriculation;
            this.marque = v.marque;
            this.modele = v.modele;
            this.kilometrage = v.kilometrage;
            this.tarifJournalier = v.tarifJournalier;
            this.disponible = v.disponible;
        } else {
            this.immatriculation = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.kilometrage = 0;
            this.tarifJournalier = 0.0;
            this.disponible = true;
        }
        compteurVehicules++;
    }

    public String getImmatriculation() {
        return this.immatriculation;
    }

    public String getMarque() {
        return this.marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return this.modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getKilometrage() {
        return this.kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage >= 0) {
            this.kilometrage = kilometrage;
        } else {
            System.out.println("Erreur : le kilometrage ne peut pas etre negatif.");
        }
    }

    public double getTarifJournalier() {
        return this.tarifJournalier;
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier >= 0) {
            this.tarifJournalier = tarifJournalier;
        } else {
            System.out.println("Erreur : le tarif journalier ne peut pas etre negatif.");
        }
    }

    public boolean isDisponible() {
        return this.disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    public void rouler(int km) {
        if (km > 0) {
            this.kilometrage = this.kilometrage + km;
        } else {
            System.out.println("Erreur : le nombre de km doit etre positif.");
        }
    }

    public void afficherInfos() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s %d km %.2f %s/jour - %s",
                this.immatriculation, this.marque, this.modele, this.kilometrage,
                this.tarifJournalier, DEVISE, this.disponible ? "DISPONIBLE" : "INDISPONIBLE");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        Vehicule autre = (Vehicule) obj;
        if (this.immatriculation == null) {
            return autre.immatriculation == null;
        }
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        if (this.immatriculation == null) {
            return 0;
        }
        return this.immatriculation.hashCode();
    }
}