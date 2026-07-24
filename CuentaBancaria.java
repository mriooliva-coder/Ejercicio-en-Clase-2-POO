package CuentaBancaria;
public class CuentaBancaria {
    
    private String titular;
    private String numeroCuenta;
    private double saldo;

    
    public CuentaBancaria(String titular, String numeroCuenta, double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        }
    }

    
    public boolean retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            return true;
        } else {
            return false;
        }
    }

    
    public double consultarSaldo() {
        return saldo;
    }

    
    public String getTitular() {
        return titular;
    }
}

