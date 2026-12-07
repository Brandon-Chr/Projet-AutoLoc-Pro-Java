package clients;

/** Client professionnel (remise de 10 %). */
public class Entreprise extends Client {
    private String raisonSociale;
    private String siret;

    /** Construit une entreprise par défaut. */
    public Entreprise() {
        super();
        System.out.println("Constructeur Entreprise par défaut appelé");
        this.raisonSociale = "N/A";
        this.siret = "N/A";
    }

    /** Construit une entreprise avec tous ses attributs. */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone,
                      int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur Entreprise appelé");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    /** Constructeur de copie. */
    public Entreprise(Entreprise e) {
        super(e);
        System.out.println("Constructeur de copie Entreprise appelé");
        if (e != null) {
            this.raisonSociale = e.raisonSociale;
            this.siret = e.siret;
        }
    }

    /** Retourne la raison sociale. */
    public String getRaisonSociale() {
        return raisonSociale;
    }

    /** Modifie la raison sociale. */
    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    /** Retourne le numéro SIRET. */
    public String getSiret() {
        return siret;
    }

    /** Modifie le numéro SIRET. */
    public void setSiret(String siret) {
        this.siret = siret;
    }

    /** Retourne la remise de l'entreprise : 0.10. */
    @Override
    public double calculerRemise() {
        return 0.10;
    }

    /** Retourne une description de l'entreprise. */
    @Override
    public String toString() {
        return "[Entreprise : " + raisonSociale + ", SIRET : " + siret + "] " + super.toString();
    }
}
