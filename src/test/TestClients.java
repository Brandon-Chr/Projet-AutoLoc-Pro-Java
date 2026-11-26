package test;

import clients.Client;

public class TestClients {
    public static void main(String[] args) {
        Client c1 = new Client("Dupont", "Lucas", "PERMIS-123", "0612345678", 2002);
        Client c2 = new Client("Martin", "Julie", "PERMIS-123", "0698765432", 2001);
        Client c3 = new Client(c1);

        System.out.println(c1);
        System.out.println("Age de " + c1.getPrenom() + " : " + c1.calculerAge(2026) + " ans");

        c1.setAnneeNaissance(1850);

        System.out.println("c1 == c2 : " + (c1 == c2));
        System.out.println("c1.equals(c2) : " + c1.equals(c2));
        System.out.println("c1.equals(c3) : " + c1.equals(c3));
        System.out.println("hashCode c1 : " + c1.hashCode() + " / hashCode c2 : " + c2.hashCode());

        System.out.println("Nombre total de clients crees : " + Client.getCompteurClients());
    }
}