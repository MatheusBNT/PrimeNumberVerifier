package org.example;

import java.util.Scanner;

class EntradaDeDados {
    Verificador verificador = new Verificador();
    Scanner input = new Scanner(System.in);

    //Recebe Entrada de Usuario
    public void EntradaDePrimo() {
        System.out.print("Digite o numero que deseja verificar: ");
        double numPrimo = input.nextDouble();
        verificador.calculoVerificador(numPrimo);
    }
}

public class Verificador {
    public void calculoVerificador(double x) {
        int y = (int) Math.sqrt(x); //recebe a raiz do numero digitado e é utilizado como "length" do "for"
        int j = (int) Math.sqrt(x); //recebe a raiz do numero e divide o numero x ao mesmo tempo que é desincrementado
        for (double i = 0; i < y; i++) {
            if (j != x && j != 1) {
                if (x % j == 0) {
                    System.out.println("Numero não é primo!");
                    return;
                }
                j -= 1;
            }
        }
        System.out.println("Número é primo");
    }
}

