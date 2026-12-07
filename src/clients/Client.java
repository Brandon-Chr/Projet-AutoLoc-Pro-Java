package clients;

import java.util.Objects;


/**
 * Client de l'agence AutoLoc Pro, identifié par son numéro de permis.
 * Classe mère de {@link Particulier} et {@link Entreprise}.
 */
public class Client {
    private static int compteurClients = 0;

    protected String nom;
    protected String prenom;
    protected String numeroPermis;
    protected String telephone;
    protected int anneeNaissance;


    /** Construit un client par défaut (chaînes à "N/A", année de naissance 2000). */
    public Client() {
        System.out.println("Constructeur par défaut Client appelé");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
        compteurClients++;
    }


    /**
     * Construit un client avec tous ses attributs.
     *
     * @param nom nom de famille
     * @param prenom prénom
     * @param numeroPermis numéro de permis de conduire (identifiant du client)
     * @param telephone numéro de téléphone
     * @param anneeNaissance année de naissance
     */
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        System.out.println("Constructeur d'initialisation Client appelé");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }


    /**
     * Constructeur de copie.
     *
     * @param c le client à copier (valeurs par défaut si {@code null})
     */
    public Client(Client c) {
        System.out.println("Constructeur de copie Client appelé");
        if (c != null) {
            this.nom = c.nom;
            this.prenom = c.prenom;
            this.numeroPermis = c.numeroPermis;
            this.telephone = c.telephone;
            this.anneeNaissance = c.anneeNaissance;
        } else {
            this.nom = "N/A";
            this.prenom = "N/A";
            this.numeroPermis = "N/A";
            this.telephone = "N/A";
            this.anneeNaissance = 2000;
        }
        compteurClients++;
    }


    /**
     * Calcule l'âge du client.
     *
     * @param anneeCourante l'année en cours
     * @return l'âge en années
     */
    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }


    /**
     * Retourne la remise accordée au client sur le montant d'un contrat.
     *
     * @return la remise sous forme de fraction (0.0 par défaut, redéfinie dans les sous-classes)
     */
    public double calculerRemise() {
        return 0.0;
    }


    /**
     * Retourne le nombre total de clients créés.
     *
     * @return le compteur de clients
     */
    public static int getCompteurClients() {
        return compteurClients;
    }

    
    /** @return le nom */
    public String getNom() {
        return nom;
    }

    
     /** @param nom le nouveau nom */
    public void setNom(String nom) {
        this.nom = nom;
    }


     /** @return le prénom */
    public String getPrenom() {
        return prenom;
    }


    /** @param prenom le nouveau prénom */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


     /** @return le numéro de permis */
    public String getNumeroPermis() {
        return numeroPermis;
    }


    /** @return le téléphone */
    public String getTelephone() {
        return telephone;
    }


    /** @param telephone le nouveau téléphone */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    
    /** @return l'année de naissance */
    public int getAnneeNaissance() {
        return anneeNaissance;
    }


    /**
     * Modifie l'année de naissance. Une année antérieure à 1900 est refusée
     * (un message d'erreur est affiché et la valeur est ignorée).
     *
     * @param anneeNaissance la nouvelle année de naissance
     */
    public void setAnneeNaissance(int anneeNaissance) {
        if (anneeNaissance < 1900) {
            System.out.println("Erreur : année de naissance invalide");
        } else {
            this.anneeNaissance = anneeNaissance;
        }
    }


    /** @return une description du client (prénom, nom, permis, téléphone, année de naissance) */
    @Override
    public String toString() {
        return prenom + " " + nom + " (Permis: " + numeroPermis + ", Tél: " + telephone + ", Né en " + anneeNaissance + ")";
    }


    /** Deux clients sont égaux s'ils ont le même numéro de permis. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Client)) return false;
        Client autre = (Client) obj;

        return Objects.equals(this.numeroPermis, autre.numeroPermis);
    }


    /** Le hash code est calculé à partir du numéro de permis. */
    @Override
    public int hashCode() {
        return Objects.hash(numeroPermis);
    }
}
