import java.util.Scanner;

public class Vetor4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[15];
        double[] pr1 = new double[15];
        double[] pr2 = new double[15];
        int[] media = new int[15]; // arredondada para inteiro
        String[] sit = new String[15];

        // Entrada de dados
        for (int i = 0; i < 15; i++) {
            // Lê nome (limitando a 30 caracteres)
            String nome;
            do {
                System.out.print("Digite o nome do aluno " + (i + 1) + " (até 30 caracteres): ");
                nome = sc.nextLine();
                if (nome.length() > 30) {
                    System.out.println("O nome deve ter até 30 caracteres.");
                }
            } while (nome.length() > 30);
            nomes[i] = nome;

            // Lê notas
            System.out.print("Digite a 1ª nota: ");
            pr1[i] = sc.nextDouble();
            System.out.print("Digite a 2ª nota: ");
            pr2[i] = sc.nextDouble();
            sc.nextLine(); // consumir quebra de linha

            // Calcula média arredondada
            media[i] = (int) Math.round((pr1[i] + pr2[i]) / 2.0);

            // Define situação
            if (media[i] >= 5) {
                sit[i] = "AP";
            } else {
                sit[i] = "RP";
            }
            System.out.println();
        }

        // Saída formatada
        System.out.println("\n\t\t\tRELAÇÃO FINAL\n");
        System.out.printf("%-4s %-30s %-8s %-8s %-8s %-4s%n",
                "Nº", "Nome", "PR1", "PR2", "Média", "Sit");
        System.out.println("-------------------------------------------------------------------------------");

        for (int i = 0; i < 15; i++) {
            System.out.printf("%-4d %-30s %-8.2f %-8.2f %-8d %-4s%n",
                    (i + 1), nomes[i], pr1[i], pr2[i], media[i], sit[i]);
        }

        sc.close();
    }
}
