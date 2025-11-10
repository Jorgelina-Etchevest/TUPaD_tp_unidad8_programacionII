
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Ejercicio4 {
    public static void main(String[] args) {

         try {
            File archivo = new File("C:\\Users\\Jorgelina\\OneDrive\\Desktop\\clase.txt");

            Scanner sc = new Scanner(archivo);
            
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                System.out.println(linea);
            }
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        }
    }
    }
    

