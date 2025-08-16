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
public class Farmacia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        
        System.out.println("SISTEMA DE DESCUENTOS DE FARMACIA");
        System.out.println("---------------------------------");
        
        // Solicitar precio original
        System.out.print("Ingrese el costo de los medicamentos: Q");
        double precioOriginal = scanner.nextDouble();
        
        // Validar que el precio sea positivo
        while (precioOriginal <= 0) {
            System.out.println("El precio debe ser mayor a cero.");
            System.out.print("Ingrese el costo de los medicamentos: Q");
            precioOriginal = scanner.nextDouble();
        }
        
        // Calcular descuento y precio final
        double descuento = precioOriginal * 0.10;
        double precioFinal = precioOriginal - descuento;
        
        // Mostrar resultados
        System.out.println("\nDETALLE DE COMPRA");
        System.out.println("----------------");
        System.out.printf("Precio original: Q%.2f%n", precioOriginal);
        System.out.printf("Descuento (10%%): Q%.2f%n", descuento);
        System.out.printf("PRECIO FINAL: Q%.2f%n", precioFinal);
        
        scanner.close();
    }
}
