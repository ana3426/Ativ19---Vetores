package atividade19;
import java.util.Scanner;

public class exercicio_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[5];

        System.out.println("Digite 5 números inteiros:");

        for (int i = 0; i < 5; i++) {
            vetor[i] = sc.nextInt();
        }

        System.out.print("Vetor digitado: [");
        for (int i = 0; i < 5; i++) {
            System.out.print(vetor[i]);
            if (i < 4) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        sc.close();
    }
}


