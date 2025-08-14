package controller;
import java.util.Scanner;
public class Numeros {
    public static void Numeros (){
        Scanner uwu = new Scanner(System.in);

        System.out.println("Escriba un numero para ver si es par o impar");
        int numero = uwu.nextInt();
        int resultado = numero%2;

        if (resultado ==0 ){
            System.out.println(" el numero es par");
        } else {
            System.out.println( " el numero es impar ");
        }
    }
}