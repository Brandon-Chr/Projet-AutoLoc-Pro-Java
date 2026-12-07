package vehicules;

/** Voiture haut de gamme, avec chauffeur éventuel et options. */
public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    /** Construit un véhicule de luxe par défaut. */
    public VehiculeLuxe() {
        super();
        System.out.println("Constructeur VehiculeLuxe par défaut appelé");
        this.chauffeurInclus = false;
        this.options = new String[0];
    }

    /** Construit un véhicule de luxe avec tous ses attributs. */
    public VehiculeLuxe(String immat, String marque, String modele, double tarif,
                        int places, String carburant, boolean auto,
                        boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        System.out.println("Constructeur VehiculeLuxe appelé");
        this.chauffeurInclus = chauffeur;
        this.options = options;
    }

    /** Constructeur de copie. */
    public VehiculeLuxe(VehiculeLuxe v) {
        super(v);
        System.out.println("Constructeur de copie VehiculeLuxe appelé");
        if (v != null) {
            this.chauffeurInclus = v.chauffeurInclus;
            this.options = v.options;
        } else {
            this.chauffeurInclus = false;
            this.options = new String[0];
        }
    }

    /** Indique si un chauffeur est inclus. */
    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    /** Modifie l'option chauffeur. */
    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    /** Retourne les options du véhicule. */
    public String[] getOptions() {
        return options;
    }

    /** Modifie les options du véhicule. */
    public void setOptions(String[] options) {
        this.options = options;
    }

    /** Retourne la catégorie : VehiculeLuxe. */
    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    /** Calcule le tarif : tarif voiture x 1,5, + 80 EUR/jour avec chauffeur. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total += 80.0 * nbJours;
        }
        return total;
    }

    /** Retourne une description du véhicule de luxe. */
    @Override
    public String toString() {
        String liste = "";
        if (options != null) {
            for (int i = 0; i < options.length; i++) {
                liste += options[i];
                if (i < options.length - 1) {
                    liste += ", ";
                }
            }
        }
        return super.toString() + " | Luxe (Chauffeur: " + chauffeurInclus + ", Options: " + liste + ")";
    }
}
