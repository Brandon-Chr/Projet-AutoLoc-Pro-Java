package clients;

public class Entreprise extends Client {
    private String raisonSociale;
    private String siret;

    public Entreprise() {
        super();
        System.out.println("Constructeur Entreprise par défaut appelé");
        this.raisonSociale = "N/A";
        this.siret = "N/A";
    }

    public Entreprise(String nom, String prenom, String numeroPermis, String telephone,
                      int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur Entreprise appelé");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    public Entreprise(Entreprise e) {
        super(e);
        System.out.println("Constructeur de copie Entreprise appelé");
        if (e != null) {
            this.raisonSociale = e.raisonSociale;
            this.siret = e.siret;
        }
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    @Override
    public double calculerRemise() {
        return 0.10;
    }

    @Override
    public String toString() {
        return "[Entreprise : " + raisonSociale + ", SIRET : " + siret + "] " + super.toString();
    }
}
