package test;

import java.util.Scanner;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Etape 1");
        System.out.print("Marque du véhicule : ");
        String marque = sc.nextLine();
        System.out.print("Modèle du véhicule : ");
        String modele = sc.nextLine();

        Vehicule vDefaut = new Vehicule();
        vDefaut.afficherInfos();

        Vehicule v1 = new Vehicule("AB-123-CD", marque, modele, 35.0);
        v1.afficherInfos();
        v1.rouler(250);
        System.out.print("Après 250 km : ");
        v1.afficherInfos();

        Vehicule vCopie = new Vehicule(v1);
        vCopie.afficherInfos();

        System.out.println("\nEtape 2");
        v1.setTarifJournalier(-15);
        v1.setKilometrage(-100);

        Vehicule a = new Vehicule("EF-456-GH", "Peugeot", "208", 40.0);
        Vehicule b = new Vehicule("EF-456-GH", "Peugeot", "208", 40.0);
        System.out.println("a == b : " + (a == b));
        System.out.println("a.equals(b) : " + a.equals(b));
        System.out.println("Total véhicules créés : " + Vehicule.getCompteurVehicules());

        Vehicule[] tab = {
                new Vehicule("AA-101-AA", "Renault", "Clio", 35.0),
                new Vehicule("BB-202-BB", "Ford", "Fiesta", 32.0),
                new Vehicule("CC-303-CC", "Opel", "Corsa", 34.0)
        };
        for (Vehicule v : tab) {
            System.out.println(v);
        }

        System.out.println("\nEtape 3");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                        true, new String[] { "WiFi", "Bar" })
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("Peut transporter 800 kg : " + u.peutTransporter(800));
            }
        }

        sc.close();
    }
}
