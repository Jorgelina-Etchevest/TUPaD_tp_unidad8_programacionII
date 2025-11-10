
import java.util.Scanner;


public class Ejercicio3 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       try{
           System.out.println("Ingrese un numero: ");
           int n = Integer.parseInt(sc.nextLine());
           System.out.println("Numero ingresado: " + n);           
       }catch(NumberFormatException e){
           System.out.println("Error. Debe ingresar un numero. ");          
           
       }
    }
    
}
