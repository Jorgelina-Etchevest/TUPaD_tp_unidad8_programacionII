
package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Ingrese el numerador: ");
            int a = sc.nextInt();
            System.out.println("Ingrese el denominador: ");
            int b = sc.nextInt();
            int resultado = a/b;
            System.out.println("El resultado de la division es: " + resultado);
        }catch (ArithmeticException e){
            System.out.println("Error. No se puede dividir por cero.");
        }
        
    
}

        
    }