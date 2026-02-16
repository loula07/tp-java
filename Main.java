package src.main.java;

public class Main {
    public static void main(String[] args) {
        LaboConnexion labo = new LaboConnexion();
        labo.open();
        labo.ajouterComposant(101, "Écran LED", 5);
        labo.ajouterComposant(102, "Souris USB", 20);
        labo.reapprovisionner(101, 2);
        System.out.println("\n| ÉTAT DU STOCK - LABORATOIRE |");
        System.out.println("|-------|----------------|----------|");
        labo.afficherStock();
        labo.close();
    }
}
