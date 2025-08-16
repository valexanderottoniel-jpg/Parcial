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
public class Empresa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        
        System.out.println("SISTEMA DE CONTROL DE SUELDOS");
        System.out.println("----------------------------");
        
      
        System.out.print("Ingrese el número de empleados: ");
        int n = scanner.nextInt();
        
        
        while (n <= 0) {
            System.out.println("El número debe ser positivo.");
            System.out.print("Ingrese el número de empleados: ");
            n = scanner.nextInt();
        }
        
      
        int cont100a300 = 0;
        int contMas300 = 0;
        double totalSueldos = 0;
        
      
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el sueldo del empleado #" + (i + 1) + " (Q100-Q500): ");
            double sueldo = scanner.nextDouble();
            
        
            while (sueldo < 100 || sueldo > 500) {
                System.out.println("Sueldo fuera de rango. Debe estar entre Q100 y Q500.");
                System.out.print("Ingrese el sueldo del empleado #" + (i + 1) + " nuevamente: ");
                sueldo = scanner.nextDouble();
            }
            
         
            if (sueldo <= 300) {
                cont100a300++;
            } else {
                contMas300++;
            }
            
            totalSueldos += sueldo;
        }
        
       
        System.out.println("\nINFORME FINAL");
        System.out.println("-------------");
        System.out.println("Empleados que cobran entre Q100 y Q300: " + cont100a300);
        System.out.println("Empleados que cobran más de Q300: " + contMas300);
        System.out.printf("Total gastado en sueldos: Q%.2f%n", totalSueldos);
        
        scanner.close();
    }
}