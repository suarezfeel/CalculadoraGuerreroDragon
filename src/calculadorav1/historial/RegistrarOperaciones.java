package calculadorav1.historial;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RegistrarOperaciones {

    // Atributo de la ruta de archivo con la que se abrirá para escribir el historial
    private final File archivo;

    public RegistrarOperaciones() {
        this.archivo = new File("src/calculadorav1/historial/Output.txt");
    }

    public RegistrarOperaciones(File archivo) {
        this.archivo = archivo;
    }

    public File getArchivo() {
        return archivo;
    }

    // Metodo principal para el registro de operaciones con uso de ArrayList
    public void guardar(String operacion, String resultadoFinal) {
        final var registrosPrevios = FileManager.leerArchivo(archivo);
        final var nuevaLista = new ArrayList<String>(registrosPrevios);
        nuevaLista.add(operacion + " = " + resultadoFinal);

        FileManager.escribirArchivo(archivo, nuevaLista);
    }

    public List<String> obtener() {
        return FileManager.leerArchivo(archivo);
    }

    public void limpiar() {
        FileManager.escribirArchivo(archivo, List.of());
    }
}