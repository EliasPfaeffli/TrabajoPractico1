package trabajopractico1;

import java.util.Scanner;

public class CalculadoraBásica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer número entero: ");
        int numero1 = scanner.nextInt();
        
        System.out.print("Ingresa el segundo número entero: ");
        int numero2 = scanner.nextInt();
        
        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2;
        int division = numero1 / numero2;
        
        System.out.println("Números ingresados: " + numero1 + " y " + numero2);
        System.out.println("a. Suma: " + numero1 + " + " + numero2 + " = " + suma);
        System.out.println("b. Resta: " + numero1 + " - " + numero2 + " = " + resta);
        System.out.println("c. Multiplicación: " + numero1 + " × " + numero2 + " = " + multiplicacion);
        System.out.println("d. División: " + numero1 + " ÷ " + numero2 + " = " + division);
        
        scanner.close();
    }
}
