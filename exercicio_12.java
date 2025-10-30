package atividade19;

import java.util.Scanner;

public class exercicio_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número na posição " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }
        // Substitui o valor na posição 3 (índice 2) por 0
        numeros[2] = 0;
        System.out.print("Vetor alterado: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        sc.close();
    }
}
