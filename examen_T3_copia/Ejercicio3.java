package Examen;

import java.io.*;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        System.out.println("""
                Bienvenido al programa. Seleccione una de las siguientes opciones:
                1. Registrar persona.
                2. Consultar persona.
                """);
        int opcion = new Scanner(System.in).nextInt();
        if (opcion==1){
            System.out.println("Ha seleccionado la opción Registrar persona.");
            System.out.println("Introduzca el nombre de la persona a registrar: ");
            String persona = new Scanner(System.in).nextLine();
            System.out.println("Introduzca ahora el DNI");
            String DNI = new Scanner(System.in).nextLine();
            System.out.println("Introduzca por último la edad.");
            int edad = new Scanner(System.in).nextInt();
            File archivo = new File("datos_personales.txt");
            try {
                PrintWriter pr = new PrintWriter(archivo);
                pr.println(persona);
                pr.println(DNI);
                pr.println(edad);
                pr.close();
            } catch (FileNotFoundException e) {
                System.out.println(e.getMessage());;
            }
        }else if(opcion==2){
            File archivo = new File("datos_personales.txt");
            System.out.println("Ha seleccionado la opción Consultar persona");
            boolean existe = archivo.exists();
            if (existe){
                System.out.println("El archivo si existe.");
                System.out.println("Nombre: " + nombre);
                System.out.println("Dni: " + DNI);
                System.out.println("Edad " + edad);

                /* BufferedReader bfr = new BufferedReader(archivo);
                try {
                   String person = bfr.readLine();
                   String DNI = bfr.readLine();
                   String eda = bfr.readLine();
                   System.out.println("Nombre: " + person);
                   System.out.println("Dni: " + DNI);
                   System.out.println("Edad " + eda);
                   bfr.close()
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                } */

            }else{
                System.out.println("El archivo no existe.");
            }
        }else{
            System.out.println("No ha seleccionado una opción correcta.");
        }
    }
}
