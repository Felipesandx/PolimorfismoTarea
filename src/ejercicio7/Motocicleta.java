package ejercicio7;

public class Motocicleta extends Vehiculo{//Herencia aplicada de Vehiculo

	public Motocicleta() {
		super();
	}
	
	
	@Override
	public void encender() {//Sobrescribir encender
		System.out.println("Encendido");
	}

}
