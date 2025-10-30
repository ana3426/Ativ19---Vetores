package atividade19;

import java.util.Scanner;

public class exercicio_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int contador = 0;
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            vetor[i] = sc.nextInt();
        }
        for (int i = 0; i < 10; i++) {
            if (vetor[i] % 3 == 0) {
                contador++;
            }
        }
        System.out.println("Quantidade de números divisíveis por 3: " + contador);
        sc.close();

    }
}
