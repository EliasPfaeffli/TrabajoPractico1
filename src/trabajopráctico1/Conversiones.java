package trabajopráctico1;   

import java.util.Scanner;

public class Conversiones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer número: ");
        double numero1 = scanner.nextDouble();
        
        System.out.print("Ingresa el segundo número: ");
        double numero2 = scanner.nextDouble();

        double resultado = numero1 / numero2;
            
        System.out.println("División exacta: " + numero1 + " / " + numero2 + " = " + resultado);
        }
    }