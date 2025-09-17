package ejercicios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class DuplicarPalabrasTexto {

    public static void main(String[] args) {
    	 File ficheroOrigen = new File("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "ejemplo");
         File ficheroDestino = new File("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "ejemplo2");


        try (BufferedReader reader = new BufferedReader(new FileReader(ficheroOrigen));
             BufferedWriter writer = new BufferedWriter(new FileWriter(ficheroDestino))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String duplicatedWords = duplicarPalabras(line);
                writer.write(duplicatedWords);
                writer.newLine();
                System.out.println(duplicatedWords);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: El archivo de entrada no existe.");
        } catch (IOException e) {
            System.err.println("Error al leer o escribir en el archivo.");
        }
    }

    private static String duplicarPalabras(String line) {
        StringBuilder result = new StringBuilder();
        String[] words = line.split("\\s+"); // Dividir por espacios en blanco
        for (String word : words) {
            result.append(word).append(" ").append(word).append(" ");
        }
        return result.toString().trim();
    }
}

