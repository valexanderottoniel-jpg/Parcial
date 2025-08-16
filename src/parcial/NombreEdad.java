/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class NombreEdad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        
        System.out.println("MENÚ DE OPCIONES");
        System.out.println("----------------");
        System.out.println("1. Ingresar nombre y edad");
        System.out.println("2. Calcular descuento de producto");
        System.out.print("Seleccione una opción (1 o 2): ");
        
        int opcion = scanner.nextInt();
        
        switch(opcion) {
            case 1:
              
                scanner.nextLine(); 
                System.out.print("Ingrese su nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Ingrese su edad: ");
                int edad = scanner.nextInt();
                System.out.println("\nDatos ingresados:");
                System.out.println("Nombre: " + nombre);
                System.out.println("Edad: " + edad);
                break;
                
            case 2:
               
                System.out.print("Ingrese el valor del producto: ");
                double valor = scanner.nextDouble();
                double descuento = valor * 0.30;
                double valorFinal = valor - descuento;
                System.out.println("\nRESULTADO:");
                System.out.printf("Valor original: $%.2f%n", valor);
                System.out.printf("Descuento (30%%): $%.2f%n", descuento);
                System.out.printf("VALOR FINAL: $%.2f%n", valorFinal);
                break;
                
            default:
                System.out.println("Opción no válida. Programa terminado.");
        }
        
        scanner.close();
    }
}