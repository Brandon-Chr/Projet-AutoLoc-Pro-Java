package clients;

/** Client particulier (remise de 5 %). */
public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    /** Construit un particulier par défaut. */
    public Particulier() {
        super();
        System.out.println("Constructeur Particulier par défaut appelé");
        this.estAssurePlusUnAn = false;
    }

    /** Construit un particulier avec tous ses attributs. */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur Particulier appelé");
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /** Constructeur de copie. */
    public Particulier(Particulier p) {
        super(p);
        System.out.println("Constructeur de copie Particulier appelé");
        if (p != null) {
            this.estAssurePlusUnAn = p.estAssurePlusUnAn;
        }
    }

    /** Indique si le client est assuré depuis plus d'un an. */
    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    /** Modifie l'ancienneté d'assurance du client. */
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /** Retourne la remise du particulier : 0.05. */
    @Override
    public double calculerRemise() {
        return 0.05;
    }

    /** Retourne une description du particulier. */
    @Override
    public String toString() {
        return "[Particulier] " + super.toString() + " | Assuré > 1 an : " + estAssurePlusUnAn;
    }
}
