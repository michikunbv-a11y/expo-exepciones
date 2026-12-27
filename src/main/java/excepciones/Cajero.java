package excepciones;

public class Cajero {
    public static double retirar(double saldo, double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente. Disponible: $" + saldo + ", solicitado: $" + monto);
        }
        return saldo - monto;
    }

    public static void main(String[] args) {
        try {
            double nuevoSaldo = retirar(100.0, 150.0);
            System.out.println("Retiro exitoso. Nuevo saldo: $" + nuevoSaldo);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
