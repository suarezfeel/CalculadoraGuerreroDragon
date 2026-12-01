package calculadorav1.historial;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileManager {
    public static List<String> leerArchivo(File archivo){
        // Lista que almacena el contenido del archivo
        // Var palabra reservada para variable global
        final var lista = new ArrayList<String>();

        try {
            final var scanner = new Scanner(archivo);

            // Lee el archivo mientras existan más líneas
            while (scanner.hasNextLine()) {
                lista.add(scanner.nextLine());
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.err.println("Error al abrir el archivo. " + e.getMessage());
        }
        return lista;
    }


    public static void escribirArchivo(File archivo, List<String>lista){
        try {
            final var escribirArchivo = new FileWriter(archivo);

            // For para recorrer el archivo
            for (var linea:lista){
                // Este lee linea por linea con un salto de linea
                final var lineaEscribir=String.format("%s%n", linea);
                // Se escribe en este archivo
                escribirArchivo.write(lineaEscribir);
            }
            // Cerramos el archivo para decir que ya se terminó el proceso
            escribirArchivo.close();

        } catch(IOException e) {
            System.err.println("Error al escribir en el archivo. " + e.getMessage());
        }
    }
}
