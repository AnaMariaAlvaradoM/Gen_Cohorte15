package cj8_Control_Flow;

import java.util.Scanner;

public class Pruebas {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.print("Destinatario: ");
        String destinatario = sc.next();
        System.out.println("Leí: " + destinatario);


        double[] pesosCajas = {12.5, 8.0, 14.2};
        for (double peso : pesosCajas) {
            System.out.println("Caja de " + peso + " kg");
        }

        sc.close();
    }
}
