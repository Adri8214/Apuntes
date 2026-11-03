import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
 
public class LeerClubes {
    public static void main(String[] args) {
        Path ruta = Path.of("datos", "clubes.txt");
 
        if (Files.notExists(ruta)) {
            System.out.println("Todavía no hay un archivo de clubes.");
            return;
        }
 
        try (BufferedReader entrada = Files.newBufferedReader(
                ruta, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = entrada.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.err.println("No se pudo leer: " + e.getMessage());
        }
    }
}