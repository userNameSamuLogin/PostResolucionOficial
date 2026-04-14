

package ar.com.pimpinela.model;

public class CuentaCorriente extends Cuenta {

    private double descubierto;

    public CuentaCorriente(String titular, int numeroCuenta, double saldo, double desc) {
        super(titular, numeroCuenta, saldo);
        this.descubierto = desc;
    }

    public CuentaCorriente() {
        super("", 0, 0.0); 
    }

    @Override
    public void depositar(double monto) {
        if (monto > 0 && monto <= (this.saldo + descubierto)) {
            this.saldo += monto;
            System.out.println("El monto se hizo correctamente.");
        } else {
            System.out.println("Ingrese un valor valido.");
        }
    }

    public String toString() {
        return "Titular: "+ getTitular() +
        ". | Numero de cuenta: " + getNumeroCuenta() +
        ". | Saldo: " + getSaldo() +
        ". | Descubierto: " + getDescubirto();
    }

    public double getDescubirto() {
        return descubierto;
    }
    
    public void setDescubierto(double descubierto) {
        this.descubierto = descubierto;
    } 
}