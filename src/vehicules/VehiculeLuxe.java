package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe() {
        super();
        System.out.println("Constructeur VehiculeLuxe par défaut appelé");
        this.chauffeurInclus = false;
        this.options = new String[0];
    }

    public VehiculeLuxe(String immat, String marque, String modele, double tarif,
                        int places, String carburant, boolean auto,
                        boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        System.out.println("Constructeur VehiculeLuxe appelé");
        this.chauffeurInclus = chauffeur;
        this.options = options;
    }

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

    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    public String[] getOptions() {
        return options;
    }

    public void setOptions(String[] options) {
        this.options = options;
    }

    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total += 80.0 * nbJours;
        }
        return total;
    }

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
