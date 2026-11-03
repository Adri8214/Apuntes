import java.nio.file.Path;
 
public class RutasProyecto {
    public static void main(String[] args) {
        Path datos = Path.of("datos");
        Path clubes = datos.resolve("clubes.txt");
        Path copias = datos.resolve("copias");
 
        System.out.println("Carpeta datos");
        System.out.println("  Relativa: " + datos);
        System.out.println("  Absoluta: " + datos.toAbsolutePath());
 
        System.out.println("Fichero clubes.txt");
        System.out.println("  Relativa: " + clubes);
        System.out.println("  Absoluta: " + clubes.toAbsolutePath());
 
        System.out.println("Subcarpeta copias");
        System.out.println("  Relativa: " + copias);
        System.out.println("  Absoluta: " + copias.toAbsolutePath());
    }
}