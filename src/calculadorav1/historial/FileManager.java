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
        //lista que almacena el contenido del archivo
        //var palabra reservada para palabra global
        final var lista=new ArrayList<String>();

        try{
            final var scanner=new Scanner(archivo);

            //lee el archivo mientras exista mas lineas
            while(scanner.hasNextLine()){
                lista.add(scanner.nextLine());
            }

            scanner.close();

        }catch(FileNotFoundException e){
            System.err.println("Error al abrir el archivo"+e.getMessage());
        }
        return lista;
    }


    public static void escribirArchivo(File archivo, List<String>lista){
        try{
            final var escribirArchiv=new FileWriter(archivo);

            //for para recorrer el archivo
            for (var linea:lista){
                //este lee linea por linea con un salto de linea
                final var lineaEscribir=String.format("%s%n", linea);
                //se escribe en este archivo
                escribirArchiv.write(lineaEscribir);
            }
            //cerramos el archivo para decir que ya se termino el proceso
            escribirArchiv.close();

        }catch(IOException e){
            System.err.println("error al escribir el archivo"+e.getMessage());
        }
    }
}
