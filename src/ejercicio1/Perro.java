package ejercicio1;

public class Perro extends Animal{//Extends para heredar de Animal

	public Perro() {
		super();
	}
	
	@Override //Sobrescritura del metodo hacerSonido
	public void hacerSonido() {
		System.out.println("Ladrar");
		
	}
	
	

}
