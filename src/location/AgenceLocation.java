package location;

import clients.Client;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import vehicules.EtatVehicule;
import interfaces.Maintenable;
import java.util.ArrayList;

public class AgenceLocation {

    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    //Constructeur bien beau :
    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];

        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    //ajouter vehicule
    public boolean ajouterVehicule(Vehicule v) {

        if (v == null || nbVehicules >= flotte.length) {
            return false;
        }

        for (int i = 0; i < nbVehicules; i++) {

            if (flotte[i].equals(v)) {
                System.out.println("Ce véhicule existe déjà.");
                return false;
            }
        }

        flotte[nbVehicules] = v;
        nbVehicules++;

        System.out.println("Véhicule ajouté avec succès.");
        return true;
    }

    // ajouter client
    public boolean ajouterClient(Client c) {

        if (c == null || nbClients >= clients.length) {
            return false;
        }

        for (int i = 0; i < nbClients; i++) {

            if (clients[i].equals(c)) {
                System.out.println("Ce client existe déjà.");
                return false;
            }
        }

        clients[nbClients] = c;
        nbClients++;

        System.out.println("Client ajouté avec succès.");
        return true;
    }


    //recherche
    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i=0; i<nbVehicules; i++) {
            if(flotte[i].getImmatriculation().equals(immat)) {
                return flotte[i];
            }
        }
        return null;
    }
    public Client rechercherClientParPermis(String numeroPermis) {

        for (int i = 0; i < nbClients; i++) {

            if (clients[i].getNumeroPermis().equals(numeroPermis)) {
                return clients[i];
            }
        }

        return null;
    }

    //affichage flotte :
    public void afficherFlotte() {

        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    //filtrage
    public void afficherVehiculesDisponibles(){
        for (int i = 0; i < nbVehicules; i++) {

            if (flotte[i].isDisponible()) {
                System.out.println(flotte[i]);
            }
        }
    }

    //location
    public ContratLocation louerVehicule(
            Client c, Vehicule v, int dateDebut, int duree) {

        if (v == null || c == null) {
            System.out.println("Client ou véhicule invalide.");
            return null;
        }

        if (nbContrats >= contrats.length) {
            System.out.println("Le tableau des contrats est plein.");
            return null;
        }

        if (!v.estDisponiblePourReservation()) {
            System.out.println("Ce véhicule n'est pas disponible.");
            return null;
        }

        ContratLocation contrat =
                new ContratLocation(c, v, dateDebut, duree);

        contrats[nbContrats] = contrat;
        nbContrats++;

        System.out.println("Location effectuée avec succès.");

        return contrat;
    }

    //retour
    public boolean retournerVehicule(String immat) {

        Vehicule v = rechercherParImmatriculation(immat);

        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return false;
        }

        for (int i = 0; i < nbContrats; i++) {

            if (contrats[i].getVehicule().equals(v)
                    && !contrats[i].isCloture()) {

                contrats[i].cloturerContrat();

                System.out.println("Véhicule retourné avec succès.");
                return true;
            }
        }

        System.out.println("Aucun contrat en cours pour ce véhicule.");
        return false;
    }

    //statistiques
    public void afficherStatistiques() {

        double chiffreAffaires = 0.0;
        int nbLoues = 0;
        int nbAReviser = 0;

        for (int i = 0; i < nbContrats; i++) {

            if (contrats[i].isCloture()) {
                chiffreAffaires += contrats[i].calculerMontantTotal();
            }
        }

        for (int i = 0; i < nbVehicules; i++) {

            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues++;
            }

            if (flotte[i] instanceof Maintenable) {

                Maintenable m = (Maintenable) flotte[i];

                if (m.necessiteEntretien()) {
                    nbAReviser++;
                }
            }
        }

        double tauxOccupation = 0.0;

        if (nbVehicules > 0) {
            tauxOccupation = (double) nbLoues / nbVehicules * 100;
        }

        System.out.println("===== STATISTIQUES AGENCE =====");
        System.out.println("Chiffre d'affaires : " + chiffreAffaires + " EUR");
        System.out.println("Taux d'occupation : " + tauxOccupation + " %");
        System.out.println("Véhicules à réviser : " + nbAReviser);
    }

    //comptage
    public void compterVehiculesParCategorie() {

        int nbVoitures = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;
        int nbVehiculesLuxe = 0;

        for (int i = 0; i < nbVehicules; i++) {

            if (flotte[i] instanceof VehiculeLuxe) {
                nbVehiculesLuxe++;
            }
            else if (flotte[i] instanceof Voiture) {
                nbVoitures++;
            }
            else if (flotte[i] instanceof Moto) {
                nbMotos++;
            }
            else if (flotte[i] instanceof Utilitaire) {
                nbUtilitaires++;
            }
        }

        System.out.println("===== VEHICULES PAR CATEGORIE =====");
        System.out.println("Voitures : " + nbVoitures);
        System.out.println("Motos : " + nbMotos);
        System.out.println("Utilitaires : " + nbUtilitaires);
        System.out.println("Véhicules de luxe : " + nbVehiculesLuxe);
    }

    //filtrage
    public void afficherVehiculesAEntretenir() {

        for (int i = 0; i < nbVehicules; i++) {

            if (flotte[i] instanceof Maintenable) {

                Maintenable m = (Maintenable) flotte[i];

                if (m.necessiteEntretien()) {
                    System.out.println(flotte[i]);
                }
            }
        }
    }

    //entretien
    public boolean effectuerEntretien(String immat) {

        Vehicule v = rechercherParImmatriculation(immat);

        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return false;
        }

        if (!(v instanceof Maintenable)) {
            System.out.println("Ce véhicule ne possède pas de maintenance.");
            return false;
        }

        if (v.getEtat() == EtatVehicule.LOUE) {
            System.out.println("Impossible : véhicule actuellement loué.");
            return false;
        }

        Maintenable m = (Maintenable) v;

        m.effectuerEntretien();

        System.out.println("Entretien effectué avec succès.");

        return true;
    }

    //catalogue
    public void afficherCatalogueParCategorie() {

        String[] categories = new String[nbVehicules];
        int nbCategories = 0;

        // Identifier les catégories présentes
        for (int i = 0; i < nbVehicules; i++) {

            String categorie = flotte[i].getCategorie();
            boolean existe = false;

            for (int j = 0; j < nbCategories; j++) {

                if (categories[j].equals(categorie)) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                categories[nbCategories] = categorie;
                nbCategories++;
            }
        }

        // Afficher les véhicules de chaque catégorie
        for (int i = 0; i < nbCategories; i++) {

            System.out.println("\n===== " + categories[i] + " =====");

            for (int j = 0; j < nbVehicules; j++) {

                if (flotte[j].getCategorie().equals(categories[i])) {
                    System.out.println(flotte[j]);
                }
            }
        }
    }

    //historique
    public void afficherHistoriqueClient(String numeroPermis) {

        Client c = rechercherClientParPermis(numeroPermis);

        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }

        System.out.println("===== HISTORIQUE DE "
                + c.getNom() + " " + c.getPrenom() + " =====");

        boolean trouve = false;

        for (int i = 0; i < nbContrats; i++) {

            if (contrats[i].getClient().equals(c)) {

                System.out.println(contrats[i]);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Aucun contrat pour ce client.");
        }
    }
}
