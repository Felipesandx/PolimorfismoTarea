package ejercicio5;

public class Avion extends Transporte {//Heredando de transporte el metodo moverse

	public Avion() {
		super();
	}
	
	
	@Override
	public void moverse() {//Sobrescritura del metodo moverse
		System.out.println("El avion vuela");
	}
	
	

}
