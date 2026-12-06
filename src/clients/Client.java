package clients;

import java.util.Objects;

public class Client {
    private static int compteurClients = 0;

    protected String nom;
    protected String prenom;
    protected String numeroPermis;
    protected String telephone;
    protected int anneeNaissance;

    public Client() {
        System.out.println("Constructeur par défaut Client appelé");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
        compteurClients++;
    }

    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        System.out.println("Constructeur d'initialisation Client appelé");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }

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

    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    public double calculerRemise() {
        return 0.0;
    }

    public static int getCompteurClients() {
        return compteurClients;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumeroPermis() {
        return numeroPermis;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        if (anneeNaissance < 1900) {
            System.out.println("Erreur : année de naissance invalide");
        } else {
            this.anneeNaissance = anneeNaissance;
        }
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " (Permis: " + numeroPermis + ", Tél: " + telephone + ", Né en " + anneeNaissance + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroPermis);
    }
}
