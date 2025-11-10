
package ejercicio5;

import java.util.Scanner;


public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese su edad: ");
            int edad = sc.nextInt();

            // Si la edad no es válida, lanzamos nuestra excepción personalizada
            if (edad < 0 || edad > 120) {
                throw new EdadInvalidaException("La edad debe estar entre 0 y 120 anios.");
            }

            System.out.println("Edad valida: " + edad + " anios.");

        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
       
    
    
