package Examen;

import bpc.fantasmas.*;
import javax.swing.text.TabableView;
import java.util.Scanner;
import static java.awt.event.KeyEvent.*;


public class Ejercicio1 {
    public static void main(String[] args) {
        System.out.println("Introduzca un número entero para el estilo de tu fantasma (1-4)");
        int estiloCaleb = new Scanner(System.in).nextInt();
        System.out.println("Introduzca un número entero para el estilo del fantasma del ordenador (1-4)");
        int estiloOrdenador = new Scanner(System.in).nextInt();
        System.out.println("""
                Ahora elija el nivel de dificultad.
                0. Fácil
                1. Normal
                2. Difícil.
                """);
        int dificultad = new Scanner(System.in).nextInt();

        System.out.println("Ahora introduzca la cantidad de filas del tablero");
        int filas = new Scanner(System.in).nextInt();
        System.out.println("Ahora introduzca la cantidad de columnas del tablero");
        int columnas = new Scanner(System.in).nextInt();

        //a
        JuegoFantasmas juego = new JuegoFantasmas();
        Tablero tablero = new Tablero(filas, columnas);
        juego.setTablero(tablero);

        //b
        Moneda moneda = Moneda.crearMoneda();
        Posicion centro = new Posicion(filas / 2, columnas / 2);
        moneda.setPosicion(centro);

        //mezcla entre el c y d (el c sin funciones)
        Posicion esquinaSuperior = new Posicion(1, 1);
        Posicion esquinaInferior = new Posicion(filas, columnas);
        int estiloFantasma1 = EstiloFantasma.FANTASMA1;
        int estiloFantasma2 = EstiloFantasma.FANTASMA2;
        int estiloFantasma3 = EstiloFantasma.FANTASMA3;
        int estiloFantasma4 = EstiloFantasma.FANTASMA4;

        Fantasma fantasma1 = tablero.crearFantasma(esquinaSuperior, estiloFantasma1);
        Fantasma fantasma2 = tablero.crearFantasma(esquinaInferior, estiloFantasma3);


        //e
        fantasma1.getPosicion();
        fantasma2.getPosicion();
        ControladorTeclado controlFantasma1 = new ControladorTeclado(VK_UP,VK_DOWN, VK_LEFT, VK_RIGHT);
        juego.iniciarJuego();

        //f
        //if (dificultad==0){
          //  ControladorTeclado controlFantasma2 = new ControladorTeclado();
        }
    }

       /* if (estiloCaleb==1){
           Fantasma fantasma1 = tablero.crearFantasma(esquinaSuperior, estiloFantasma1);
        }else if(estiloCaleb==2){
            fantasma1 = tablero.crearFantasma(esquinaSuperior, estiloFantasma2);
        } else if (estiloCaleb==3) {
            fantasma1 = tablero.crearFantasma(esquinaSuperior, estiloFantasma3);
        } else if (estiloCaleb==4) {
            fantasma1 = tablero.crearFantasma(esquinaSuperior, estiloFantasma4);
        }else{
            System.out.println("Tu fantasma no tiene estilo. No se inicia el juego.");
        }

        if (estiloOrdenador==1){
            fantasma2 = tablero.crearFantasma(esquinaInferior, estiloFantasma1);
        }else if(estiloOrdenador==2){
            fantasma2 = tablero.crearFantasma(esquinaInferior, estiloFantasma2);
        } else if (estiloOrdenador==3) {
            fantasma2 = tablero.crearFantasma(esquinaInferior, estiloFantasma3);
        } else if (estiloOrdenador==4) {
            fantasma2 = tablero.crearFantasma(esquinaInferior, estiloFantasma4);
        }else{
            System.out.println("Tu fantasma no tiene estilo. No se inicia el juego.");
        }

        Fantasma fantasmaCaleb = tablero.crearFantasma(esquinaSuperior,estiloCaleb);
*/



