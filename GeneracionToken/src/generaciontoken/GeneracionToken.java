/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package generaciontoken;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * * Objetivos 
 * 1. Utilizar el ciclo de repeticion DO - WHILE
 * 2. Uso de Nuevas Librerias
 *      a. Random
 * 3. Uso de Otras Funciones de String
 * 
 */
public class GeneracionToken {

    /**
     * * Desarrollar un algoritmo que me permita registrar un dispositivo y
     * generar un token para su sesion de validacion mientras se esta navegando
     * con dicho dispositivo.
     *
     * Contexto del problema: Un sistema de gestión de red necesita registrar
     * nuevos enrutadores (routers) y asignarles una clave de sesión única
     * generada aleatoriamente.      *
     * Sin embargo, el canal de comunicación tiene "ruido", por lo que la
     * generación de la clave no siempre es constante.
     */
    
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);
        Random RD = new Random();

        String nombreEquipo = "a";
        boolean longitudCorrecta = true;
        boolean prefijoCorrecto = true;
        boolean validacionCorrecta = true;
        int tipoCaracter = 0;
        int numToken = 0;
        char letraToken = 'a';
        String token = "s";

        do {
            System.out.println("Ingrese el nombre de su equipo: ");
            nombreEquipo = sc.nextLine().toUpperCase();

            System.out.printf("\nNombre del equipo: %s\n", nombreEquipo);

            longitudCorrecta = nombreEquipo.length() == 8;
            prefijoCorrecto = nombreEquipo.startsWith("RT") || nombreEquipo.startsWith("SW");

            //System.out.println(longitudCorrecta);
            //System.out.println(prefijoCorrecto);
            validacionCorrecta = longitudCorrecta && prefijoCorrecto;

        } while (!validacionCorrecta);//se va a ejecutar almenos una vez, no importa sea true o false
        System.out.println("Registro Correcto");

        while (token.length() < 12) {

            tipoCaracter = RD.nextInt(2);

            if (tipoCaracter == 0) {
                numToken = RD.nextInt(10);
                token = token + numToken;

            } else {
                letraToken = (char) (RD.nextInt(26) + 65);
                token = token + letraToken;
            }//Fin de else
        }

        System.out.printf("Token es: %s", token);

    }//Fin de Main

}//Fin de Class
