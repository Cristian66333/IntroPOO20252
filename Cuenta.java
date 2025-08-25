import javax.swing.JOptionPane;

public class Cuenta {
    private static int contador = 0;
    private int numeroCuenta;
    private double saldo;
    private double interesAnual;

    public Cuenta() {

    }

    public Cuenta(double saldoInicial, double interesAnual) {
        this.saldo = saldoInicial;
        this.interesAnual = interesAnual;
        this.contador = this.contador+1;
        this.numeroCuenta = this.contador;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = this.saldo + saldo;
    }

    public double getInteresAnual() {
        return interesAnual;
    }

    public void setInteresAnual(double interesAnual) {
        this.interesAnual = interesAnual;
    }

    public String verSaldo() {
        return "El saldo de la cuenta es: " + this.saldo;
    }

    public String retirar(double valorRetirar) {
        if (valorRetirar > saldo) {
            return "No puede retirar";
        } else {
            this.saldo = this.saldo - valorRetirar;
            return "El nuevo saldo es: "+this.saldo;
        }

    }

    @Override
    public String toString() {
        return "Cuenta [numeroCuenta=" + this.numeroCuenta + ", saldo=" + this.saldo
                + ", interesAnual=" + this.interesAnual + "]";
    }

}
