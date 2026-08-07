/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circulolibreriamath;

import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class CirculoLibreriaMath {

    /**
     * Ejercicio 2: Uso de la librería Math 
     * Desarrolle un programa que pida al usuario el
     * radio de un círculo. Utilizando la constante Math.PI y la función
     * Math.pow() de la librería matemática de Java, calcule el área y
     * circunferencia de dicho círculo y muestre el resultado al usuario.
     */
    
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);

        //Declarar variables
        double radio = 0;
        double area = 0;
        double circunferencia = 0;

        System.out.print("Por favor, ingrese el radio del circulo: ");
        radio = sc.nextDouble();
        System.out.println("");//espacio

        //Calculo con la libreria matematica de java
        area = Math.PI * Math.pow(radio, 2);
        circunferencia = 2 * Math.PI * radio;

        System.out.println("El area del circulo es: " + area);
        System.out.println("La circunferencia del circulo es: " + circunferencia);

    }//Fin de Main
    
}//Fin de Class
