package ejercicios;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CambioAMinusMayus {

	public static void main(String[] args) throws IOException {
			mostrarFicheroMod();
		
	}

	private static void mostrarFicheroMod() throws IOException {
		File fichero = new File ("."+ File.separator + "src" + File.separator + "ejercicios" + File.separator + "cambioAMinusMayus");
		File ficheroDest = new File ("."+ File.separator + "src" + File.separator + "ejercicios" + File.separator + "cambioAMinusMayus2");
		FileReader fir = new FileReader (fichero);
		FileWriter fiw = new FileWriter (ficheroDest);
		int i;
		char caracter = 0;
		System.out.println("Este es el fichero con todas las As en may�scula:");
		while ((i=fir.read())!=-1) {
			//Leer el caracter y cambia a mayus si es a
			caracter = (char)i;
        	if(caracter==97) {
        		caracter-=32;
          	}
        	fiw.write(caracter);
        	System.out.print(caracter);
        }
   		fir.close();
   		fiw.close();
	}
	
}