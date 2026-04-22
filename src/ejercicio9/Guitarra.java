package ejercicio9;

public class Guitarra extends Instrumento {//Heredando de Instrumento.

	public Guitarra() {
		super();
	}
	
	
	@Override
	public void tocar(){//Sobrescribir el metodo tocar
		System.out.println("*Riff de guitarra*");
	}
	
	
	
	

}
