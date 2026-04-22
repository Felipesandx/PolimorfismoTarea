package ejercicio2;

public class Rectangulo extends Figura{//Aplicando herencia

	private double base;
	private double altura;
	
	
	
	public Rectangulo(double base, double altura) {
		super();
		this.base = base;
		this.altura = altura;
	}
	
	

	@Override
	public double area() {//Sobrescritura del metodo area para calcular base por altura.
		return altura * base;
	}

}
