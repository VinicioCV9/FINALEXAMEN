/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenfinal1;

import java.util.Scanner;

/**
 *
 * @author mvefr
 */
public class empleados {
     public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] edad = new int[100];
        String[] depto = new String[100];

        int total = 0;
        String continuar;

        System.out.println("*** REGISTRO DE EMPLEADOS ***");

        do {
            System.out.println("\nEmpleado numero: " + (total + 1));

            System.out.print("Edad del empleado: ");
            edad[total] = entrada.nextInt();
            entrada.nextLine();

            System.out.println("\nDepartamentos disponibles:");
            System.out.println("[1] RECURSOS HUMANOS");
            System.out.println("[2] CONTABILIDAD");
            System.out.println("[3] INFORMATICA");
            System.out.print("Ingrese opcion: ");
            int op = entrada.nextInt();
            entrada.nextLine();

            switch (op) {
                case 1:
                    depto[total] = "RECURSOS HUMANOS";
                    break;
                case 2:
                    depto[total] = "CONTABILIDAD";
                    break;
                case 3:
                    depto[total] = "INFORMATICA";
                    break;
                default:
                    depto[total] = "RECURSOS HUMANOS";
                    System.out.println(">>> Opcion no valida. Se asigno RECURSOS HUMANOS");
                    break;
            }

            if (edad[total] >= 18) {
                System.out.println(">> El empleado es MAYOR DE EDAD");
            } else {
                System.out.println(">> El empleado es MENOR DE EDAD");
            }

            total++;

            System.out.print("\nDesea agregar otro empleado? (S/N): ");
            continuar = entrada.next().toUpperCase();
            entrada.nextLine();

        } while (continuar.equals("S"));

        int rh = 0, conta = 0, info = 0;
        int rhMayores = 0, contaMayores = 0, infoMayores = 0;
        int rhMenores = 0, contaMenores = 0, infoMenores = 0;

        for (int x = 0; x < total; x++) {
            if (depto[x].equals("RECURSOS HUMANOS")) {
                rh++;
                if (edad[x] >= 18) {
                    rhMayores++;
                } else {
                    rhMenores++;
                }
            }

            if (depto[x].equals("CONTABILIDAD")) {
                conta++;
                if (edad[x] >= 18) {
                    contaMayores++;
                } else {
                    contaMenores++;
                }
            }

            if (depto[x].equals("INFORMATICA")) {
                info++;
                if (edad[x] >= 18) {
                    infoMayores++;
                } else {
                    infoMenores++;
                }
            }
        }

        System.out.println("\n" + "*".repeat(65));
        System.out.println("                  REPORTE FINAL DE EMPLEADOS");
        System.out.println("*".repeat(65));

        System.out.println("\n--- Total de empleados por departamento ---");
        System.out.println("RECURSOS HUMANOS ......... " + rh);
        System.out.println("CONTABILIDAD ............. " + conta);
        System.out.println("INFORMATICA .............. " + info);

        System.out.println("\n--- Empleados mayores de edad por departamento ---");
        System.out.println("RECURSOS HUMANOS ......... " + rhMayores);
        System.out.println("CONTABILIDAD ............. " + contaMayores);
        System.out.println("INFORMATICA .............. " + infoMayores);

        System.out.println("\n--- Empleados menores de edad por departamento ---");
        System.out.println("RECURSOS HUMANOS ......... " + rhMenores);
        System.out.println("CONTABILIDAD ............. " + contaMenores);
        System.out.println("INFORMATICA .............. " + infoMenores);

        System.out.println("\n" + "*".repeat(65));
        System.out.println("Total empleados registrados: " + total);
        System.out.println("*".repeat(65));

        entrada.close();
    }
}

    

