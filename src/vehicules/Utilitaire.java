package vehicules;

public class Utilitaire extends Vehicule {
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire() {
        super();
        System.out.println("Constructeur Utilitaire par défaut appelé");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
    }

    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volume, double capacite) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Utilitaire appelé");
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
    }

    public Utilitaire(Utilitaire u) {
        super(u);
        System.out.println("Constructeur de copie Utilitaire appelé");
        if (u != null) {
            this.volumeChargement = u.volumeChargement;
            this.capaciteCharge = u.capaciteCharge;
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

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String toString() {
        return super.toString() + " | Utilitaire (" + volumeChargement + " m3, " + capaciteCharge + " kg)";
    }
}
