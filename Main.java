package CuentaBancaria;

public class Main {
    public static void main(String[] args) {

        
        CuentaBancaria cuenta1 = new CuentaBancaria("Manuel", "1001", 1000);
        CuentaBancaria cuenta2 = new CuentaBancaria("Ana", "1002", 500);

        
        cuenta1.depositar(300);
        cuenta2.depositar(200);

        
        if (cuenta1.retirar(400)) {
            System.out.println("Retiro exitoso en la cuenta de " + cuenta1.getTitular());
        } else {
            System.out.println("No hay suficiente saldo en la cuenta de " + cuenta1.getTitular());
        }

        if (cuenta2.retirar(1000)) {
            System.out.println("Retiro exitoso en la cuenta de " + cuenta2.getTitular());
        } else {
            System.out.println("No hay suficiente saldo en la cuenta de " + cuenta2.getTitular());
        }

        
        for (int i = 1; i <= 3; i++) {
            cuenta1.depositar(100);
            System.out.println("Depósito #" + i + " realizado a " + cuenta1.getTitular());
        }

       
        System.out.println();
        System.out.println("Saldo final de " + cuenta1.getTitular() + ": Q" + cuenta1.consultarSaldo());
        System.out.println("Saldo final de " + cuenta2.getTitular() + ": Q" + cuenta2.consultarSaldo());
    }
}

