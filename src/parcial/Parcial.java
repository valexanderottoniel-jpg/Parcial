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
public class Parcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[10];
        
        System.out.println("SISTEMA DE EVALUACIÓN DE NOTAS");
        System.out.println("------------------------------");
        
       
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese la nota #" + (i + 1) + " (0-10): ");
            notas[i] = scanner.nextDouble();
            
           
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.println("Nota inválida. Debe estar entre 0 y 10.");
                System.out.print("Ingrese la nota #" + (i + 1) + " nuevamente: ");
                notas[i] = scanner.nextDouble();
            }
        }
        
        
        System.out.println("\nRESULTADOS:");
        System.out.println("-----------");
        for (int i = 0; i < 10; i++) {
            System.out.print("Nota #" + (i + 1) + ": " + notas[i] + " - ");
            
            if (notas[i] > 7) {
                System.out.println("PROMOCIONADO");
            } else if (notas[i] >= 4 && notas[i] <= 7) {
                System.out.println("REGULAR");
            } else {
                System.out.println("REPROBADO");
            }
        }
        
        scanner.close();
    }
}