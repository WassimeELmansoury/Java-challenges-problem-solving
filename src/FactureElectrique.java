import java.util.Scanner;

public class FactureElectrique {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Entrez votre consommation en kWh ");
        int consommation = input.nextInt();

        double montant = 0;

        if (consommation <= 100) {
            montant = consommation * 0.8;
        } else if (consommation <= 300) {
            montant = 100 * 0.8 + (consommation - 100) * 1.2;
        } else {
            montant = 100 * 0.8 + 200 * 1.2 + (consommation - 300) * 1.5;
        }
        double taxe = montant * 0.10;
        double total = montant + taxe;

        System.out.printf("Coût sans taxe : %.2f MAD%n", montant);
        System.out.printf("Taxe appliquée (10%%) : %.2f MAD%n", taxe);
        System.out.printf("Montant final à payer : %.2f MAD%n", total);
    }
}