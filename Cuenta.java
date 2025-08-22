import javax.swing.JOptionPane;

public class Cuenta {
    private String numeroCuenta;
    private String contrasenha;
    private double saldo;
    private double interesAnual;

    public Cuenta() {

    }

    public Cuenta(String numeroCuenta, String contrasenha, double saldoInicial, double interesAnual) {
        this.numeroCuenta = numeroCuenta;
        this.contrasenha = contrasenha;
        this.saldo = saldoInicial;
        this.interesAnual = interesAnual;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getContrasenha() {
        return contrasenha;
    }

    public void setContrasenha(String contrasenha) {
        this.contrasenha = contrasenha;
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
