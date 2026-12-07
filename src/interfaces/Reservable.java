package interfaces;

import clients.Client;

/** Comportement d'un élément pouvant être réservé par un client. */
public interface Reservable {
    /** Indique si l'élément peut être réservé. */
    boolean estDisponiblePourReservation();
    /** Réserve l'élément pour un client. */
    void reserver(Client client, int dureeJours);
    /** Libère la réservation. */
    void libererReservation();
}