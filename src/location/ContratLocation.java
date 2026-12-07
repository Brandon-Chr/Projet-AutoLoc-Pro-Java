package location;

import clients.Client;
import vehicules.Vehicule;

public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;


    // Constructeur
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
    public double calculerMontantTotal() {
        return this.vehicule.calculerTarifLocation(this.dureeJours)
                * (1 - this.client.calculerRemise());
    }
//petites methodes dans le bon
    public void cloturerContrat() {
        this.cloture = true;
        this.vehicule.libererReservation();
    }

    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public boolean isCloture() {
        return cloture;
    }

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
}