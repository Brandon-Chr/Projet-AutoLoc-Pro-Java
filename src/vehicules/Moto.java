package vehicules;

public class Moto extends Vehicule {
    private int cylindree;

    public Moto() {
        super();
        System.out.println("Constructeur Moto par défaut appelé");
        this.cylindree = 125;
    }

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Moto appelé");
        this.cylindree = cylindree;
    }

    public Moto(Moto m) {
        super(m);
        System.out.println("Constructeur de copie Moto appelé");
        if (m != null) {
            this.cylindree = m.cylindree;
        } else {
            this.cylindree = 125;
        }
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String toString() {
        return super.toString() + " | Moto (" + cylindree + " cm3)";
    }
}
