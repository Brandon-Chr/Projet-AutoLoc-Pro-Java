package clients;

public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    public Particulier() {
        super();
        System.out.println("Constructeur Particulier par défaut appelé");
        this.estAssurePlusUnAn = false;
    }

    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur Particulier appelé");
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    public Particulier(Particulier p) {
        super(p);
        System.out.println("Constructeur de copie Particulier appelé");
        if (p != null) {
            this.estAssurePlusUnAn = p.estAssurePlusUnAn;
        }
    }

    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise() {
        return 0.05;
    }

    @Override
    public String toString() {
        return "[Particulier] " + super.toString() + " | Assuré > 1 an : " + estAssurePlusUnAn;
    }
}
