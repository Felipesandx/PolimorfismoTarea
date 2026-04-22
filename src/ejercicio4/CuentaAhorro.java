package ejercicio4;

public class CuentaAhorro extends Cuenta {//Heredando de cuenta el atributo de saldo.

	public CuentaAhorro(double saldo) {
		super(saldo);
	} 
	
	
	
	@Override 
	public double depositar(double monto) {//Sobrescribiendo el metodo depositar y agregando interes de 9%
	 saldo += monto + (monto * 0.09);
	 return saldo;
	}
	
	
	
	
	
	

}
