package test;

import interfaces.Maintenable;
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

        Voiture vDefaut = new Voiture();
        vDefaut.afficherInfos();

        Voiture v1 = new Voiture("AB-123-CD", marque, modele, 35.0, 5, "Essence", false);
        v1.afficherInfos();
        v1.rouler(250);
        System.out.print("Après 250 km : ");
        v1.afficherInfos();

        Voiture vCopie = new Voiture(v1);
        vCopie.afficherInfos();

        System.out.println("\nEtape 2");
        v1.setTarifJournalier(-15);
        v1.setKilometrage(-100);

        Voiture a = new Voiture("EF-456-GH", "Peugeot", "208", 40.0, 5, "Essence", false);
        Voiture b = new Voiture("EF-456-GH", "Peugeot", "208", 40.0, 5, "Diesel", true);
        System.out.println("a == b : " + (a == b));
        System.out.println("a.equals(b) : " + a.equals(b));
        System.out.println("Total véhicules créés : " + Vehicule.getCompteurVehicules());

        Vehicule[] tab = {
                new Voiture("AA-101-AA", "Renault", "Clio", 35.0, 5, "Essence", false),
                new Moto("BB-202-BB", "Honda", "CB500", 32.0, 471),
                new Utilitaire("CC-303-CC", "Citroen", "Jumpy", 50.0, 6.0, 1000)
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

        System.out.println("\nEtape 4");
        flotte[0].souscrireAssurance(500.0);
        System.out.println("Assuré : " + flotte[0].estAssure() + ", prime/jour : " + flotte[0].calculerPrimeAssurance() + " EUR");

        flotte[0].rouler(12000);
        for (Vehicule v : flotte) {
            System.out.println(v.getCategorie() + " - Tarif 7 jours : " + v.calculerTarifLocation(7) + " EUR");
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println("Entretien nécessaire pour : " + v.getImmatriculation());
                    m.effectuerEntretien();
                }
            }
        }

        sc.close();
    }
}
