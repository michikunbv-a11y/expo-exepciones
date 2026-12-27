package excepciones;

public class AccesoArreglo {
    public static void main(String[] args) {
        String[] lenguajes = {"Java", "Python", "PHP"};

        try {
            System.out.println(lenguajes[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: el índice solicitado no existe.");
        } finally {
            System.out.println("Operación de lectura finalizada");
        }
    }
}
