package main;

import java.util.Scanner;

import mandos.Mando;
import mandos.MandoAC;
import mandos.MandoAspiradora;
import mandos.MandoMinicadena;
import mandos.MandoTV;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			run(sc);
		}catch(Exception e) {
			System.out.println("Vaya. Algo ha fallado. Cerrando programa.");
		}finally {
			sc.close();
		}

	}
	
	
	public static void run(Scanner sc) {
		Mando[] mandos = {new MandoTV("TV3918E4", 74.99), new MandoMinicadena("MC73289W0", 39.99), new MandoAC("AC72318U8", 44.99), new MandoAspiradora("VC381934P9", 19.99), new MandoAC("AC31749N8", 59.990)};
		int i = 0;
		int option;
		while(i<mandos.length) {
			System.out.println(mandos[i]);
			showMenu(mandos[i]);
			option = sc.nextInt();
			if(optionHandler(mandos[i], option, sc)) {
				i++;
			}
		}
		System.out.println("Fin de programa, muchas gracias.");
	}
	
	
	public static void showMenu(Mando mando) {
		System.out.println("1. Encender.");
		if(mando instanceof MandoTV) {
			System.out.println("2. Cambiar canal.");
			System.out.println("3. Subir volumen.");
			System.out.println("4. Bajar volumen.");
		}
		else if(mando instanceof MandoMinicadena) {
			System.out.println("2. Subir volumen.");
			System.out.println("3. Bajar volumen.");
		}
		else if(mando instanceof MandoAspiradora) {
			System.out.println("2. Subir velocidad.");
			System.out.println("3. Bajar velocidad.");
		}
		else if(mando instanceof MandoAC) {
			System.out.println("2. Cambiar modo.");
			System.out.println("3. Cambiar temperatura.");
			System.out.println("4. Subir velocidad.");
			System.out.println("5. Bajar velocidad.");
		}
		System.out.println("8. Siguiente mando");
		System.out.println("9. Apagar.");
	}
	
	public static boolean optionHandler(Mando mando, int option, Scanner sc) {
		
		boolean res = false;
		switch(option) {
		case 1:
			mando.powerSwitch();
			break;
		case 2:
			if(mando instanceof MandoTV) {
				System.out.print("Introduce canal: ");
				int canal = sc.nextInt();
				((MandoTV) mando).setCanal(canal);
			}
			else if(mando instanceof MandoMinicadena) {
				((MandoMinicadena) mando).subirVolumen();
			}
			else if(mando instanceof MandoAspiradora) {
				((MandoAspiradora) mando).subirVelocidad();
			}
			else if(mando instanceof MandoAC) {
				((MandoAC) mando).cambiarModo();
			}
			break;
		case 3:
			if(mando instanceof MandoTV) {
				((MandoTV) mando).subirVolumen();
			}
			else if(mando instanceof MandoMinicadena) {
				((MandoMinicadena) mando).bajarVolumen();
			}
			else if(mando instanceof MandoAspiradora) {
				((MandoAspiradora) mando).bajarVelocidad();
			}
			else if(mando instanceof MandoAC) {
				System.out.print("Introduce temperatura: ");
				int temperatura = sc.nextInt();
			}
			break;
		case 4:
			if(mando instanceof MandoTV) {
				((MandoTV) mando).bajarVolumen();
			}
			else if(mando instanceof MandoAC) {
				((MandoAC) mando).subirVelocidad();
			}
			break;
		case 5:
			if(mando instanceof MandoAC) {
				((MandoAC) mando).bajarVelocidad();
			}
			break;
		case 8:
			res = true;
			break;
		case 9:
			mando.powerSwitch();
		}
		return res;
	}

}
