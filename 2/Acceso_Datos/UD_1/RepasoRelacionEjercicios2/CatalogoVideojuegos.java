import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
 
public class CatalogoVideojuegos {
    public static void main(String[] args) {
        Path ruta = Path.of("datos", "videojuegos.csv");
 
        if (Files.notExists(ruta)) {
            System.out.println("No existe el archivo videojuegos.csv.");
            return;
        }
 
        try {
            List<String> lineas = Files.readAllLines(ruta, StandardCharsets.UTF_8);
 
            // La línea 0 es la cabecera: se empieza en 1
            for (int i = 1; i < lineas.size(); i++) {
                String linea = lineas.get(i);
 
                if (linea.isBlank()) {
                    continue;
                }
 
                String[] campos = linea.split(";", -1);
                if (campos.length != 3) {
                    System.out.println("Línea " + (i + 1)
                            + ": se esperaban 3 campos y hay " + campos.length + ".");
                    continue;
                }
 
                try {
                    int id = Integer.parseInt(campos[0].trim());
                    String titulo = campos[1].trim();
                    String plataforma = campos[2].trim();
                    System.out.println("[" + id + "] " + titulo + " - " + plataforma);
                } catch (NumberFormatException e) {
                    System.out.println("Línea " + (i + 1)
                            + ": el ID '" + campos[0] + "' no es un número válido. Registro ignorado.");
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo: " + e.getMessage());
        }
    }
}
