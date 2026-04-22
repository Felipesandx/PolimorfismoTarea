package ejercicio3;

public class Vendedor extends Empleado{//heredando de empleados el atributo de nombre.
	
	private double comision;

	public Vendedor(String nombre, double comision) {
		super(nombre);
		this.comision = comision;
	}
	
	@Override
	public void resumen() {//sobrescribiendo resumen, agregando comision y el get para obtener el nombre.
		System.out.println("Nombre: " + getNombre());
		System.out.println("Comisión: " + this.comision);
	}


}
