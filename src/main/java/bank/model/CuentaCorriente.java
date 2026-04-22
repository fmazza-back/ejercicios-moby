package bank.model;

public class CuentaCorriente extends Cuenta {

    private static final double LIMITE_DESCUBIERTO = -1000;

    public CuentaCorriente(double saldo, String numeroCuenta) {
        super(saldo, numeroCuenta);
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a cero.");
            return;
        }
        if (getSaldo() - monto < LIMITE_DESCUBIERTO) {
            System.out.println("Retiro denegado. Superaria el limite de descubierto de $"
                    + Math.abs(LIMITE_DESCUBIERTO) + ". Saldo actual: $" + getSaldo());
            return;
        }
        setSaldoInterno(getSaldo() - monto);
        System.out.println("Retiro de $" + monto + " realizado. Saldo actual: $" + getSaldo());
    }

    @Override
    public void mostrarSaldo() {
        System.out.print("[Cuenta Corriente] ");
        super.mostrarSaldo();
    }
}
