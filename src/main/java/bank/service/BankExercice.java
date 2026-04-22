package bank.service;

import bank.model.CajaAhorro;
import bank.model.Cuenta;
import bank.model.CuentaCorriente;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankExercice implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(BankExercice.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("=== PRUEBA CAJA DE AHORRO ===");
        CajaAhorro cajaAhorro = new CajaAhorro(500.0, "CA-001");
        cajaAhorro.mostrarSaldo();
        cajaAhorro.depositar(200.0);
        cajaAhorro.retirar(100.0);
        cajaAhorro.retirar(800.0); // saldo insuficiente
        cajaAhorro.mostrarSaldo();

        System.out.println("\n=== PRUEBA CUENTA CORRIENTE ===");
        CuentaCorriente cuentaCorriente = new CuentaCorriente(300.0, "CC-001");
        cuentaCorriente.mostrarSaldo();
        cuentaCorriente.depositar(150.0);
        cuentaCorriente.retirar(400.0);
        cuentaCorriente.retirar(800.0); // entra en descubierto: saldo queda en -250
        cuentaCorriente.retirar(900.0); // supera el limite de -1000, denegado
        cuentaCorriente.mostrarSaldo();

        System.out.println("\n=== PRUEBA TRANSFERENCIA ===");
        CajaAhorro origen = new CajaAhorro(1000.0, "CA-002");
        CuentaCorriente destino = new CuentaCorriente(0.0, "CC-002");
        origen.mostrarSaldo();
        destino.mostrarSaldo();

        Cuenta.transferir(origen, destino, 400.0);
        origen.mostrarSaldo();
        destino.mostrarSaldo();

        Cuenta.transferir(origen, destino, 900.0); // saldo insuficiente
    }
}
