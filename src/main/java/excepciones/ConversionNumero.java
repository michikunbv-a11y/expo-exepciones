package excepciones;

public class ConversionNumero {
    public static void main(String[] args) {
        String texto = "abc"; // probar también con null o "25"

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Error: el valor no es un número entero válido.");
        }
    }
}
