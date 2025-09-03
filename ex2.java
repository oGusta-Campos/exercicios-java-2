import java.util.Scanner;

public class ImprimeMedia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Vetores para armazenar os dados
        String[] nomes = new String[5];
        double[] pr1 = new double[5];
        double[] pr2 = new double[5];
        double[] media = new double[5];

        // Entrada de dados
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = sc.nextLine();

            System.out.print("Digite a 1ª nota: ");
            pr1[i] = sc.nextDouble();

            System.out.print("Digite a 2ª nota: ");
            pr2[i] = sc.nextDouble();

            sc.nextLine(); // consumir quebra de linha do nextDouble

            media[i] = (pr1[i] + pr2[i]) / 2.0;
            System.out.println(); // espaço entre cadastros
        }

        // Saída de dados (listagem final)
        System.out.println("\n\n\t\t\tRELACAO FINAL\n");
        System.out.println("Nº\tNome\t\tNota1\tNota2\tMédia");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < 5; i++) {
            System.out.printf("%d - %s\t\t%.2f\t%.2f\t%.2f%n",
                    (i + 1), nomes[i], pr1[i], pr2[i], media[i]);
        }

        sc.close();
    }
}
