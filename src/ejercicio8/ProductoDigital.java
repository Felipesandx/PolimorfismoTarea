package ejercicio8;

public class ProductoDigital extends Producto {//heredar de producto los atributos.

	public ProductoDigital(String nombre, double precio) {
		super(nombre, precio);
	}
	
	@Override
	
	public void mostrarDescripcion() {//Sobrescribiendo el metodo
		
		System.out.println("Este es un producto Digital");
		System.out.println("Nombre: " + getNombre());
		System.out.println("Precio: " + getPrecio());
		
	}
	
	
	

}
