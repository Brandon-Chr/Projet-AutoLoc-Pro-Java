package test;

import java.util.Scanner;
import vehicules.Vehicule;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Vehicule v1 = new Vehicule();
        System.out.println(v1);

        System.out.print("Entrez la marque : ");
        String marque = sc.nextLine();
        System.out.print("Entrez le modele : ");
        String modele = sc.nextLine();

        Vehicule v2 = new Vehicule("AB-123-CD", marque, modele, 35.0);
        v2.rouler(250);
        System.out.println(v2);

        v2.setTarifJournalier(-15.0);
        v2.setKilometrage(-50);

        Vehicule v3 = new Vehicule("AB-123-CD", "Renault", "Clio", 40.0);
        System.out.println("v2 == v3 : " + (v2 == v3));
        System.out.println("v2.equals(v3) : " + v2.equals(v3));
        System.out.println("hashCode v2 : " + v2.hashCode() + " / hashCode v3 : " + v3.hashCode());

        System.out.println("Nombre total de vehicules crees : " + Vehicule.getCompteurVehicules());

        Vehicule[] parc = new Vehicule[3];
        parc[0] = v1;
        parc[1] = v2;
        parc[2] = new Vehicule("EF-456-GH", "Peugeot", "208", 38.0);

        System.out.println("\nAffichage du tableau de 3 vehicules :");
        for (Vehicule v : parc) {
            System.out.println(v);
        }

        sc.close();
    }
}