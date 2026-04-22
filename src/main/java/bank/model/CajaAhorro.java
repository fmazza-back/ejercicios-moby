package bank.model;

public class CajaAhorro extends Cuenta {

    public CajaAhorro(double saldo, String numeroCuenta) {
        super(saldo, numeroCuenta);
    }

    @Override
    public void mostrarSaldo() {
        System.out.print("[Caja de Ahorro] ");
        super.mostrarSaldo();
    }
}
