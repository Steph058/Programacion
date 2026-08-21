/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversordeunidades;

import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class ConversorDeUnidades {

    /**
     * 2. Conversor de Unidades Físicas (Uso Do-while) Un menú interactivo que
     * permita al usuario convertir medidas de longitud y peso. El menú debe
     * mostrar las opciones: 1) Metros a Pies, 2) Kilogramos a Libras, 3)
     * Centímetros a Pulgadas, y 4) Salir. • Validación: Se debe pedir la
     * magnitud a convertir. Una longitud o un peso nunca pueden ser negativos.
     * Si el usuario ingresa un valor menor a cero, debe mostrarse un mensaje de
     * error y volver a pedir el dato. • Operación: Utiliza una estructura
     * switch para procesar la opción elegida y realizar la operación aritmética
     * correspondiente. El menú debe repetirse usando do-while hasta que el
     * usuario elija la opción 4.
     *
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);

        //Decalaracion de variables
        int opc = 0;
        double valor = 0;
        double resultado = 0;

        do {
            System.out.println("");
            System.out.println("===================================");
            System.out.println("|      CONVERSOR DE UNIDADES      |");
            System.out.println("===================================");
            System.out.println("| 1. Metros a Pies                |");
            System.out.println("| 2. Kilogramos a Libras          |");
            System.out.println("| 3. Centimetros a Pulgadas       |");
            System.out.println("| 4. Salir                        |");
            System.out.println("===================================");
            System.out.print("Seleccione una opcion: ");
            opc = sc.nextInt();

            System.out.println("");

            switch (opc) {
                case 1:
                    System.out.print("Ingrese la cantidad de metros: ");
                    valor = sc.nextDouble();

                    while (valor < 0) {
                        System.out.println("Error. El valor no puede ser negativo.");
                        System.out.println("Ingrese nuevamente la cantidad: ");
                        valor = sc.nextDouble();
                    }

                    resultado = valor * 3.28084;

                    System.out.printf("Resultado: %.2f pies\n", resultado);

                    break;

                case 2:
                    System.out.print("Ingrese la cantidad de kilogramos: ");
                    valor = sc.nextDouble();

                    while (valor < 0) {
                        System.out.println("Error. El valor no puede ser negativo.");
                        System.out.println("Ingrese nuevamente la cantidad: ");
                        valor = sc.nextDouble();
                    }

                    resultado = valor * 2.20462;

                    System.out.printf("Resultado: %.2f libras\n", resultado);

                    break;

                case 3:

                    System.out.print("Ingrese la cantidad de centimetros: ");
                    valor = sc.nextDouble();

                    while (valor < 0) {
                        System.out.println("Error. El valor no puede ser negativo.");
                        System.out.println("Ingrese nuevamente la cantidad: ");
                        valor = sc.nextDouble();
                    }

                    resultado = valor * 0.393701;

                    System.out.printf("Resultado: %.2f pulgadas\n", resultado);

                    break;

                case 4:
                    System.out.println("El programa a finalizado.");

                    break;

                default:

                    System.out.println("Opcion no valida. Intente nuevamente.");
            }

        } while (!(opc == 4));

    }//Fin de Main

}//Fin de Class
