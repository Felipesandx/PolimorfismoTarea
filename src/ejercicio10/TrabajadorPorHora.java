package ejercicio10;

public class TrabajadorPorHora extends Trabajador {//Herencia de Trabajador

	public TrabajadorPorHora() {
		super();
	}
	
	@Override
	public double calcularPago(int horas) {//Sobrescribiendo el metodo calcularPago
		
		double pagoPorHora = 250;
		
		return horas * pagoPorHora;
	}
	

}
