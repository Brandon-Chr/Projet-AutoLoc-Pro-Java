package test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

import location.AgenceLocation;
import location.ContratLocation;

public class TestAgence {

    public static void main(String[] args) {

        // Création de l'agence
        AgenceLocation agence = new AgenceLocation(10, 10, 10);

        // Création des véhicules
        Voiture voiture = new Voiture(
                "AA-111-BB", "Peugeot", "308",
                45.0, 5, "Essence", false
        );

        Moto moto = new Moto(
                "AA-222-BB", "Yamaha", "MT-07",
                30.0, 689
        );

        Utilitaire utilitaire = new Utilitaire(
                "AA-333-BB", "Renault", "Master",
                60.0, 12.0, 1200
        );

        VehiculeLuxe luxe = new VehiculeLuxe(
                "AA-444-BB", "Mercedes", "Classe S",
                250.0, 4, "Essence", true,
                true, new String[]{"WiFi", "Bar"}
        );

        // Ajout des véhicules à l'agence
        agence.ajouterVehicule(voiture);
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(utilitaire);
        agence.ajouterVehicule(luxe);

        // Création des clients
        Client particulier = new Particulier(
                "Dupont", "Jean", "PERMIS001",
                "0612345678", 1995, true
        );

        Client entreprise = new Entreprise(
                "Martin", "Sophie", "PERMIS002",
                "0623456789", 1985,
                "AutoEntreprise", "12345678901234"
        );

        // Ajout des clients
        agence.ajouterClient(particulier);
        agence.ajouterClient(entreprise);

        // Affichage de la flotte
        System.out.println("\n===== FLOTTE DE L'AGENCE =====");
        agence.afficherFlotte();

        // Affichage des véhicules disponibles
        System.out.println("\n===== VEHICULES DISPONIBLES =====");
        agence.afficherVehiculesDisponibles();

        // Création d'une location
        System.out.println("\n===== LOCATION =====");

        ContratLocation contrat = agence.louerVehicule(
                particulier, voiture, 100, 7
        );

        if (contrat != null) {
            System.out.println("Contrat créé avec succès.");
            System.out.println("Montant total : "
                    + contrat.calculerMontantTotal() + " EUR");
        }

        // Vérification des véhicules disponibles après location
        System.out.println("\n===== VEHICULES DISPONIBLES APRES LOCATION =====");
        agence.afficherVehiculesDisponibles();

        // Affichage des statistiques pendant la location
        System.out.println("\n===== STATISTIQUES AVANT RETOUR =====");
        agence.afficherStatistiques();

        // Retour du véhicule et clôture du contrat
        System.out.println("\n===== RETOUR DU VEHICULE =====");
        agence.retournerVehicule("AA-111-BB");

        // Affichage des statistiques après clôture
        System.out.println("\n===== STATISTIQUES APRES RETOUR =====");
        agence.afficherStatistiques();

        // Vérification de la disponibilité après retour
        System.out.println("\n===== VEHICULES DISPONIBLES APRES RETOUR =====");
        agence.afficherVehiculesDisponibles();
    }
}
