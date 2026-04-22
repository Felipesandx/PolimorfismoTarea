package ejercicio8;

public class Producto {
	
	private String nombre;
	private double precio;
	
	public Producto(String nombre, double precio) {
		super();
		this.nombre = nombre;
		this.precio = precio;
	}
	

	public String getNombre() {
		return nombre;
	}


	public double getPrecio() {
		return precio;
	}

	public void mostrarDescripcion() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Precio: " + precio);
		
	}
	
	

}
