package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import java.util.Locale;
import java.util.Scanner;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class MenuPrincipal {
    private static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    private static AgenceLocation agence = new AgenceLocation(20, 20, 50);

    public static void main(String[] args) {
        chargerDonnees();
        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1:
                    ajouterVehicule();
                    break;
                case 2:
                    ajouterClient();
                    break;
                case 3:
                    louerVehicule();
                    break;
                case 4:
                    retournerVehicule();
                    break;
                case 5:
                    agence.afficherFlotte();
                    break;
                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;
                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;
                case 8:
                    effectuerEntretien();
                    break;
                case 9:
                    agence.afficherStatistiques();
                    break;
                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Option invalide");
            }
        } while (choix != 0);
        sc.close();
    }

    // ---------- Affichage du menu ----------

    private static void afficherMenu() {
        System.out.println();
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }

    // ---------- Lecture sécurisée ----------

    private static int lireEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.println("Saisie invalide, entrez un nombre entier.");
            sc.next();
            System.out.print(message);
        }
        int valeur = sc.nextInt();
        sc.nextLine();
        return valeur;
    }

    private static double lireDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.println("Saisie invalide, entrez un nombre (avec un point pour les décimales).");
            sc.next();
            System.out.print(message);
        }
        double valeur = sc.nextDouble();
        sc.nextLine();
        return valeur;
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    private static boolean lireOuiNon(String message) {
        String reponse = lireTexte(message + " (o/n) : ");
        while (!reponse.equalsIgnoreCase("o") && !reponse.equalsIgnoreCase("n")) {
            System.out.println("Répondez par o ou n.");
            reponse = lireTexte(message + " (o/n) : ");
        }
        return reponse.equalsIgnoreCase("o");
    }

    // ---------- Données de démonstration ----------

    private static void chargerDonnees() {
        agence.ajouterClient(new Particulier("Durand", "Lucas", "111222", "0611223344", 2000, true));
        agence.ajouterClient(new Entreprise("Bernard", "Claire", "333444", "0655667788", 1988,
                "EfreiTech", "12345678901234"));

        Voiture peugeot = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        peugeot.rouler(12000);
        agence.ajouterVehicule(peugeot);
        agence.ajouterVehicule(new Voiture("AA-555-BB", "Renault", "Clio", 35.0, 5, "Essence", false));
        agence.ajouterVehicule(new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689));
        agence.ajouterVehicule(new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200));
        agence.ajouterVehicule(new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4,
                "Essence", true, true, new String[] {"WiFi", "Bar"}));

        System.out.println("Jeu de données chargé : 2 clients et 5 véhicules.");
    }

    // ---------- Option 1 : ajouter un véhicule ----------

    private static void ajouterVehicule() {
        System.out.println("1. Voiture  2. Moto  3. Utilitaire  4. Véhicule de luxe");
        int categorie = lireEntier("Catégorie : ");
        if (categorie < 1 || categorie > 4) {
            System.out.println("Catégorie invalide");
            return;
        }

        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier : ");

        Vehicule v = null;
        if (categorie == 1) {
            int places = lireEntier("Nombre de places : ");
            String carburant = lireTexte("Carburant : ");
            boolean auto = lireOuiNon("Boîte automatique");
            v = new Voiture(immat, marque, modele, tarif, places, carburant, auto);
        } else if (categorie == 2) {
            int cylindree = lireEntier("Cylindrée (cm3) : ");
            v = new Moto(immat, marque, modele, tarif, cylindree);
        } else if (categorie == 3) {
            double volume = lireDouble("Volume de chargement (m3) : ");
            double capacite = lireDouble("Capacité de charge (kg) : ");
            v = new Utilitaire(immat, marque, modele, tarif, volume, capacite);
        } else {
            int places = lireEntier("Nombre de places : ");
            String carburant = lireTexte("Carburant : ");
            boolean auto = lireOuiNon("Boîte automatique");
            boolean chauffeur = lireOuiNon("Chauffeur inclus");
            String[] options = lireTexte("Options (séparées par des virgules) : ").split(",");
            v = new VehiculeLuxe(immat, marque, modele, tarif, places, carburant, auto, chauffeur, options);
        }

        if (agence.ajouterVehicule(v)) {
            System.out.println("Véhicule ajouté avec succès.");
        }
    }

    // ---------- Option 2 : ajouter un client ----------

    private static void ajouterClient() {
        System.out.println("1. Particulier  2. Entreprise");
        int type = lireEntier("Type de client : ");
        if (type != 1 && type != 2) {
            System.out.println("Type invalide");
            return;
        }

        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String telephone = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ");

        Client c;
        if (type == 1) {
            boolean assure = lireOuiNon("Assuré depuis plus d'un an");
            c = new Particulier(nom, prenom, permis, telephone, annee, assure);
        } else {
            String raison = lireTexte("Raison sociale : ");
            String siret = lireTexte("SIRET : ");
            c = new Entreprise(nom, prenom, permis, telephone, annee, raison, siret);
        }

        if (agence.ajouterClient(c)) {
            System.out.println("Client ajouté avec succès.");
        }
    }

    // ---------- Option 3 : louer un véhicule ----------

    private static void louerVehicule() {
        String permis = lireTexte("Numéro de permis du client : ");
        Client c = agence.rechercherClientParPermis(permis);
        if (c == null) {
            System.out.println("Client introuvable");
            return;
        }

        String immat = lireTexte("Immatriculation du véhicule : ");
        Vehicule v = agence.rechercherParImmatriculation(immat);
        if (v == null) {
            System.out.println("Véhicule introuvable");
            return;
        }

        int debut = lireEntier("Jour de début (1 à 365) : ");
        if (debut < 1 || debut > 365) {
            System.out.println("Jour invalide");
            return;
        }
        int duree = lireEntier("Durée en jours : ");

        ContratLocation contrat = agence.louerVehicule(c, v, debut, duree);
        if (contrat != null) {
            System.out.println(contrat);
            System.out.println(String.format("Montant total : %.2f %s",
                    contrat.calculerMontantTotal(), Vehicule.DEVISE));
        }
    }

    // ---------- Option 4 : retourner un véhicule ----------

    private static void retournerVehicule() {
        String immat = lireTexte("Immatriculation du véhicule : ");
        agence.retournerVehicule(immat);
    }

    // ---------- Option 8 : entretien ----------

    private static void effectuerEntretien() {
        String immat = lireTexte("Immatriculation du véhicule : ");
        agence.effectuerEntretien(immat);
    }
}