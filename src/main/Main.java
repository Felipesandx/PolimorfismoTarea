package main;

import ejercicio1.Animal;
import java.util.Scanner;
import ejercicio1.Perro;
import ejercicio10.Trabajador;
import ejercicio10.TrabajadorPorHora;
import ejercicio2.Figura;
import ejercicio2.Rectangulo;
import ejercicio3.Empleado;
import ejercicio3.Vendedor;
import ejercicio4.CuentaAhorro;
import ejercicio5.Avion;
import ejercicio5.Transporte;
import ejercicio6.Estudiante;
import ejercicio6.Persona;
import ejercicio7.Motocicleta;
import ejercicio7.Vehiculo;
import ejercicio8.Producto;
import ejercicio8.ProductoDigital;
import ejercicio9.Guitarra;
import ejercicio9.Instrumento;
import ejercicio4.Cuenta;

public class Main {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        int opcion;

	        do {
	            System.out.println("\n===== MENÚ DE EJERCICIOS =====");
	            System.out.println("1. Ejercicio 1");
	            System.out.println("2. Ejercicio 2");
	            System.out.println("3. Ejercicio 3");
	            System.out.println("4. Ejercicio 4");
	            System.out.println("5. Ejercicio 5");
	            System.out.println("6. Ejercicio 6");
	            System.out.println("7. Ejercicio 7");
	            System.out.println("8. Ejercicio 8");
	            System.out.println("9. Ejercicio 9");
	            System.out.println("10. Ejercicio 10");
	            System.out.println("0. Salir");
	            System.out.print("Seleccione una opción: ");

	            opcion = sc.nextInt();

	            switch (opcion) {
	                case 1:
	                    ejercicio1();
	                    break;
	                case 2:
	                    ejercicio2();
	                    break;
	                case 3:
	                    ejercicio3();
	                    break;
	                case 4:
	                    ejercicio4();
	                    break;
	                case 5:
	                    ejercicio5();
	                    break;
	                case 6:
	                    ejercicio6();
	                    break;
	                case 7:
	                    ejercicio7();
	                    break;
	                case 8:
	                    ejercicio8();
	                    break;
	                case 9:
	                    ejercicio9();
	                    break;
	                case 10:
	                    ejercicio10();
	                    break;
	                case 0:
	                    System.out.println("Saliendo...");
	                    break;
	                default:
	                    System.out.println("Opción inválida");
	            }

	        } while (opcion != 0);

	        sc.close();


	}
	//caso de prueba del ejercicio1, probando el metodo hacer sonido.
	public static void ejercicio1() {
		Animal perro = new Perro();
		
		perro.hacerSonido();
	}
	
	//Case de pruba en la que se aplica polimorfismo en rectangulo y se obtiene el area
	public static void ejercicio2() {
		Figura rectangulo = new Rectangulo(40,50);
		System.out.println(rectangulo.area());
	}
	
	//Caso de prueba en donde se instancia de Empleado un vendedor y su comisión.
	public static void ejercicio3() {
		
		Empleado vendedor1 = new Vendedor("Chester Bennington", 10000);
		vendedor1.resumen();
		
	}
	
	public static void ejercicio4() {// Caso de prueba, abriendo una cuenta con 200 y depositando 50 con intereses.
		
		Cuenta cuentaAhorro1 = new CuentaAhorro(200);
		
		System.out.println(cuentaAhorro1.depositar(50));
		
	}
	// Caso de prueba en el que instamos un avion como subclase de transporte y aplicamos el metodo moverse.
	public static void ejercicio5() {
		
		Transporte avion = new Avion();
		
		avion.moverse();
	}
	//Caso de pruba, instanciando un estudiante como subclase de Persona
	public static void ejercicio6() {
		
		Persona estudiante = new Estudiante("0905-25-10985", "Ing. Sistemas");
		
		estudiante.presentarse();
	}
	//Caso de prueba, instanciando motocicleta como subclase de Vehiculo
	public static void ejercicio7() {
		
		Vehiculo moto = new Motocicleta();
		moto.encender();
		
	}
	//Caso de prueba, instanciando producto digital como subclase de Producto
	public static void ejercicio8() {
		
		Producto productoDigital = new ProductoDigital("iPhone 14", 5000);
		
		productoDigital.mostrarDescripcion();
	}
	// Caso de prueba, instanciando una guitarra como subclase de Instrumento.
	public static void ejercicio9() {
		
		Instrumento Stratocaster = new Guitarra();
		
		Stratocaster.tocar();
		
		
	}
	
	public static void ejercicio10() {
		
		Trabajador trabajador1 = new TrabajadorPorHora();
		
		System.out.println("El total a pagar es: " + "$" + trabajador1.calcularPago(50));
	}
	
	

}
