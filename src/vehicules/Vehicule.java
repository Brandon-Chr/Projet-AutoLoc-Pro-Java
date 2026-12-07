package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;
import java.util.Objects;

/** Véhicule de l'agence (classe abstraite), assurable et réservable. */
public abstract class Vehicule implements Assurable, Reservable {
    private static int compteurVehicules = 0;
    /** Devise utilisée pour les tarifs. */
    public static final String DEVISE = "EUR";

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private double franchise;
    private boolean assure;

    /** Construit un véhicule par défaut. */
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

    /** Construit un véhicule avec ses caractéristiques principales. */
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

    /** Constructeur de copie réservé aux sous-classes. */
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

    /** Calcule le tarif d'une location pour un nombre de jours. */
    public abstract double calculerTarifLocation(int nbJours);

    /** Retourne le nom de la catégorie du véhicule. */
    public abstract String getCategorie();

    /** Affiche une ligne de log pour ce véhicule. */
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    /** Ajoute des kilomètres au compteur. */
    public void rouler(int km) {
        if (km > 0) {
            this.kilometrage += km;
        }
    }

    /** Affiche les informations du véhicule. */
    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque
                + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier
                + ", etat=" + etat + "}");
    }

    /** Retourne le nombre de véhicules créés. */
    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    /** Retourne l'immatriculation. */
    public String getImmatriculation() {
        return immatriculation;
    }

    /** Retourne la marque. */
    public String getMarque() {
        return marque;
    }

    /** Modifie la marque. */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /** Retourne le modèle. */
    public String getModele() {
        return modele;
    }

    /** Modifie le modèle. */
    public void setModele(String modele) {
        this.modele = modele;
    }

    /** Retourne le kilométrage. */
    public int getKilometrage() {
        return kilometrage;
    }

    /** Modifie le kilométrage (refusé s'il est négatif). */
    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif");
        } else {
            this.kilometrage = kilometrage;
        }
    }

    /** Retourne le tarif journalier. */
    public double getTarifJournalier() {
        return tarifJournalier;
    }

    /** Modifie le tarif journalier (refusé s'il est négatif). */
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : le tarif ne peut pas être négatif");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    /** Retourne l'état du véhicule. */
    public EtatVehicule getEtat() {
        return etat;
    }

    /** Modifie l'état du véhicule. */
    public void setEtat(EtatVehicule etat) {
        if (etat != null) {
            this.etat = etat;
        }
    }

    /** Indique si le véhicule est disponible. */
    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /** Retourne la franchise d'assurance. */
    public double getFranchise() {
        return franchise;
    }

    /** Calcule la prime d'assurance journalière. */
    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    /** Indique si le véhicule est assuré. */
    @Override
    public boolean estAssure() {
        return assure;
    }

    /** Souscrit une assurance avec la franchise donnée. */
    @Override
    public void souscrireAssurance(double montantFranchise) {
        if (montantFranchise < 0) {
            System.out.println("Erreur : la franchise ne peut pas être négative");
        } else {
            this.franchise = montantFranchise;
            this.assure = true;
        }
    }

    /** Indique si le véhicule peut être réservé. */
    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /** Passe le véhicule à l'état loué s'il est disponible. */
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

    /** Remet le véhicule à l'état disponible. */
    @Override
    public void libererReservation() {
        if (this.etat == EtatVehicule.LOUE) {
            this.etat = EtatVehicule.DISPONIBLE;
            journaliser("Réservation libérée");
        } else {
            System.out.println("Ce véhicule n'est pas actuellement loué");
        }
    }

    /** Retourne une description du véhicule. */
    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    /** Deux véhicules sont égaux s'ils ont la même immatriculation. */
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

    /** Calcule le hash code à partir de l'immatriculation. */
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation != null ? immatriculation.toUpperCase() : null);
    }
}
