import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
 
public class PrepararCarpetas {
 
    private static void crearSiNoExiste(Path archivo) throws IOException {
        if (Files.notExists(archivo)) {
            Files.createFile(archivo);
        }
    }
 
    private static void mostrarEstado(Path archivo) throws IOException {
        System.out.println(archivo);
        System.out.println("  ¿Existe?: " + Files.exists(archivo));
        System.out.println("  Tamaño: " + Files.size(archivo) + " bytes");
    }
 
    public static void main(String[] args) {
        Path datos = Path.of("datos");
        Path copias = datos.resolve("copias");
        Path clubes = datos.resolve("clubes.txt");
        Path respaldo = copias.resolve("respaldo.txt");
 
        try {
            // Crea datos y datos/copias (también las carpetas superiores)
            Files.createDirectories(copias);
 
            crearSiNoExiste(clubes);
            crearSiNoExiste(respaldo);
 
            mostrarEstado(clubes);
            mostrarEstado(respaldo);
        } catch (IOException e) {
            System.err.println("No se pudo preparar la estructura: "
                    + e.getMessage());
        }
    }
}
