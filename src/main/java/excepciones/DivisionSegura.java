package excepciones;

import java.util.Scanner;

public class DivisionSegura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el dividendo: ");
        int dividendo = teclado.nextInt();

        System.out.print("Ingrese el divisor: ");
        int divisor = teclado.nextInt();

        try {
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero.");
        }

        System.out.println("Programa finalizado.");
        teclado.close();
    }
}
