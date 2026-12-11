package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Saludo {
    public void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String[] v = br.readLine().split(" ");
        int c1 = Integer.parseInt(v[0]);
        int c2 = Integer.parseInt(v[1]);

        for (int i = 0; i<c1; i++) {


            if (c2==1) {

                String nom = br.readLine();
                System.out.println("Hola " +  nom);

            } else {
            System.out.println("Hola OICV");


            }
        }
    }

}

