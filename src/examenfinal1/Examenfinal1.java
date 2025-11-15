/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenfinal1;

import java.util.Scanner;

/**
 *
 * @author mvefr
 */
public class Examenfinal1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   
        Scanner scanner = new Scanner(System.in);
        int[] codigos = new int[100];
        String[] alimentos = new String[100];
        int[] cantidades = new int[100];
        double[] precios = new double[100];
        double[] totales = new double[100];

        int contador = 0;
        String respuesta;

        System.out.println(" SISTEMA DE PEDIDOS - RESTAURANTE ");
        do {
            System.out.println("- NUEVO PEDIDO -");

            System.out.print("Ingrese el codigo: ");
            codigos[contador] = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese el alimento: ");
            alimentos[contador] = scanner.nextLine();

            System.out.print("Ingrese la cantidad: ");
            cantidades[contador] = scanner.nextInt();

            System.out.print("Ingrese el precio: Q");
            precios[contador] = scanner.nextDouble();

            
            totales[contador] = cantidades[contador] * precios[contador];

            System.out.println("Total del pedido: Q" + String.format("%.2f", totales[contador]));

            contador++;

            System.out.print("¿Desea continuar? (S/N): ");
            respuesta = scanner.next().toUpperCase();
            scanner.nextLine();
            System.out.println();

        } while (respuesta.equals("S"));

        
        System.out.println("" + "=".repeat(60));
        System.out.println("PEDIDOS INGRESADOS");
        System.out.println("=".repeat(60));

        double totalGeneral = 0;

        for (int i = 0; i < contador; i++) {
            System.out.println("Pedido #" + (i + 1));
            System.out.println("Codigo: " + codigos[i]);
            System.out.println("Alimento: " + alimentos[i]);
            System.out.println("Cantidad: " + cantidades[i]);
            System.out.println("Precio: Q" + String.format("%.2f", precios[i]));
            System.out.println("Total: Q" + String.format("%.2f", totales[i]));
            totalGeneral += totales[i];
        }

        System.out.println("" + "=".repeat(60));
        System.out.println("Total de pedidos: " + contador);
        System.out.println("TOTAL GENERAL: Q" + String.format("%.2f", totalGeneral));
        System.out.println("=".repeat(60));

        scanner.close();
    }
}
