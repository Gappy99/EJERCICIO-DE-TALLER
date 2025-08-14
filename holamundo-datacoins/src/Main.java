import controller.Numeros;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner messi = new Scanner(System.in);
        System.out.println("Ejercicio de taller");
        System.out.println("1. Numeros Impares y Pares");
        System.out.println("2. Numeros Primos");
        System.out.println("3. Generar un numero aletorio");
        System.out.println("4. Convertir grados");
        System.out.println("5. CRUD");
        System.out.println("6. Agenda");
        int ejercicio = messi.nextInt();

        switch (ejercicio){
            case 1:
                Numeros.Numeros();

                break;

            case 2:

                break;



            case 3:


        }
    }
}