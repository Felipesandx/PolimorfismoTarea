package ejercicio6;

public class Estudiante extends Persona{//Heredando de Persona
	
	private String carnet;
	private String carrera;
	
	
	
	public Estudiante(String carnet, String carrera) {
		super();
		this.carnet = carnet;
		this.carrera = carrera;
	}



	@Override
	public void presentarse() {// Sobrescribiendo el metodo presentarse, agregando carnet y carrera
		System.out.println("Carnet: " + carnet);
		System.out.println("Carrera: " + carrera);
	}
	
	

}
