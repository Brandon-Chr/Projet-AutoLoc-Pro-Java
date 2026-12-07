package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;
import java.util.Objects;

public abstract class Vehicule implements Assurable, Reservable {
    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private double franchise;
    private boolean assure;

    public Vehicule() {
        System.out.println("Constructeur par défaut appelé");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.etat = EtatVehicule.DISPONIBLE;
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Constructeur d'initialisation appelé");
        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = 0;
        if (tarif < 0) {
            System.out.println("Erreur : le tarif ne peut pas être négatif");
            this.tarifJournalier = 0.0;
        } else {
            this.tarifJournalier = tarif;
        }
        this.etat = EtatVehicule.DISPONIBLE;
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    protected Vehicule(Vehicule v) {
        System.out.println("Constructeur de copie appelé");
        if (v != null) {
            this.immatriculation = v.immatriculation;
            this.marque = v.marque;
            this.modele = v.modele;
            this.kilometrage = v.kilometrage;
            this.tarifJournalier = v.tarifJournalier;
            this.etat = v.etat;
            this.franchise = v.franchise;
            this.assure = v.assure;
        } else {
            this.immatriculation = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.kilometrage = 0;
            this.tarifJournalier = 0.0;
            this.etat = EtatVehicule.DISPONIBLE;
            this.franchise = 0.0;
            this.assure = false;
        }
        compteurVehicules++;
    }

    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    public void rouler(int km) {
        if (km > 0) {
            this.kilometrage += km;
        }
    }

    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque
                + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier
                + ", etat=" + etat + "}");
    }

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif");
        } else {
            this.kilometrage = kilometrage;
        }
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : le tarif ne peut pas être négatif");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public void setEtat(EtatVehicule etat) {
        if (etat != null) {
            this.etat = etat;
        }
    }

    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public double getFranchise() {
        return franchise;
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        if (montantFranchise < 0) {
            System.out.println("Erreur : la franchise ne peut pas être négative");
        } else {
            this.franchise = montantFranchise;
            this.assure = true;
        }
    }

    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        if (client == null || dureeJours <= 0) {
            System.out.println("Erreur : client ou durée invalide");
            return;
        }

        if (estDisponiblePourReservation()) {
            this.etat = EtatVehicule.LOUE;
            journaliser("Véhicule réservé pour " + dureeJours + " jours");
        } else {
            System.out.println("Véhicule non disponible pour la location");
        }
    }

    @Override
    public void libererReservation() {
        if (this.etat == EtatVehicule.LOUE) {
            this.etat = EtatVehicule.DISPONIBLE;
            journaliser("Réservation libérée");
        } else {
            System.out.println("Ce véhicule n'est pas actuellement loué");
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vehicule)) return false;

        Vehicule autre = (Vehicule) obj;

        return Objects.equals(
                this.immatriculation,
                autre.immatriculation
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(immatriculation != null ? immatriculation.toUpperCase() : null);
    }
}
