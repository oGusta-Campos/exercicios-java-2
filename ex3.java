import java.util.Scanner;

public class ProcuraNomePeloNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[5];

        // Entrada dos nomes
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            nomes[i] = sc.nextLine();
        }

        int num;
        do {
            System.out.print("\nDigite o número da pessoa (1 a 5): ");
            num = sc.nextInt();

            if (num < 1 || num > 5) {
                System.out.println("Número fora do intervalo! Tente novamente.");
            }
        } while (num < 1 || num > 5);

        // Exibe o nome correspondente
        System.out.println("\nNome escolhido: " + nomes[num - 1]);

        sc.close();
    }
}
