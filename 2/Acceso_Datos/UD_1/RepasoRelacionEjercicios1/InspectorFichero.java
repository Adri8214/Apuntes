import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
 
public class InspectorFichero {
    public static void main(String[] args) {
        Path archivo = Path.of("datos", "clubes.txt");
 
        System.out.println("Ruta absoluta: " + archivo.toAbsolutePath());
 
        try {
            if (Files.exists(archivo)) {
                System.out.println("¿Existe?: true");
                System.out.println("Tamaño: " + Files.size(archivo)
                        + " bytes");
            } else if (Files.notExists(archivo)) {
                System.out.println("El archivo no existe.");
            } else {
                System.out.println("No se ha podido confirmar si el "
                        + "archivo existe (¿faltan permisos?).");
            }
        } catch (IOException e) {
            System.err.println("No se pudo acceder al archivo: "
                    + e.getMessage());
        }
    }
}
