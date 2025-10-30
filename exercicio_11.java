package atividade19;

import java.util.Scanner;

public class exercicio_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantas idades deseja informar? ");
        int n = sc.nextInt();

        int[] idades = new int[n];
        int soma = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Digite a idade #" + (i + 1) + ": ");
            idades[i] = sc.nextInt();
            soma += idades[i];
        }
        double media = (double) soma / n;
        System.out.println("Média das idades: " + media);

        sc.close();
    }
}


