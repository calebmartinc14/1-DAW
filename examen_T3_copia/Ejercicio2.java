package Examen;
import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Bienvenido al programa.");
        System.out.println("Introduzca un DNI: ");
        String dni = new Scanner(System.in).nextLine();
        if(dni.matches("\\d{8}"+ "[A-Z]")){
            System.out.println("Si cumple los requisitos.");
            System.out.println(dni);
        }else{
            System.out.println("No se cumplen los requisitos.");
        }
        String letrasDni = "TRWAGMYFPDXBNJZSQVHLCKE";
        int valorDni = Integer.parseInt(letrasDni, 23);
        int resto = valorDni % 23;
        if (resto==valorDni){
            System.out.println("La letra del DNI coincide");
        }else{
            System.out.println("No coincide la letra del DNI");
        }
    }
}
