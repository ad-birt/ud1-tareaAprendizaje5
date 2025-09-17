package ejercicios;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;

public class LeerFicheroAlReves {

	public static void main(String[] args) throws IOException {
		try (BufferedReader bfr = new BufferedReader(new FileReader ("."+ File.separator + "src" + File.separator + "ejercicios" + File.separator + "ejemplo"))){
		
		LinkedList<String> list = new LinkedList<>();
		
		String linea;
		while ((linea = bfr.readLine())!=null) {
		  list.add(linea);				
		}
		
		Iterator<String> it = list.descendingIterator();
		
		while(it.hasNext())
			  System.out.println(it.next());
		}
		catch (FileNotFoundException e) {
		      System.out.println("No existe el fichero ");
		}
	}
	public static int counterWordsPerLine(String line){
		  int counter=1;
		  char [] charsLine=line.toCharArray();
		  for(int i=0;i<charsLine.length;i++){
		      if(charsLine[i] == 32){//comparaci�n
		        counter++;
		      }
		  }            
		  return counter;
		}
}