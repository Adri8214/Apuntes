import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;
 
public class RegistroClubes {
 
    private static final Path RUTA = Path.of("datos", "clubes.txt");
 
    private static void anadirRegistro(String linea) throws IOException {
        Files.createDirectories(RUTA.getParent());
 
        try (BufferedWriter salida = Files.newBufferedWriter(
                RUTA, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            salida.write(linea);
            salida.newLine();
        }
    }
 
    private static void mostrarRegistros() throws IOException {
        try (BufferedReader entrada = Files.newBufferedReader(
                RUTA, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = entrada.readLine()) != null) {
                System.out.println(linea);
            }
        }
    }
 
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8);
 
        System.out.print("Identificador: ");
        String id = teclado.nextLine().trim();
        System.out.print("Nombre: ");
        String nombre = teclado.nextLine().trim();
        System.out.print("Ciudad: ");
        String ciudad = teclado.nextLine().trim();
 
        try {
            anadirRegistro(id + ";" + nombre + ";" + ciudad);
            System.out.println("Registro guardado.");
            System.out.println("--- Clubes guardados ---");
            mostrarRegistros();
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        }
    }
}