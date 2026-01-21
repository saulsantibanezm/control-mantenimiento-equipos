import java.io.FileWriter;
import java.io.IOException;

public class GestorArchivo {

    public static void guardar(String ruta, String contenido) {
        try (FileWriter fw = new FileWriter(ruta, true)) {
            fw.write(contenido + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar en el archivo");
        }
    }
}
