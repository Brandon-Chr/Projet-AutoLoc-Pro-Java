package location;

import clients.Client;
import vehicules.Vehicule;
import java.util.Objects;

/** Contrat de location reliant un client, un véhicule et une période. */
public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;


    // Constructeur
    /** Crée un contrat et réserve le véhicule. */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        if (c == null || v == null || dureeJours <= 0) {
            throw new IllegalArgumentException("Client, véhicule ou durée invalide");
        }

        if (!v.estDisponiblePourReservation()) {
            throw new IllegalArgumentException("Véhicule non disponible");
        }

        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;

        this.vehicule.reserver(this.client, this.dureeJours);
    }

    // Méthodes
    /** Calcule le montant du contrat après remise du client. */
    public double calculerMontantTotal() {
        return this.vehicule.calculerTarifLocation(this.dureeJours)
                * (1 - this.client.calculerRemise());
    }
//petites methodes dans le bon
    /** Clôture le contrat et libère le véhicule. */
    public void cloturerContrat() {
        this.cloture = true;
        this.vehicule.libererReservation();
    }

    /** Retourne le client. */
    public Client getClient() {
        return client;
    }

    /** Retourne le véhicule loué. */
    public Vehicule getVehicule() {
        return vehicule;
    }

    /** Retourne le jour de début. */
    public int getDateDebut() {
        return dateDebut;
    }

    /** Retourne la durée en jours. */
    public int getDureeJours() {
        return dureeJours;
    }

    /** Indique si le contrat est clôturé. */
    public boolean isCloture() {
        return cloture;
    }

    /** Retourne une description du contrat. */
    @Override
    public String toString() {
        return "ContratLocation{" +
                "client=" + client +
                ", vehicule=" + vehicule +
                ", dateDebut=" + dateDebut +
                ", dureeJours=" + dureeJours +
                ", montantTotal=" + calculerMontantTotal() +
                ", cloture=" + cloture +
                '}';
    }

    /** Deux contrats sont égaux s'ils ont même client, véhicule et date de début. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return dateDebut == autre.dateDebut
                && client.equals(autre.client)
                && vehicule.equals(autre.vehicule);
    }

    /** Calcule le hash code à partir du client, du véhicule et de la date de début. */
    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }
}
