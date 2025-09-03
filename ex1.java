import java.util.Scanner;

public class MenuFrases {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        
        do {
            System.out.println("\nMENU");
            System.out.println("1 - Imprime o comprimento da frase");
            System.out.println("2 - Imprime os dois primeiros e os dois últimos caracteres da frase");
            System.out.println("3 - Imprime a frase espelhada");
            System.out.println("4 - Termina o algoritmo");
            System.out.print("OPÇÃO: ");
            op = sc.nextInt();
            sc.nextLine(); // consumir quebra de linha do nextInt

            switch (op) {
                case 1:
                    System.out.print("Digite uma frase: ");
                    String frase1 = sc.nextLine();
                    System.out.println("Número de caracteres da frase: " + frase1.length());
                    break;

                case 2:
                    System.out.print("Digite uma frase: ");
                    String frase2 = sc.nextLine();
                    if (frase2.length() >= 2) {
                        String primeiros = frase2.substring(0, 2);
                        String ultimos = frase2.substring(frase2.length() - 2);
                        System.out.println("Dois primeiros caracteres: " + primeiros);
                        System.out.println("Dois últimos caracteres: " + ultimos);
                    } else {
                        System.out.println("A frase precisa ter pelo menos 2 caracteres.");
                    }
                    break;

                case 3:
                    System.out.print("Digite uma frase: ");
                    String frase3 = sc.nextLine();
                    StringBuilder invertida = new StringBuilder(frase3);
                    System.out.println("Frase espelhada: " + invertida.reverse());
                    break;

                case 4:
                    System.out.println("Fim do algoritmo.");
                    break;

                default:
                    System.out.println("Opção não disponível.");
            }
        } while (op != 4);

        sc.close();
    }
}
