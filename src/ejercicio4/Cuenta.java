package ejercicio4;

public class Cuenta {
	
	protected double saldo;

	public Cuenta(double saldo) {
		super();
		this.saldo = saldo;
	}
		
	
	public double getSaldo() {
		return saldo;
	}

	public double depositar(double monto) {
		return saldo += monto;
	}

}
