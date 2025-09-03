import java.util.Scanner;

public class Vetor2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] num = new int[15];

        // Entrada dos números
        for (int i = 0; i < 15; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            num[i] = sc.nextInt();
        }

        // Saída formatada
        System.out.println("\nRELAÇÃO DOS NÚMEROS:\n");
        for (int i = 0; i < 15; i++) {
            System.out.print((i + 1) + " - " + num[i]);
            if (num[i] % 2 == 0) {
                System.out.println(" é PAR");
            } else {
                System.out.println(" é ÍMPAR");
            }
        }

        sc.close();
    }
}
