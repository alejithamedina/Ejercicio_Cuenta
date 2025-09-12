public class Cuenta {
    // Atributos
    private String numeroCuenta;
    private String DniCliente;
    private double saldo;

    // Constructor Vacio
    public Cuenta() {
    }

    //Constructor con parametros

    public Cuenta(String numeroCuenta, String dniCliente, double saldo) {
        this.numeroCuenta = numeroCuenta;
        DniCliente = dniCliente;
        this.saldo = saldo;
    }

//Creacion Getter y Setter

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getDniCliente() {
        return DniCliente;
    }

    public void setDniCliente(String dniCliente) {
        DniCliente = dniCliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", DniCliente='" + DniCliente + '\'' +
                ", saldo=" + saldo +
                '}';
    }

    //Metodo Ingresar
    public double ingresar(int Ingreso) {
        return (Ingreso + this.saldo);
    }

    //Metodo Retirar

    public double retirar(int ingreso) {
        return (ingreso - this.saldo);
    }

    //Metodo Extraer
    public double extraer() {
        double porcentaje = this.saldo * 0.20;
        this.saldo -= porcentaje;
        return this.saldo;
    }
    //Metodo Consultar Saldo
    public double saldo() {
        return this.saldo;
    }
    //Metodo Consultar Datos
    public String datos(){
        return "Cuenta{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", DniCliente='" + DniCliente + '\'' +
                ", saldo=" + saldo +
                '}';

    }

}