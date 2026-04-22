package bank.model;

public abstract class Cuenta {

    private double saldo;
    private String numeroCuenta;

    public Cuenta(double saldo, String numeroCuenta) {
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a depositar debe ser mayor a cero.");
            return;
        }
        saldo += monto;
        System.out.println("Deposito de $" + monto + " realizado. Saldo actual: $" + saldo);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a cero.");
            return;
        }
        if (monto > saldo) {
            System.out.println("Saldo insuficiente. Saldo actual: $" + saldo);
            return;
        }
        saldo -= monto;
        System.out.println("Retiro de $" + monto + " realizado. Saldo actual: $" + saldo);
    }

    protected void mostrarSaldo() {
        System.out.println("Cuenta [" + numeroCuenta + "] - Saldo actual: $" + saldo);
    }

    public double getSaldo() {
        if (saldo == 0) {
            System.out.println("La cuenta [" + numeroCuenta + "] no tiene saldo.");
        }
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            System.out.println("No se puede asignar un saldo negativo.");
            return;
        }
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}
