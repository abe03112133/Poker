package com.tecm.poker;

import java.util.Scanner;



public class Poker {
    
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
           System.out.println();
        }
    }

    public static void main(String[] args) {
        Deck deck = new Deck();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            clearScreen();
            System.out.println("\n=== MENÚ DE POKER ===");
            System.out.println("1. Mezclar el deck");
            System.out.println("2. Tomar la primera carta");
            System.out.println("3. Tomar una carta aleatoria");
            System.out.println("4. Tomar una mano de 5 cartas");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            switch(opcion) {
                case 1:
                    deck.shuffle();
                    break;
                case 2:
                    deck.head();
                    break;
                case 3:
                    deck.pick();
                    break;
                case 4:
                    deck.hand();
                    break;
                case 5:
                    System.out.println("¡Saliendo del juego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }
        } while(opcion != 5);

        sc.close();
    }
}




