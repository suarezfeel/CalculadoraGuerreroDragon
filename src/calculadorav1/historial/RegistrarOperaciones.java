package calculadorav1.historial;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RegistrarOperaciones {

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