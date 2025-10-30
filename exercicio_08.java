package atividade19;

import java.util.Scanner;

public class exercicio_08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[6];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(" DIGITE O :" + (i + 1) + "º NUMERO: ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("Resultado:");
        // processando se seu numero é IMPAR ou PAR
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i] + " é Par");
            } else {
                System.out.println(numeros[i] + " é Ímpar");
            }
        }
        sc.close();
    }
}
