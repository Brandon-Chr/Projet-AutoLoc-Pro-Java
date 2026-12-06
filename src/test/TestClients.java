package test;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;

public class TestClients {
    public static void main(String[] args) {
        System.out.println("Etape 1");
        Client c1 = new Client("Dupont", "Alice", "123456", "0601020304", 2002);
        Client c2 = new Client(c1);
        System.out.println(c1);
        System.out.println("Age en 2026 : " + c1.calculerAge(2026) + " ans");
        System.out.println("Copie : " + c2);

        System.out.println("\nEtape 2");
        Client c3 = new Client("Martin", "Bob", "123456", "0699887766", 1999);
        System.out.println("c1 == c3 : " + (c1 == c3));
        System.out.println("c1.equals(c3) : " + c1.equals(c3));
        System.out.println("Total clients créés : " + Client.getCompteurClients());

        System.out.println("\nEtape 3");
        Client[] clients = {
                new Particulier("Durand", "Lucas", "111222", "0611223344", 2000, true),
                new Entreprise("Bernard", "Claire", "333444", "0655667788", 1988, "EfreiTech", "12345678901234")
        };

        for (Client c : clients) {
            System.out.println(c);
            System.out.println("Remise : " + (c.calculerRemise() * 100) + "%");
        }
    }
}
