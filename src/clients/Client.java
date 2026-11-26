package clients;

public class Client {
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;

    private static int compteurClients = 0;

    public Client() {
        System.out.println("Constructeur par defaut Client appele");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
        compteurClients++;
    }

    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        System.out.println("Constructeur d'initialisation Client appele");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        if (anneeNaissance > 1900 && anneeNaissance <= 2026) {
            this.anneeNaissance = anneeNaissance;
        } else {
            System.out.println("Erreur : annee de naissance invalide.");
            this.anneeNaissance = 2000;
        }
        compteurClients++;
    }

    public Client(Client c) {
        System.out.println("Constructeur de copie Client appele");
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

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumeroPermis() {
        return this.numeroPermis;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getAnneeNaissance() {
        return this.anneeNaissance;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        if (anneeNaissance > 1900 && anneeNaissance <= 2026) {
            this.anneeNaissance = anneeNaissance;
        } else {
            System.out.println("Erreur : annee de naissance invalide.");
        }
    }

    public static int getCompteurClients() {
        return compteurClients;
    }

    public int calculerAge(int anneeCourante) {
        return anneeCourante - this.anneeNaissance;
    }

    public void afficherInfos() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return this.prenom + " " + this.nom + " (Permis : " + this.numeroPermis
                + ", Tel : " + this.telephone + ", Ne en " + this.anneeNaissance + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        Client autre = (Client) obj;
        if (this.numeroPermis == null) {
            return autre.numeroPermis == null;
        }
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public int hashCode() {
        if (this.numeroPermis == null) {
            return 0;
        }
        return this.numeroPermis.hashCode();
    }
}