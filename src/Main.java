import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int compra = 1;

        while (true) {
            System.out.println("Lojas Tabajara - Compra " + compra);
            double total = 0;
            int produto = 1;

            while (true) {
                System.out.print("Produto " + produto + ": R$ ");
                double preco = scanner.nextDouble();
                if (preco == 0) {
                    break;
                }
                total += preco;
                produto++;
            }

            System.out.printf("Total: R$ %.2f%n", total);

            System.out.print("Dinheiro: R$ ");
            double dinheiro = scanner.nextDouble();

            double troco = dinheiro - total;
            System.out.printf("Troco: R$ %.2f%n", troco);
            System.out.println();

            compra++;
        }
    }
}
