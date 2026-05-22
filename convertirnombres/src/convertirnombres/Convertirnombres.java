
package convertirnombres;
import java.util.Scanner;

public class Convertirnombres {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         String nombre;
         
         while (true){
             System.out.print("Ingrese un nombre completo en minusculas "
                     + "(o escriba (o escriba salir para terminar): ");
             nombre = scanner.nextLine();
             
             if (nombre.equalsIgnoreCase("Salir")){
                 System.out.println("Programa finalizado.");
                 break;
             }
             
             String nombreMayusculas = nombre.toUpperCase();
             
            System.out.println("Nombre convertido: " + nombreMayusculas);
         }
    }
    
}
