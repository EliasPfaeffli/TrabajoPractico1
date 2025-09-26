
package trabajopráctico1;

import java.util.Scanner;
        
public class DatosUsuario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Por favor, ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ahora ingresa tu edad: ");
        int edad = scanner.nextInt();
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        
        scanner.close();
    }
}

