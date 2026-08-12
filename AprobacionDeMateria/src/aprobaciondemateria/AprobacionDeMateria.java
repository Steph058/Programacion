/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aprobaciondemateria;

import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class AprobacionDeMateria {

    /**
     * Ejercicio 1:
     * Sistema de Aprobación de Materia
     * Se tiene que escribir un programa que
     * solicite al usuario el nombre del estudiante (tipo string) y las
     * calificaciones obtenidas en dos exámenes parciales (tipo double). El
     * programa debe calcular el promedio final. Si el promedio es mayor o igual
     * a 65.0, debe mostrar un mensaje indicando que el estudiante está
     * "Aprobado". De lo contrario, debe mostrar "Reprobado". Requisito
     * estricto: Solo puedes usar una estructura if/else simple.
     *
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        //Declaracion de variables
        String nomEstudiante = "A";
        double nota1 = 0;
        double nota2 = 0;
        double promedioFinal = 0;
        
        System.out.println("Buenas tardes..");
        System.out.println("Por favor, ingresar su nombre: ");
        nomEstudiante = sc.next();
        System.out.println("");
        
        sc.nextLine(); //Limpiar el Buffer
        
        System.out.print("Ingrese la primera nota obtenida en el parcial: ");
        nota1 = sc.nextDouble();
        System.out.print("Ingrese la segunda nota obtenida en el parcial: ");
        nota2 = sc.nextDouble();
        System.out.println("");
        
        //Calculo del promedio final
        promedioFinal = (nota1 + nota2) / 2;
        
        if (promedioFinal >= 65.0) {
            System.out.println("Usted esta 'APROBADO' ");  
        } else {
            System.out.println("Usted esta 'REPROBADO' ");
        }

    }// Fin de Main
    
}//Fin de Class
