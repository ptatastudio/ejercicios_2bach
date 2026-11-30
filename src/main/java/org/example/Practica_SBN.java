package org.example;

import java.util.Scanner;

public class Practica_SBN {
    static void main() {
        Scanner in = new Scanner(System.in);
        System.out.println("Introduce numero");
        String t1 = in.nextLine();

        int resultado = 0;
        int count2 = 0;



        //
        if (t1.length() == 10) {
            //Bucle contar
            for (int i = 0; i<10; i++) {

                count2 = count2+1;

                String c1 = t1.substring(i, (i+1));

                if (i != 9) {
                    System.out.print(" + ");
                    System.out.print(c1);

                } else {
                    System.out.print(c1);
                }

                System.out.print(c1 + "*" + i + " + ");

                int n_c1 = Integer.parseInt(c1);

                resultado = n_c1 + (count2 *i);

            }
            //Imprimir resultados

            System.out.print(" = " + resultado);

        } else {
            System.out.println("Numero no valido");


        }
    }
}

