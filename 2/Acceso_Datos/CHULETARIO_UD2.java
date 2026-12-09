/*
======================================================================
CHULETARIO ACCESO A DATOS (UD2) - JDBC + COMPONENTE - JAVA 17
======================================================================
CÓMO USARLO EN EL EXAMEN:
- Abre este archivo y busca con CTRL + F. Mira primero la TABLA
  "SI EL ENUNCIADO DICE..." de aquí abajo: te dice qué etiqueta buscar.
- Todo está en UN archivo para consultarlo. En el examen cada clase,
  record o interfaz va en SU PROPIO .java, con "package ...;" arriba
  y "public" delante de class / record / interface.
- NO metas este archivo dentro del proyecto Maven del examen.
- Todos los ejemplos usan la base ad_ud2 del curso (club, jugador,
  movimiento). En el examen las tablas se llamarán distinto (producto,
  pedido, taller...): copia el método que se parezca y CAMBIA NOMBRES.
- Probado contra MySQL 8.4 (puerto 3307, ad_user / ad_pass).

EXAMEN (2 horas):
  PARTE 1 = R01 + R02 -> un proyecto Maven con DAO: CRUD, transacción,
            procedimiento almacenado y comprobaciones en Main.
  PARTE 2 = R05       -> DOS proyectos Maven: "componente" (record +
            interfaz + RepositorioMysql) y "consumidor" (Main que usa el
            JAR con mvn clean install).
  Los modelos de repaso de Navidad del profe (Juguetería, Mercadillo,
  Cabalgata) tienen EXACTAMENTE esta forma: B_JDBC = parte 1,
  A_Componentes = parte 2.

======================================================================
SI EL ENUNCIADO DICE...                          -> BUSCA (CTRL + F)
======================================================================
"pom.xml / dependencia / mysql-connector / exec"   -> MAVEN
"No suitable driver / Communications link / error" -> EJECUCIÓN
"Conexion / URL / usuario / contraseña"            -> CONEXION
"record Producto(...) / record X(int id, ...)"     -> MODELOS
"no puede estar vacío / positivo / 2 decimales"    -> VALIDAR
"crear / alta / devuelve el ID generado"           -> CRUD CREAR
"listar / ordenado por"                            -> CRUD LISTAR
"buscar / Optional.empty() si no existe"           -> CRUD BUSCAR
"cambiar / modificar / true si existe"             -> CRUD CAMBIAR
"borrar / MySQL debe rechazar si tiene referencias"-> CRUD BORRAR
"listar por ciudad / filtro / entre mín y máx"     -> FILTROS
"LEFT JOIN / GROUP BY / COUNT / total 0"           -> RESUMEN
"JOIN / nombre del puesto / dos veces la tabla"    -> JOIN
"sin voluntarios / sin jugadores / NOT EXISTS"     -> SIN HIJOS
"suma / ZERO no null / COALESCE"                   -> SUMA
"contar filas / Optional<Integer> / consultar"     -> CONTAR
"aumentar / descontar / un único UPDATE condicionado" -> UPDATE CONDICIONADO
"transacción / commit / rollback / atómico"        -> TRANSACCION BASE
"transferir / trasladar unidades / saldo"          -> TRANSFERIR
"registrar pedido / fichaje / obtén el precio"     -> LEER E INSERTAR
"devuelve false sin modificar / deshacer"          -> DESHACER
"alta de X con su lista de Y / plantilla"          -> ALTA CON LISTA
"fallo intermedio / demuestra el rollback"         -> PRUEBA ROLLBACK
"procedimiento / CallableStatement / IN / OUT"     -> PROCEDIMIENTO
"CREATE PROCEDURE / DELIMITER / crear tabla"       -> SQL
"Comprobaciones en Main / AssertionError"          -> MAIN PARTE 1
"explica el error SQL / FK / duplicado"            -> ERRORES SQL
--- PARTE 2 ---
"interfaz / contrato / RepositorioX"               -> INTERFAZ
"RepositorioMysql / constructor URL usuario clave" -> REPOSITORIO MYSQL
"segunda implementación / archivo de texto"        -> REPOSITORIO TXT
"PruebasRepositorio / pruebas / assert"            -> PRUEBAS
"consumidor / Main del consumidor / JAR"           -> CONSUMIDOR
"mvn clean install / dependency:tree"              -> MAVEN
"qué tecnología elegir / JDBC vs ORM vs Mongo"     -> COMPARACION

======================================================================
CÓMO ADAPTAR UN MÉTODO COPIADO (¡LEE ESTO ANTES DE COPIAR!)
======================================================================
 1. TABLA y COLUMNAS del SQL: club -> producto, club_id -> categoria_id...
    Mira el .sql del examen: los nombres de columna van con guion bajo
    (plazas_libres), los del record en camelCase (plazasLibres).
 2. RECORD: new Club(...) -> new Producto(...) con los campos EN ORDEN.
 3. TIPO de cada columna: getInt / getLong / getString / getBigDecimal
    / getBoolean, y lo mismo con setInt / setString / setBigDecimal...
 4. NÚMERO de cada "?": setX(1, ...), setX(2, ...) en el ORDEN del SQL.
    Si añades o quitas un "?", renumera TODOS.
 5. VALIDACIONES que pida el enunciado (vacío, positivo, decimales).
 6. TIPO DE DEVOLUCIÓN: int (ID) / List / Optional / boolean / void.
 7. NOMBRE del procedimiento en "{call nombre(?, ?)}".
 8. Compila (mvn clean compile) y lee el PRIMER error: casi siempre es
    un nombre viejo o un import que falta.
Las líneas marcadas con   // <<< ADAPTAR   son las que casi siempre cambian.

======================================================================
LO QUE MÁS SE OLVIDA (comprueba siempre)
======================================================================
 - SIEMPRE PreparedStatement con "?". NUNCA concatenar el valor en el SQL.
 - try-with-resources: try (Connection con = ...; PreparedStatement st = ...)
 - El DAO NO imprime (sin println) ni usa Scanner. Solo Main imprime.
 - executeQuery() para SELECT, executeUpdate() para INSERT/UPDATE/DELETE.
 - rs.next() ANTES de leer la primera fila (si no: error).
 - "true si existe" = return st.executeUpdate() == 1;
 - ID generado: Statement.RETURN_GENERATED_KEYS + getGeneratedKeys().
 - Transacción: UNA sola Connection, setAutoCommit(false), commit al
   final, rollback en el catch y volver a lanzar la excepción (throw e).
 - Dentro de la transacción usa "con" para TODO (no llames a otro
   método del DAO que abra otra conexión).
 - BigDecimal: comparar con compareTo, NO con equals ("8.5" vs "8.50").
 - Procedimiento: registerOutParameter ANTES de execute().
 - Parte 2: cada cambio en el componente -> mvn clean install otra vez.

======================================================================
ETIQUETAS (CTRL + F):
 [BUSCAR: IMPORTS] [BUSCAR: MAVEN] [BUSCAR: EJECUCIÓN] [BUSCAR: SQL]
 [BUSCAR: CONEXION] [BUSCAR: MODELOS] [BUSCAR: VALIDAR]
 --- PARTE 1: CRUD Y CONSULTAS (R01) ---
 [BUSCAR: CRUD CREAR] [BUSCAR: CRUD LISTAR] [BUSCAR: CRUD BUSCAR]
 [BUSCAR: CRUD CAMBIAR] [BUSCAR: CRUD BORRAR] [BUSCAR: FILTROS]
 [BUSCAR: RESUMEN] [BUSCAR: JOIN] [BUSCAR: SIN HIJOS] [BUSCAR: SUMA]
 [BUSCAR: CONTAR] [BUSCAR: UPDATE CONDICIONADO] [BUSCAR: JUGADOR DAO]
 --- PARTE 1: TRANSACCIONES Y PROCEDIMIENTOS (R02) ---
 [BUSCAR: TRANSACCION BASE] [BUSCAR: TRANSFERIR] [BUSCAR: LEER E INSERTAR]
 [BUSCAR: DESHACER] [BUSCAR: ALTA CON LISTA] [BUSCAR: PRUEBA ROLLBACK]
 [BUSCAR: PROCEDIMIENTO] [BUSCAR: MAIN PARTE 1] [BUSCAR: ERRORES SQL]
 --- PARTE 2: COMPONENTE (R05) ---
 [BUSCAR: INTERFAZ] [BUSCAR: REPOSITORIO MYSQL] [BUSCAR: REPOSITORIO TXT]
 [BUSCAR: PRUEBAS] [BUSCAR: CONSUMIDOR] [BUSCAR: COMPARACION]
 --- FINAL ---
 [BUSCAR: CHECKLIST]
======================================================================
*/

// ====================================================================
// [BUSCAR: IMPORTS] - COPIA ESTE BLOQUE DEBAJO DEL "package" DE CADA .java
// ====================================================================
// Es lo que pone el profe en TODAS sus soluciones (con comodines vale):
//     import java.sql.*;
//     import java.util.*;
//     import java.math.BigDecimal;
// En el consumidor añade además:   import es.curso.ad.componente.*;
// Para RepositorioTxt añade:       import java.io.*;  import java.nio.file.*;
//                                  import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/*
======================================================================
[BUSCAR: MAVEN] - pom.xml Y COMANDOS
======================================================================
---------- PARTE 1: pom.xml de un proyecto JDBC normal ----------
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>
  <groupId>es.curso.ad</groupId>
  <artifactId>examen-jdbc</artifactId>                       <!-- ADAPTAR -->
  <version>1.0-SNAPSHOT</version>
  <properties>
    <maven.compiler.release>17</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
  </properties>
  <dependencies>
    <dependency>
      <groupId>com.mysql</groupId>
      <artifactId>mysql-connector-j</artifactId>
      <version>8.4.0</version>
    </dependency>
  </dependencies>
  <build>
    <plugins>
      <plugin>
        <groupId>org.codehaus.mojo</groupId>
        <artifactId>exec-maven-plugin</artifactId>
        <version>3.5.0</version>
        <configuration><mainClass>es.curso.ad.examen.Main</mainClass></configuration> <!-- ADAPTAR: paquete.Main -->
      </plugin>
    </plugins>
  </build>
</project>

---------- PARTE 2: pom.xml del COMPONENTE (la biblioteca) ----------
  Igual que el de arriba, pero:
  - <artifactId>componente-clubes</artifactId>   (el que diga el enunciado)
  - SIN el plugin exec (no tiene Main). Solo la dependencia de MySQL.

---------- PARTE 2: pom.xml del CONSUMIDOR ----------
  Igual que el de la parte 1, pero la dependencia es EL COMPONENTE
  (con las MISMAS coordenadas que su pom: groupId, artifactId, version):
    <dependency>
      <groupId>es.curso.ad</groupId>
      <artifactId>componente-clubes</artifactId>     <!-- ADAPTAR -->
      <version>1.0-SNAPSHOT</version>
    </dependency>
  y mainClass = es.curso.ad.consumidor.Main
  (El conector de MySQL le llega "heredado" a través del componente.)

---------- COMANDOS (desde la carpeta que tiene el pom.xml) ----------
  Parte 1:     mvn clean compile exec:java
  Parte 2:     cd componente   ->  mvn clean install
               cd ../consumidor ->  mvn clean compile exec:java
               mvn dependency:tree    (muestra que usa el componente)
  ¡Cada vez que cambies el componente: otra vez mvn clean install!

---------- CARPETAS (el package tiene que coincidir con la carpeta) ----------
  proyecto/pom.xml
  proyecto/src/main/java/es/curso/ad/examen/Main.java  -> package es.curso.ad.examen;
======================================================================
*/

/*
======================================================================
[BUSCAR: EJECUCIÓN] - ERRORES AL ARRANCAR Y SU SOLUCIÓN
======================================================================
"No suitable driver found"       -> falta mysql-connector-j en el pom, o la
                                    URL no empieza por jdbc:mysql://
"Communications link failure"    -> MySQL no está arrancado o el puerto está
                                    mal (el del curso es 3307). Docker Desktop
                                    arrancado + "docker compose up -d".
"Access denied for user"         -> usuario/clave mal (ad_user / ad_pass).
"Unknown database"               -> nombre de base mal en la URL.
"Table ... doesn't exist"        -> no has cargado el .sql del examen.
"Unknown column"                 -> nombre de columna mal (mira el .sql).
"PROCEDURE ... does not exist"   -> no has creado el procedimiento (ver SQL).
"Parameter index out of range"   -> hay más setX(...) que "?" o el número mal.
"Before start of result set"     -> te falta rs.next() antes de leer.
"cannot find symbol"             -> nombre viejo, getter mal o falta import.
"package es.curso.ad.componente does not exist" (consumidor)
                                 -> no has hecho mvn clean install en el
                                    componente o el artifactId no coincide.
ClassNotFoundException con exec:java -> mainClass del pom mal escrito.
Tildes rotas (MÃ¡laga)           -> en el .sql pon  SET NAMES utf8mb4;  arriba.
======================================================================
*/

/*
======================================================================
[BUSCAR: SQL] - LO QUE HAY QUE ESCRIBIR EN MySQL (Workbench / consola)
======================================================================
---------- PROCEDIMIENTO con IN y OUT (CONTAR) ----------
USE ad_ud2;                                          -- ADAPTAR base
DROP PROCEDURE IF EXISTS contar_clubes_ciudad;       -- ADAPTAR nombre
DELIMITER $$
CREATE PROCEDURE contar_clubes_ciudad(IN p_ciudad VARCHAR(90), OUT p_total INT)
BEGIN
    SELECT COUNT(*) INTO p_total FROM club WHERE ciudad = p_ciudad;
END$$
DELIMITER ;
-- Probar en MySQL:   CALL contar_clubes_ciudad('Granada', @t);  SELECT @t;

---------- PROCEDIMIENTO que SUMA (devuelve 0 si no hay filas) ----------
DELIMITER $$
CREATE PROCEDURE total_presupuesto_ciudad(IN p_ciudad VARCHAR(90), OUT p_total DECIMAL(12,2))
BEGIN
    SELECT COALESCE(SUM(presupuesto), 0) INTO p_total FROM club WHERE ciudad = p_ciudad;
END$$
DELIMITER ;
-- COUNT(*) ya da 0 si no hay filas. SUM da NULL -> por eso COALESCE(..., 0).
-- "número de pedidos" = COUNT(*);  "suma de unidades" = COALESCE(SUM(unidades),0)

---------- CREAR UNA TABLA NUEVA con FK (R02: fichaje) ----------
CREATE TABLE IF NOT EXISTS fichaje (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    jugador_id INT NOT NULL,
    club_id INT NOT NULL,
    coste DECIMAL(10,2) NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_fichaje_coste CHECK (coste > 0),
    CONSTRAINT fk_fichaje_jugador FOREIGN KEY (jugador_id) REFERENCES jugador(id),
    CONSTRAINT fk_fichaje_club FOREIGN KEY (club_id) REFERENCES club(id)
);
-- UNIQUE(a, b) impide repetir la pareja (p. ej. dorsal dentro del club).

---------- CONSULTAS PARA COMPROBAR A MANO ----------
SELECT * FROM club;                      SELECT * FROM jugador WHERE club_id = 1;
SHOW PROCEDURE STATUS WHERE Db = 'ad_ud2';
SHOW CREATE TABLE jugador;               -- ver FK y UNIQUE
======================================================================
*/

// ====================================================================
// [BUSCAR: CONEXION] - Conexion.java (PARTE 1)
// ====================================================================
// En la PARTE 2 NO hay clase Conexion: la URL llega por el constructor
// de RepositorioMysql (ver REPOSITORIO MYSQL).
class Conexion {
    // ?connectionTimeZone=UTC es opcional (evita avisos de zona horaria)
    private static final String URL = "jdbc:mysql://localhost:3307/ad_ud2";   // <<< ADAPTAR base
    private static final String USUARIO = "ad_user";
    private static final String CLAVE = "ad_pass";

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}

// ====================================================================
// [BUSCAR: MODELOS] - RECORDS (cada uno en su .java con "public record")
// ====================================================================
// Un record es una clase de datos SIN setters. Se lee con club.nombre()
// (NO getNombre()). toString(), equals() vienen hechos.
// Copia la firma EXACTA del enunciado: tipos y orden de campos.
//   DECIMAL en SQL -> BigDecimal     INT -> int     BIGINT -> long
//   VARCHAR -> String                BOOLEAN/TINYINT(1) -> boolean
record Club(int id, String nombre, String ciudad, BigDecimal presupuesto) { }
record Jugador(int id, String nombre, int dorsal, int clubId) { }
record ResumenClub(int id, String nombre, long totalJugadores) { }      // COUNT -> long
record MovimientoClub(long id, String origen, String destino, BigDecimal importe) { }
record AltaJugador(String nombre, int dorsal) { }                     // datos para dar de alta (sin id)

// ====================================================================
// [BUSCAR: VALIDAR] - VALIDACIONES (van al PRINCIPIO del método, antes del SQL)
// ====================================================================
// El profe lanza IllegalArgumentException con un mensaje y NO toca la base.
// Copia la línea que necesites dentro del método:
class Validar {
    static void ejemplos(String nombre, BigDecimal precio, int stock, int cantidad,
                         BigDecimal minimo, BigDecimal maximo, String turno) {
        // Texto obligatorio (null, "" o solo espacios)
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre obligatorio");
        // Decimal POSITIVO con máximo 2 decimales (precio, peso, coste)
        if (precio == null || precio.signum() <= 0 || precio.scale() > 2) throw new IllegalArgumentException("Precio inválido");
        // Decimal NO negativo (presupuesto puede ser 0): signum() < 0
        // Entero no negativo / positivo
        if (stock < 0) throw new IllegalArgumentException("Stock negativo");
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad inválida");
        // Intervalo [mínimo, máximo]
        if (minimo == null || maximo == null || minimo.signum() < 0 || maximo.signum() < 0
                || minimo.compareTo(maximo) > 0) throw new IllegalArgumentException("Intervalo inválido");
        // Solo unos valores concretos (rechaza también null)
        if (!"MANANA".equals(turno) && !"TARDE".equals(turno)) throw new IllegalArgumentException("Turno inválido");
    }
    /* signum(): -1 negativo, 0 cero, 1 positivo.
       scale(): nº de decimales escritos. new BigDecimal("8.50").scale() == 2
       Crear BigDecimal SIEMPRE desde texto: new BigDecimal("9.99")  (no 9.99 a pelo).
       Comparar: a.compareTo(b) == 0  (iguales),  > 0 (a mayor),  < 0 (a menor).
       Operar:   a.add(b)  a.subtract(b)  a.multiply(BigDecimal.valueOf(cantidad)) */
}

// ====================================================================
// PARTE 1 · R01 · DAO CON CRUD Y CONSULTAS (ClubDao.java)
// ====================================================================
/*
CÓMO USAR EN EL EXAMEN:
- Los 5 métodos CRUD son SIEMPRE iguales, solo cambian tabla y columnas.
- Patrón de cada uno:
    crear   -> INSERT + RETURN_GENERATED_KEYS -> devuelve int (ID)
    listar  -> SELECT ... ORDER BY id -> while (rs.next()) lista.add(...)
    buscar  -> SELECT ... WHERE id = ? -> if (rs.next()) Optional.of(...)
    cambiar -> UPDATE ... WHERE id = ?  -> return executeUpdate() == 1
    borrar  -> DELETE ... WHERE id = ?  -> return executeUpdate() == 1
- Todos llevan "throws SQLException" (los errores de MySQL suben a Main).
*/
class ClubDao {
    private Connection abrir() throws SQLException {
        return Conexion.abrir();
    }

    // Convierte la fila ACTUAL del ResultSet en un record (así no lo repites)
    private Club leerClub(ResultSet rs) throws SQLException {
        return new Club(rs.getInt("id"), rs.getString("nombre"),          // <<< ADAPTAR record y columnas
                rs.getString("ciudad"), rs.getBigDecimal("presupuesto"));
    }

    // [BUSCAR: CRUD CREAR] - INSERT que devuelve el ID generado
    public int crearClub(String nombre, String ciudad, BigDecimal presupuesto) throws SQLException {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre obligatorio");
        if (ciudad == null || ciudad.isBlank()) throw new IllegalArgumentException("Ciudad obligatoria");
        if (presupuesto == null || presupuesto.signum() < 0 || presupuesto.scale() > 2)
            throw new IllegalArgumentException("Presupuesto inválido");
        // Solo las columnas que me dan; el resto coge su DEFAULT en MySQL
        String sql = "INSERT INTO club(nombre, ciudad, presupuesto) VALUES (?, ?, ?)";   // <<< ADAPTAR
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, nombre.trim());
            st.setString(2, ciudad.trim());
            st.setBigDecimal(3, presupuesto);
            st.executeUpdate();
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);      // la columna 1 es el ID nuevo
            }
            throw new SQLException("No se ha generado el ID");
        }
    }

    // [BUSCAR: CRUD LISTAR] - todas las filas en una List (vacía si no hay)
    public List<Club> listarClubes() throws SQLException {
        String sql = "SELECT id, nombre, ciudad, presupuesto FROM club ORDER BY id";     // <<< ADAPTAR
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                resultado.add(leerClub(rs));
            }
        }
        return resultado;
    }

    // [BUSCAR: CRUD BUSCAR] - Optional: hay uno o está vacío (nunca null)
    public Optional<Club> buscarClub(int id) throws SQLException {
        String sql = "SELECT id, nombre, ciudad, presupuesto FROM club WHERE id = ?";    // <<< ADAPTAR
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) return Optional.of(leerClub(rs));
                return Optional.empty();
            }
        }
    }
    // En Main:  dao.buscarClub(1).orElseThrow()   -> el club (o excepción si no está)
    //           dao.buscarClub(9).isPresent()     -> true / false
    //           dao.buscarClub(9).orElse(null)    -> el club o null

    // [BUSCAR: CRUD CAMBIAR] - UPDATE de un campo: true si existía
    public boolean cambiarCiudad(int id, String ciudad) throws SQLException {
        if (ciudad == null || ciudad.isBlank()) throw new IllegalArgumentException("Ciudad obligatoria");
        String sql = "UPDATE club SET ciudad = ? WHERE id = ?";                          // <<< ADAPTAR
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, ciudad.trim());   // 1er "?" = el valor nuevo
            st.setInt(2, id);                 // 2º  "?" = el id del WHERE
            return st.executeUpdate() == 1;   // 0 filas = no existe
        }
    }

    // Igual pero con decimal (cambiarPrecio, cambiarPeso...)
    public boolean cambiarPresupuesto(int id, BigDecimal presupuesto) throws SQLException {
        if (presupuesto == null || presupuesto.signum() < 0 || presupuesto.scale() > 2)
            throw new IllegalArgumentException("Presupuesto inválido");
        String sql = "UPDATE club SET presupuesto = ? WHERE id = ?";                     // <<< ADAPTAR
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setBigDecimal(1, presupuesto);
            st.setInt(2, id);
            return st.executeUpdate() == 1;
        }
    }

    // [BUSCAR: CRUD BORRAR] - DELETE: true si existía.
    // Si tiene hijos (FK), MySQL LANZA SQLException (error 1451): NO lo evites
    // borrando los hijos; deja que la excepción suba a Main.
    public boolean borrarClub(int id) throws SQLException {
        String sql = "DELETE FROM club WHERE id = ?";                                    // <<< ADAPTAR
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, id);
            return st.executeUpdate() == 1;
        }
    }

    // R01.4 "Baja controlada": borra SOLO si no tiene hijos (false si los tiene).
    // La FK sigue siendo la última garantía.
    public boolean borrarClubSinHijos(int id) throws SQLException {
        String sql = "DELETE FROM club WHERE id = ? "
                + "AND NOT EXISTS (SELECT 1 FROM jugador WHERE club_id = ?) "
                + "AND NOT EXISTS (SELECT 1 FROM movimiento WHERE club_origen_id = ? OR club_destino_id = ?)";
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, id);
            st.setInt(2, id);
            st.setInt(3, id);
            st.setInt(4, id);
            return st.executeUpdate() == 1;
        }
    }

    // [BUSCAR: FILTROS] - lista con WHERE ... = ?  (R01.1)
    // Con "?" una comilla (O'Donnell) NO rompe nada: por eso PreparedStatement.
    public List<Club> listarPorCiudad(String ciudad) throws SQLException {
        String sql = "SELECT id, nombre, ciudad, presupuesto FROM club WHERE ciudad = ? ORDER BY nombre";
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, ciudad);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) resultado.add(leerClub(rs));
            }
        }
        return resultado;
    }

    // Filtro con dos límites INCLUIDOS (BETWEEN o >= y <=) y doble orden
    public List<Club> clubesPorPresupuesto(BigDecimal minimo, BigDecimal maximo) throws SQLException {
        if (minimo == null || maximo == null || minimo.signum() < 0 || maximo.signum() < 0
                || minimo.compareTo(maximo) > 0) throw new IllegalArgumentException("Intervalo inválido");
        String sql = "SELECT id, nombre, ciudad, presupuesto FROM club "
                + "WHERE presupuesto BETWEEN ? AND ? ORDER BY presupuesto DESC, nombre";
        //  "stock >= ? AND precio <= ?"  ->  mínimo incluido / máximo incluido
        //  ORDER BY precio, nombre       ->  precio ascendente y si empata por nombre
        //  ORDER BY x DESC               ->  de mayor a menor
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setBigDecimal(1, minimo);
            st.setBigDecimal(2, maximo);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) resultado.add(leerClub(rs));
            }
        }
        return resultado;
    }

    // Buscar por texto que CONTIENE (LIKE): el % va en el parámetro, no en el SQL
    public List<Club> buscarPorNombre(String texto) throws SQLException {
        String sql = "SELECT id, nombre, ciudad, presupuesto FROM club WHERE nombre LIKE ? ORDER BY nombre";
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, "%" + texto + "%");
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) resultado.add(leerClub(rs));
            }
        }
        return resultado;
    }

    // [BUSCAR: RESUMEN] - LEFT JOIN + COUNT + GROUP BY (R01.3)
    // LEFT JOIN = salen TODOS los padres, también los que tienen 0 hijos.
    // COUNT(j.id) (del hijo, no COUNT(*)) para que el sin hijos dé 0.
    public List<ResumenClub> resumenClubes() throws SQLException {
        String sql = "SELECT c.id, c.nombre, COUNT(j.id) AS total "
                + "FROM club c LEFT JOIN jugador j ON j.club_id = c.id "
                + "GROUP BY c.id, c.nombre ORDER BY c.nombre";                   // <<< ADAPTAR
        List<ResumenClub> resultado = new ArrayList<>();
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                resultado.add(new ResumenClub(rs.getInt("id"), rs.getString("nombre"), rs.getLong("total")));
            }
        }
        return resultado;
    }

    // [BUSCAR: JOIN] - datos de DOS tablas en un record (alias con AS)
    // Ejemplo profe: "SELECT a.id, a.nombre AS articulo, a.precio, p.nombre AS puesto, p.zona
    //                 FROM articulo a JOIN puesto p ON a.puesto_id = p.id WHERE p.zona = ? ..."
    // Aquí: la misma tabla club DOS veces (origen y destino) con alias distintos (R05)
    public List<MovimientoClub> historialMovimientos(int clubId) throws SQLException {
        String sql = "SELECT m.id, o.nombre AS origen, d.nombre AS destino, m.importe "
                + "FROM movimiento m "
                + "JOIN club o ON m.club_origen_id = o.id "
                + "JOIN club d ON m.club_destino_id = d.id "
                + "WHERE m.club_origen_id = ? OR m.club_destino_id = ? ORDER BY m.id DESC";
        List<MovimientoClub> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, clubId);
            st.setInt(2, clubId);   // mismo valor, pero son DOS "?"
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    // Se lee por el ALIAS ("origen"), no por "nombre"
                    resultado.add(new MovimientoClub(rs.getLong("id"), rs.getString("origen"),
                            rs.getString("destino"), rs.getBigDecimal("importe")));
                }
            }
        }
        return resultado;
    }

    // [BUSCAR: SIN HIJOS] - padres que NO tienen ningún hijo (LEFT JOIN + IS NULL)
    // (equivale a: WHERE NOT EXISTS (SELECT 1 FROM jugador j WHERE j.club_id = c.id))
    public List<Club> clubesSinJugadores() throws SQLException {
        String sql = "SELECT c.id, c.nombre, c.ciudad, c.presupuesto FROM club c "
                + "LEFT JOIN jugador j ON j.club_id = c.id WHERE j.id IS NULL ORDER BY c.nombre";
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) resultado.add(leerClub(rs));
        }
        return resultado;
    }

    // [BUSCAR: SUMA] - total que devuelve ZERO (no null) si no hay filas (R02.3)
    public BigDecimal presupuestoTotalPorCiudad(String ciudad) throws SQLException {
        String sql = "SELECT COALESCE(SUM(presupuesto), 0) FROM club WHERE ciudad = ?";
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, ciudad);
            try (ResultSet rs = st.executeQuery()) {
                rs.next();                              // SUM siempre devuelve 1 fila
                BigDecimal total = rs.getBigDecimal(1);
                return total == null ? BigDecimal.ZERO : total;
            }
        }
    }

    // [BUSCAR: CONTAR] - COUNT(*) devuelve un número (0 si no hay)
    public int contarClubes() throws SQLException {
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement("SELECT COUNT(*) FROM club");
             ResultSet rs = st.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    // Un solo valor que puede NO existir -> Optional<Integer> / Optional<BigDecimal>
    // (modelo profe: consultarExistencia(regaloId, almacenId))
    public Optional<BigDecimal> consultarPresupuesto(int id) throws SQLException {
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement("SELECT presupuesto FROM club WHERE id = ?")) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) return Optional.of(rs.getBigDecimal("presupuesto"));
                return Optional.empty();
            }
        }
    }

    // [BUSCAR: UPDATE CONDICIONADO] - sumar/restar SIN cargar la tabla (R01.5)
    // La operación la hace MySQL (presupuesto = presupuesto + ?).
    public boolean aumentarPresupuesto(int id, BigDecimal cantidad) throws SQLException {
        if (cantidad == null || cantidad.signum() <= 0) throw new IllegalArgumentException("Cantidad no positiva");
        String sql = "UPDATE club SET presupuesto = presupuesto + ? WHERE id = ?";
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setBigDecimal(1, cantidad);
            st.setInt(2, id);
            return st.executeUpdate() == 1;
        }
    }
    // Cambiar SOLO si cumple una condición, con UN UPDATE (modelo "retirarArticulo"):
    //   "UPDATE articulo SET disponible = FALSE WHERE id = ? AND disponible = TRUE"
    //   -> return st.executeUpdate() == 1;   (false si no existe o ya estaba retirado)
}

// ====================================================================
// [BUSCAR: JUGADOR DAO] - alta de un HIJO con FK y UNIQUE (R01.2)
// ====================================================================
// No compruebes tú que el club existe: si no existe, MySQL lanza la
// excepción de la FK (1452); si el dorsal se repite, la del UNIQUE (1062).
class JugadorDao {
    public int insertarJugador(String nombre, int dorsal, int clubId) throws SQLException {
        if (nombre == null || nombre.isBlank() || dorsal <= 0)
            throw new IllegalArgumentException("Nombre y dorsal válidos obligatorios");
        String sql = "INSERT INTO jugador(nombre, dorsal, club_id) VALUES (?, ?, ?)";
        try (Connection con = Conexion.abrir();
             PreparedStatement st = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, nombre.trim());
            st.setInt(2, dorsal);
            st.setInt(3, clubId);
            st.executeUpdate();
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            throw new SQLException("No se ha generado el ID del jugador");
        }
    }

    // Lista de hijos de un padre (vacía si el padre no existe)
    public List<Jugador> listarPlantilla(int clubId) throws SQLException {
        String sql = "SELECT id, nombre, dorsal, club_id FROM jugador WHERE club_id = ? ORDER BY dorsal";
        List<Jugador> resultado = new ArrayList<>();
        try (Connection con = Conexion.abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, clubId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    resultado.add(new Jugador(rs.getInt("id"), rs.getString("nombre"),
                            rs.getInt("dorsal"), rs.getInt("club_id")));
                }
            }
        }
        return resultado;
    }

    public boolean borrarJugador(int id) throws SQLException {
        try (Connection con = Conexion.abrir();
             PreparedStatement st = con.prepareStatement("DELETE FROM jugador WHERE id = ?")) {
            st.setInt(1, id);
            return st.executeUpdate() == 1;
        }
    }
}

// ====================================================================
// PARTE 1 · R02 · TRANSACCIONES Y PROCEDIMIENTOS (OperacionesClubes.java)
// ====================================================================
/*
CÓMO USAR EN EL EXAMEN:
- Transacción = varias escrituras que se hacen TODAS o NINGUNA.
- Receta (copia TRANSACCION BASE y rellena el hueco):
    1. Validar argumentos (IllegalArgumentException) ANTES de conectar.
    2. try (Connection con = abrir()) { con.setAutoCommit(false);
    3. try { ...todas las sentencias con "con"... con.commit(); return ...; }
    4. catch (SQLException e) { con.rollback(); throw e; }
- Cada UPDATE que "tiene que" afectar a 1 fila:
      if (st.executeUpdate() != 1) throw new SQLException("motivo");
  Ese throw salta al catch -> rollback -> nada queda a medias.
- "Solo si hay suficiente": WHERE id = ? AND stock >= ?   (el mismo valor 2 veces)
*/
class OperacionesClubes {
    private Connection abrir() throws SQLException {
        return Conexion.abrir();
    }

    // [BUSCAR: TRANSACCION BASE] - PLANTILLA VACÍA (copia y rellena)
    public int plantillaTransaccion(int a, int b) throws SQLException {
        // 1. validar aquí (IllegalArgumentException)
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                // 2. sentencias con "con" (SELECT / UPDATE / INSERT)
                //    try (PreparedStatement st = con.prepareStatement("...")) { ... }
                con.commit();
                return 0;                       // <<< ADAPTAR: lo que pida (id, true...)
            } catch (SQLException e) {
                con.rollback();                 // deshace TODO lo de esta conexión
                throw e;                        // y avisa a Main
            }
        }
    }

    // [BUSCAR: TRANSFERIR] - restar en uno + sumar en otro + registrar (T02)
    // Mismo esquema que: trasladarRegalos (restar origen, sumar destino, insertar traslado)
    public long transferir(int origenId, int destinoId, BigDecimal importe) throws SQLException {
        if (origenId == destinoId || importe == null || importe.signum() <= 0)
            throw new IllegalArgumentException("Transferencia no válida");
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                // 1) Restar SOLO si hay saldo suficiente
                try (PreparedStatement st = con.prepareStatement(
                        "UPDATE club SET presupuesto = presupuesto - ? WHERE id = ? AND presupuesto >= ?")) {
                    st.setBigDecimal(1, importe);
                    st.setInt(2, origenId);
                    st.setBigDecimal(3, importe);
                    if (st.executeUpdate() != 1) throw new SQLException("Origen inexistente o saldo insuficiente");
                }
                // 2) Sumar al destino
                try (PreparedStatement st = con.prepareStatement(
                        "UPDATE club SET presupuesto = presupuesto + ? WHERE id = ?")) {
                    st.setBigDecimal(1, importe);
                    st.setInt(2, destinoId);
                    if (st.executeUpdate() != 1) throw new SQLException("El club destino no existe");
                }
                // 3) Registrar el movimiento y devolver su ID
                long id;
                try (PreparedStatement st = con.prepareStatement(
                        "INSERT INTO movimiento(club_origen_id, club_destino_id, importe) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    st.setInt(1, origenId);
                    st.setInt(2, destinoId);
                    st.setBigDecimal(3, importe);
                    st.executeUpdate();
                    try (ResultSet rs = st.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se ha generado el ID");
                        id = rs.getLong(1);
                    }
                }
                con.commit();
                return id;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // [BUSCAR: LEER E INSERTAR] - leer un dato -> UPDATE condicionado -> INSERT (R02.2)
    // Mismo esquema que registrarPedido (leer precio, calcular importe,
    // descontar stock si hay, insertar pedido y devolver su ID).
    // Necesita la tabla fichaje (ver SQL).
    public long ficharJugador(int jugadorId, BigDecimal coste) throws SQLException {
        if (coste == null || coste.signum() <= 0 || coste.scale() > 2)
            throw new IllegalArgumentException("Coste positivo con dos decimales como máximo");
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                // 1) Leer el dato que necesito (si no existe -> SQLException)
                int clubId;
                try (PreparedStatement st = con.prepareStatement("SELECT club_id FROM jugador WHERE id = ?")) {
                    st.setInt(1, jugadorId);
                    try (ResultSet rs = st.executeQuery()) {
                        if (!rs.next()) throw new SQLException("No existe ese jugador");
                        clubId = rs.getInt("club_id");
                    }
                }
                // (registrarPedido: aquí leerías el precio y calcularías
                //  BigDecimal importe = precio.multiply(BigDecimal.valueOf(cantidad));)

                // 2) Descontar solo si llega
                try (PreparedStatement st = con.prepareStatement(
                        "UPDATE club SET presupuesto = presupuesto - ? WHERE id = ? AND presupuesto >= ?")) {
                    st.setBigDecimal(1, coste);
                    st.setInt(2, clubId);
                    st.setBigDecimal(3, coste);
                    if (st.executeUpdate() != 1) throw new SQLException("Presupuesto insuficiente");
                }
                // 3) Insertar y devolver el ID
                long id;
                try (PreparedStatement st = con.prepareStatement(
                        "INSERT INTO fichaje(jugador_id, club_id, coste) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    st.setInt(1, jugadorId);
                    st.setInt(2, clubId);
                    st.setBigDecimal(3, coste);
                    st.executeUpdate();
                    try (ResultSet rs = st.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se ha generado el ID");
                        id = rs.getLong(1);
                    }
                }
                con.commit();
                return id;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // [BUSCAR: DESHACER] - "devuelve false SIN modificar" + invertir + borrar (R02.1)
    // Si el dato no existe: rollback (no hay nada hecho) y return false.
    // Mismo esquema que trasladarReserva (si no existe o destino == origen -> false).
    public boolean deshacerMovimiento(long idMovimiento) throws SQLException {
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                int origen, destino;
                BigDecimal importe;
                try (PreparedStatement st = con.prepareStatement(
                        "SELECT club_origen_id, club_destino_id, importe FROM movimiento WHERE id = ?")) {
                    st.setLong(1, idMovimiento);
                    try (ResultSet rs = st.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();       // termina la transacción sin cambios
                            return false;
                        }
                        origen = rs.getInt("club_origen_id");
                        destino = rs.getInt("club_destino_id");
                        importe = rs.getBigDecimal("importe");
                    }
                }
                // Al revés que transferir: quitar al destino (si le llega) y devolver al origen
                try (PreparedStatement st = con.prepareStatement(
                        "UPDATE club SET presupuesto = presupuesto - ? WHERE id = ? AND presupuesto >= ?")) {
                    st.setBigDecimal(1, importe);
                    st.setInt(2, destino);
                    st.setBigDecimal(3, importe);
                    if (st.executeUpdate() != 1) throw new SQLException("El destino no tiene saldo para devolver");
                }
                try (PreparedStatement st = con.prepareStatement(
                        "UPDATE club SET presupuesto = presupuesto + ? WHERE id = ?")) {
                    st.setBigDecimal(1, importe);
                    st.setInt(2, origen);
                    if (st.executeUpdate() != 1) throw new SQLException("No existe el club de origen");
                }
                try (PreparedStatement st = con.prepareStatement("DELETE FROM movimiento WHERE id = ?")) {
                    st.setLong(1, idMovimiento);
                    if (st.executeUpdate() != 1) throw new SQLException("No se pudo borrar el movimiento");
                }
                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // [BUSCAR: ALTA CON LISTA] - insertar el padre, coger su ID e insertar
    // TODOS los hijos con ese ID, en UNA transacción (R05.2, sirve también en parte 1)
    public int registrarClubConPlantilla(String nombre, String ciudad, BigDecimal presupuesto,
                                         List<AltaJugador> plantilla) throws SQLException {
        if (nombre == null || nombre.isBlank() || ciudad == null || ciudad.isBlank()
                || presupuesto == null || presupuesto.signum() < 0 || presupuesto.scale() > 2
                || plantilla == null || plantilla.isEmpty())
            throw new IllegalArgumentException("Datos del club o plantilla inválidos");
        for (AltaJugador j : plantilla) {
            if (j == null || j.nombre() == null || j.nombre().isBlank() || j.dorsal() <= 0)
                throw new IllegalArgumentException("Datos del jugador inválidos");
        }
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                int clubId;
                try (PreparedStatement st = con.prepareStatement(
                        "INSERT INTO club(nombre, ciudad, presupuesto) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    st.setString(1, nombre.trim());
                    st.setString(2, ciudad.trim());
                    st.setBigDecimal(3, presupuesto);
                    st.executeUpdate();
                    try (ResultSet rs = st.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se ha obtenido el ID del club");
                        clubId = rs.getInt(1);
                    }
                }
                // Un mismo PreparedStatement para todos: cambio los "?" y ejecuto en el for
                try (PreparedStatement st = con.prepareStatement(
                        "INSERT INTO jugador(nombre, dorsal, club_id) VALUES (?, ?, ?)")) {
                    for (AltaJugador j : plantilla) {
                        st.setString(1, j.nombre().trim());
                        st.setInt(2, j.dorsal());
                        st.setInt(3, clubId);
                        st.executeUpdate();        // si el dorsal se repite -> SQLException -> rollback
                    }
                }
                con.commit();                      // UN commit al final, no uno por jugador
                return clubId;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // [BUSCAR: PRUEBA ROLLBACK] - fallo PROVOCADO entre un UPDATE válido y el commit (R02.5)
    // En Main: leer antes, llamar (captura la excepción), leer después -> iguales.
    public void probarRollback(int clubId) throws SQLException {
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement st = con.prepareStatement(
                        "UPDATE club SET presupuesto = presupuesto + 100 WHERE id = ?")) {
                    st.setInt(1, clubId);
                    if (st.executeUpdate() != 1) throw new SQLException("Club inexistente");
                }
                throw new SQLException("Fallo provocado ANTES del commit");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // [BUSCAR: PROCEDIMIENTO] - CallableStatement con IN y OUT (R02.4)
    // 1er "?" = IN (setX), 2º "?" = OUT (registerOutParameter + getX)
    public int contarClubesCiudad(String ciudad) throws SQLException {
        try (Connection con = abrir();
             CallableStatement st = con.prepareCall("{call contar_clubes_ciudad(?, ?)}")) {   // <<< ADAPTAR nombre
            st.setString(1, ciudad);                       // IN  (setInt si es un id)
            st.registerOutParameter(2, Types.INTEGER);     // OUT (antes de execute)
            st.execute();
            return st.getInt(2);
        }
    }

    // Procedimiento del curso (ya existe en ad_ud2): contar_jugadores(IN club, OUT total)
    public int contarJugadores(int clubId) throws SQLException {
        try (Connection con = abrir();
             CallableStatement st = con.prepareCall("{call contar_jugadores(?, ?)}")) {
            st.setInt(1, clubId);
            st.registerOutParameter(2, Types.INTEGER);
            st.execute();
            return st.getInt(2);
        }
    }

    // OUT decimal: Types.DECIMAL + getBigDecimal (0 si no hay, por el COALESCE del SQL)
    public BigDecimal totalPresupuestoCiudad(String ciudad) throws SQLException {
        try (Connection con = abrir();
             CallableStatement st = con.prepareCall("{call total_presupuesto_ciudad(?, ?)}")) {
            st.setString(1, ciudad);
            st.registerOutParameter(2, Types.DECIMAL);
            st.execute();
            BigDecimal total = st.getBigDecimal(2);
            return total == null ? BigDecimal.ZERO : total;
        }
    }
}

// ====================================================================
// [BUSCAR: MAIN PARTE 1] - COMPROBACIONES EN MAIN (estilo del profe)
// ====================================================================
/*
CÓMO USAR EN EL EXAMEN:
- El enunciado dice "Comprobaciones en Main: crea, busca, modifica, borra,
  prueba X...". Haz UNA comprobación por cada frase.
- comprobar(condición, "mensaje") lanza AssertionError si NO se cumple.
- Para "debe fallar": try { llamada; throw new AssertionError(...) }
  catch (SQLException e) { println("Error esperado: ...") }
- Para rollback: guarda el valor ANTES, provoca el fallo, compara DESPUÉS.
*/
class MainParte1 {
    static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }

    public static void main(String[] args) {
        ClubDao dao = new ClubDao();
        JugadorDao jugadores = new JugadorDao();
        OperacionesClubes op = new OperacionesClubes();
        try {
            // ---- CRUD de un elemento TEMPORAL (nombre único para poder repetir) ----
            String nombre = "Club prueba " + System.currentTimeMillis();
            int id = dao.crearClub(nombre, "Jaén", new BigDecimal("100.00"));
            System.out.println("Creado: " + dao.buscarClub(id));
            comprobar(dao.cambiarPresupuesto(id, new BigDecimal("150.50")), "No se modificó");
            comprobar(dao.buscarClub(id).orElseThrow().presupuesto()
                    .compareTo(new BigDecimal("150.50")) == 0, "Presupuesto incorrecto");
            comprobar(!dao.cambiarCiudad(-1, "X"), "Modificó un ID inexistente");
            comprobar(dao.borrarClub(id) && dao.buscarClub(id).isEmpty(), "No se borró");
            comprobar(!dao.borrarClub(id), "Borró dos veces");
            System.out.println("Clubes: " + dao.listarClubes());

            // ---- Consultas ----
            System.out.println("De Granada: " + dao.listarPorCiudad("Granada"));
            comprobar(dao.listarPorCiudad("O'Donnell").isEmpty(), "La comilla rompe la consulta");
            System.out.println("Resumen: " + dao.resumenClubes());
            System.out.println("Total Granada: " + dao.presupuestoTotalPorCiudad("Granada"));
            comprobar(dao.presupuestoTotalPorCiudad("Nada").compareTo(BigDecimal.ZERO) == 0, "Debe ser 0");

            // ---- Validación: debe lanzar IllegalArgumentException ----
            try {
                dao.crearClub("", "Jaén", BigDecimal.ONE);
                throw new AssertionError("Se esperaba IllegalArgumentException");
            } catch (IllegalArgumentException e) {
                System.out.println("Error esperado: " + e.getMessage());
            }

            // ---- FK: borrar un padre con hijos debe FALLAR (MySQL lo impide) ----
            try {
                dao.borrarClub(1);
                throw new AssertionError("Se esperaba SQLException");
            } catch (SQLException e) {
                System.out.println("Error esperado: " + ErroresSql.explicar(e));
            }

            // ---- Transacción correcta ----
            BigDecimal antes1 = dao.buscarClub(1).orElseThrow().presupuesto();
            BigDecimal antes2 = dao.buscarClub(2).orElseThrow().presupuesto();
            long mov = op.transferir(1, 2, new BigDecimal("10.00"));
            comprobar(dao.buscarClub(1).orElseThrow().presupuesto()
                    .compareTo(antes1.subtract(new BigDecimal("10.00"))) == 0, "Origen mal");
            System.out.println("Movimiento " + mov + ": " + dao.historialMovimientos(1));

            // ---- Transacción que FALLA a mitad: todo debe quedar igual ----
            BigDecimal antes = dao.buscarClub(1).orElseThrow().presupuesto();
            try {
                op.transferir(1, 99999, new BigDecimal("5.00"));   // destino no existe
                throw new AssertionError("Se esperaba SQLException");
            } catch (SQLException e) {
                System.out.println("Rollback esperado: " + e.getMessage());
            }
            comprobar(dao.buscarClub(1).orElseThrow().presupuesto().compareTo(antes) == 0,
                    "El rollback no restauró el presupuesto");

            // ---- Deshacer (devuelve el dinero) e inexistente (false) ----
            comprobar(op.deshacerMovimiento(mov), "No se deshizo");
            comprobar(!op.deshacerMovimiento(-1), "Deshizo uno inexistente");
            comprobar(dao.buscarClub(2).orElseThrow().presupuesto().compareTo(antes2) == 0, "Destino mal");

            // ---- Prueba de fallo intermedio con antes/después ----
            BigDecimal previo = dao.buscarClub(3).orElseThrow().presupuesto();
            try {
                op.probarRollback(3);
            } catch (SQLException e) {
                System.out.println("Fallo provocado: " + e.getMessage());
            }
            System.out.println("Antes " + previo + " / después " + dao.buscarClub(3).orElseThrow().presupuesto());

            // ---- Procedimiento: caso con resultados y caso sin resultados (0) ----
            System.out.println("Jugadores club 1: " + op.contarJugadores(1));
            comprobar(op.contarJugadores(-1) == 0, "Inexistente debe dar 0");

            // ---- Alta con lista: el dorsal repetido debe deshacer TODO ----
            String nombreMal = "Rollback " + System.currentTimeMillis();
            try {
                op.registrarClubConPlantilla(nombreMal, "Jaén", BigDecimal.TEN,
                        List.of(new AltaJugador("Uno", 1), new AltaJugador("Dos", 2), new AltaJugador("Tres", 2)));
                throw new AssertionError("Se esperaba SQLException");
            } catch (SQLException e) {
                System.out.println("Error esperado: " + ErroresSql.explicar(e));
            }
            for (Club c : dao.listarClubes()) {
                comprobar(!c.nombre().equals(nombreMal), "El club quedó guardado");
            }

            System.out.println("TODAS LAS COMPROBACIONES CORRECTAS");
        } catch (SQLException e) {
            System.err.println("Error SQL: " + ErroresSql.explicar(e));
        }
    }
}

// ====================================================================
// [BUSCAR: ERRORES SQL] - EXPLICAR EL ERROR DE MySQL (R01.4, para Main)
// ====================================================================
// e.getErrorCode() da el número de MySQL. Úsalo en Main, NO en el DAO.
class ErroresSql {
    static String explicar(SQLException e) {
        return switch (e.getErrorCode()) {
            case 1062 -> "Valor duplicado (UNIQUE): " + e.getMessage();
            case 1451 -> "No se puede borrar: tiene filas que dependen de él (FK)";
            case 1452 -> "La FK apunta a un ID que no existe";
            case 3819 -> "No cumple una restricción CHECK";
            case 1048 -> "Falta un valor obligatorio (NOT NULL)";
            case 1305 -> "El procedimiento no existe: créalo en MySQL";
            case 1146 -> "La tabla no existe: carga el .sql";
            case 1054 -> "Columna mal escrita en el SQL";
            default -> e.getMessage();          // nuestros throw new SQLException("...") (código 0)
        };
    }
}

// ====================================================================
// PARTE 2 · R05 · COMPONENTE REUTILIZABLE
// ====================================================================
/*
CÓMO USAR EN EL EXAMEN:
- Proyecto "componente" (paquete es.curso.ad.componente):
    · los records                       (Club.java, Jugador.java...)
    · la interfaz RepositorioXxx.java    (solo las firmas)
    · RepositorioMysql.java              (implements + el SQL)
    · pom SIN exec  ->  mvn clean install
- Proyecto "consumidor" (paquete es.curso.ad.consumidor):
    · pom con la dependencia del componente
    · Main.java: variable del TIPO DE LA INTERFAZ = new RepositorioMysql(url, usuario, clave)
    · (si lo piden) PruebasRepositorio.java
    · NO lleva SQL ni copias de las clases del componente.
- Los métodos de RepositorioMysql son los MISMOS que los del DAO de la
  parte 1. Solo cambia la forma de abrir la conexión (con los campos url,
  usuario, clave) y que llevan @Override.
*/

// [BUSCAR: INTERFAZ] - el contrato: solo firmas, todas con throws SQLException
interface RepositorioClubes {                                              // <<< ADAPTAR nombre
    List<Club> listar() throws SQLException;
    Optional<Club> buscar(int id) throws SQLException;
    List<Club> clubesPorPresupuesto(BigDecimal minimo, BigDecimal maximo) throws SQLException;
    List<Jugador> listarPlantilla(int clubId) throws SQLException;
    List<MovimientoClub> historialMovimientos(int clubId) throws SQLException;
    int registrarClubConPlantilla(String nombre, String ciudad, BigDecimal presupuesto,
                                  List<AltaJugador> plantilla) throws SQLException;
    // Versión antigua de la R05 (por si lo piden):
    List<Club> buscarPorCiudad(String ciudad) throws SQLException;
    int crearClub(String nombre, String ciudad, BigDecimal presupuesto) throws SQLException;
    boolean borrarClub(int id) throws SQLException;
}

// [BUSCAR: REPOSITORIO MYSQL] - la implementación con JDBC
class RepositorioMysql implements RepositorioClubes {                       // <<< ADAPTAR interfaz
    private final String url;
    private final String usuario;
    private final String clave;

    // El consumidor le pasa los datos de conexión (aquí NO hay clase Conexion)
    public RepositorioMysql(String url, String usuario, String clave) {
        this.url = url;
        this.usuario = usuario;
        this.clave = clave;
    }

    private Connection abrir() throws SQLException {
        return DriverManager.getConnection(url, usuario, clave);
    }

    private Club construir(ResultSet rs) throws SQLException {
        return new Club(rs.getInt("id"), rs.getString("nombre"),
                rs.getString("ciudad"), rs.getBigDecimal("presupuesto"));
    }

    @Override
    public List<Club> listar() throws SQLException {
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement("SELECT id, nombre, ciudad, presupuesto FROM club ORDER BY id");
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) resultado.add(construir(rs));
        }
        return resultado;
    }

    @Override
    public Optional<Club> buscar(int id) throws SQLException {
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement("SELECT id, nombre, ciudad, presupuesto FROM club WHERE id = ?")) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) return Optional.of(construir(rs));
            }
        }
        return Optional.empty();
    }

    // Filtro con validación (se rechaza ANTES de consultar MySQL)
    @Override
    public List<Club> clubesPorPresupuesto(BigDecimal minimo, BigDecimal maximo) throws SQLException {
        if (minimo == null || maximo == null || minimo.signum() < 0 || maximo.signum() < 0
                || minimo.compareTo(maximo) > 0) throw new IllegalArgumentException("Intervalo de presupuesto inválido");
        String sql = "SELECT id, nombre, ciudad, presupuesto FROM club "
                + "WHERE presupuesto BETWEEN ? AND ? ORDER BY presupuesto DESC, nombre";
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setBigDecimal(1, minimo);
            st.setBigDecimal(2, maximo);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) resultado.add(construir(rs));
            }
        }
        return resultado;
    }

    @Override
    public List<Jugador> listarPlantilla(int clubId) throws SQLException {
        String sql = "SELECT id, nombre, dorsal, club_id FROM jugador WHERE club_id = ? ORDER BY dorsal";
        List<Jugador> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, clubId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    resultado.add(new Jugador(rs.getInt("id"), rs.getString("nombre"),
                            rs.getInt("dorsal"), rs.getInt("club_id")));
                }
            }
        }
        return resultado;
    }

    // JOIN con la misma tabla dos veces (alias o / d)
    @Override
    public List<MovimientoClub> historialMovimientos(int clubId) throws SQLException {
        String sql = "SELECT m.id, o.nombre AS origen, d.nombre AS destino, m.importe "
                + "FROM movimiento m JOIN club o ON m.club_origen_id = o.id "
                + "JOIN club d ON m.club_destino_id = d.id "
                + "WHERE m.club_origen_id = ? OR m.club_destino_id = ? ORDER BY m.id DESC";
        List<MovimientoClub> resultado = new ArrayList<>();
        try (Connection con = abrir(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, clubId);
            st.setInt(2, clubId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    resultado.add(new MovimientoClub(rs.getLong("id"), rs.getString("origen"),
                            rs.getString("destino"), rs.getBigDecimal("importe")));
                }
            }
        }
        return resultado;
    }

    // Alta padre + lista de hijos en UNA transacción (ver ALTA CON LISTA)
    @Override
    public int registrarClubConPlantilla(String nombre, String ciudad, BigDecimal presupuesto,
                                         List<AltaJugador> plantilla) throws SQLException {
        if (nombre == null || nombre.isBlank() || ciudad == null || ciudad.isBlank()
                || presupuesto == null || presupuesto.signum() < 0 || presupuesto.scale() > 2
                || plantilla == null || plantilla.isEmpty())
            throw new IllegalArgumentException("Datos del club o plantilla inválidos");
        for (AltaJugador j : plantilla) {
            if (j == null || j.nombre() == null || j.nombre().isBlank() || j.dorsal() <= 0)
                throw new IllegalArgumentException("Datos del jugador inválidos");
        }
        try (Connection con = abrir()) {
            con.setAutoCommit(false);
            try {
                int clubId;
                try (PreparedStatement st = con.prepareStatement(
                        "INSERT INTO club(nombre, ciudad, presupuesto) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    st.setString(1, nombre.trim());
                    st.setString(2, ciudad.trim());
                    st.setBigDecimal(3, presupuesto);
                    st.executeUpdate();
                    try (ResultSet rs = st.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se ha obtenido el ID del club");
                        clubId = rs.getInt(1);
                    }
                }
                try (PreparedStatement st = con.prepareStatement(
                        "INSERT INTO jugador(nombre, dorsal, club_id) VALUES (?, ?, ?)")) {
                    for (AltaJugador j : plantilla) {
                        st.setString(1, j.nombre().trim());
                        st.setInt(2, j.dorsal());
                        st.setInt(3, clubId);
                        st.executeUpdate();
                    }
                }
                con.commit();
                return clubId;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    @Override
    public List<Club> buscarPorCiudad(String ciudad) throws SQLException {
        if (ciudad == null || ciudad.isBlank()) throw new IllegalArgumentException("Ciudad obligatoria");
        List<Club> resultado = new ArrayList<>();
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement(
                     "SELECT id, nombre, ciudad, presupuesto FROM club WHERE ciudad = ? ORDER BY nombre")) {
            st.setString(1, ciudad);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) resultado.add(construir(rs));
            }
        }
        return resultado;
    }

    @Override
    public int crearClub(String nombre, String ciudad, BigDecimal presupuesto) throws SQLException {
        if (nombre == null || nombre.isBlank() || ciudad == null || ciudad.isBlank()
                || presupuesto == null || presupuesto.signum() < 0)
            throw new IllegalArgumentException("Datos del club inválidos");
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement(
                     "INSERT INTO club(nombre, ciudad, presupuesto) VALUES (?, ?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, nombre.trim());
            st.setString(2, ciudad.trim());
            st.setBigDecimal(3, presupuesto);
            st.executeUpdate();     // nombre repetido -> SQLException 1062 (UNIQUE)
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            throw new SQLException("No se ha generado el ID");
        }
    }

    @Override
    public boolean borrarClub(int id) throws SQLException {
        try (Connection con = abrir();
             PreparedStatement st = con.prepareStatement("DELETE FROM club WHERE id = ?")) {
            st.setInt(1, id);
            return st.executeUpdate() == 1;      // false = no existía
        }
    }
}

// [BUSCAR: REPOSITORIO TXT] - SEGUNDA implementación con un fichero (UD1)
// Solo si el enunciado pide "otra implementación con archivo de texto".
// Fichero datos/clubes.txt con líneas:  id;nombre;ciudad;presupuesto
// Misma interfaz -> el Main funciona igual cambiando SOLO el "new".
// Los errores de fichero se "envuelven" en SQLException para respetar el contrato.
class RepositorioTxt implements RepositorioClubes {
    private final Path ruta;

    public RepositorioTxt(Path ruta) {
        this.ruta = ruta;
    }

    private List<Club> leerTodos() throws SQLException {
        List<Club> clubes = new ArrayList<>();
        try {
            if (Files.notExists(ruta)) return clubes;
            for (String linea : Files.readAllLines(ruta, StandardCharsets.UTF_8)) {
                if (linea.isBlank()) continue;
                String[] c = linea.split(";", -1);
                clubes.add(new Club(Integer.parseInt(c[0].trim()), c[1], c[2], new BigDecimal(c[3].trim())));
            }
        } catch (IOException | RuntimeException e) {
            throw new SQLException("Error leyendo " + ruta + ": " + e.getMessage(), e);
        }
        return clubes;
    }

    private void guardarTodos(List<Club> clubes) throws SQLException {
        List<String> lineas = new ArrayList<>();
        for (Club c : clubes) {
            lineas.add(c.id() + ";" + c.nombre() + ";" + c.ciudad() + ";" + c.presupuesto());
        }
        try {
            if (ruta.getParent() != null) Files.createDirectories(ruta.getParent());
            Files.write(ruta, lineas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new SQLException("Error escribiendo " + ruta + ": " + e.getMessage(), e);
        }
    }

    @Override
    public List<Club> listar() throws SQLException {
        List<Club> clubes = leerTodos();
        clubes.sort(Comparator.comparingInt(Club::id));
        return clubes;
    }

    @Override
    public Optional<Club> buscar(int id) throws SQLException {
        for (Club c : leerTodos()) {
            if (c.id() == id) return Optional.of(c);
        }
        return Optional.empty();
    }

    @Override
    public List<Club> buscarPorCiudad(String ciudad) throws SQLException {
        if (ciudad == null || ciudad.isBlank()) throw new IllegalArgumentException("Ciudad obligatoria");
        List<Club> resultado = new ArrayList<>();
        for (Club c : leerTodos()) {
            if (c.ciudad().equals(ciudad)) resultado.add(c);
        }
        resultado.sort(Comparator.comparing(Club::nombre));
        return resultado;
    }

    @Override
    public List<Club> clubesPorPresupuesto(BigDecimal minimo, BigDecimal maximo) throws SQLException {
        if (minimo == null || maximo == null || minimo.signum() < 0 || maximo.signum() < 0
                || minimo.compareTo(maximo) > 0) throw new IllegalArgumentException("Intervalo de presupuesto inválido");
        List<Club> resultado = new ArrayList<>();
        for (Club c : leerTodos()) {
            if (c.presupuesto().compareTo(minimo) >= 0 && c.presupuesto().compareTo(maximo) <= 0) resultado.add(c);
        }
        resultado.sort(Comparator.comparing(Club::presupuesto).reversed().thenComparing(Club::nombre));
        return resultado;
    }

    // Igual semántica que MySQL: nombre repetido -> SQLException
    @Override
    public int crearClub(String nombre, String ciudad, BigDecimal presupuesto) throws SQLException {
        if (nombre == null || nombre.isBlank() || ciudad == null || ciudad.isBlank()
                || presupuesto == null || presupuesto.signum() < 0)
            throw new IllegalArgumentException("Datos del club inválidos");
        List<Club> clubes = leerTodos();
        int maxId = 0;
        for (Club c : clubes) {
            if (c.nombre().equalsIgnoreCase(nombre.trim())) throw new SQLException("Nombre duplicado: " + nombre);
            maxId = Math.max(maxId, c.id());
        }
        Club nuevo = new Club(maxId + 1, nombre.trim(), ciudad.trim(), presupuesto);
        clubes.add(nuevo);
        guardarTodos(clubes);
        return nuevo.id();
    }

    @Override
    public boolean borrarClub(int id) throws SQLException {
        List<Club> clubes = leerTodos();
        boolean borrado = clubes.removeIf(c -> c.id() == id);
        if (borrado) guardarTodos(clubes);       // si no existe, NO reescribe
        return borrado;
    }

    // El fichero no guarda jugadores ni movimientos: listas vacías
    @Override
    public List<Jugador> listarPlantilla(int clubId) { return new ArrayList<>(); }

    @Override
    public List<MovimientoClub> historialMovimientos(int clubId) { return new ArrayList<>(); }

    @Override
    public int registrarClubConPlantilla(String nombre, String ciudad, BigDecimal presupuesto,
                                         List<AltaJugador> plantilla) {
        throw new UnsupportedOperationException("El repositorio de texto no guarda plantillas");
    }
}

// ====================================================================
// [BUSCAR: PRUEBAS] - PruebasRepositorio.java (en el CONSUMIDOR)
// ====================================================================
/*
- Recibe la INTERFAZ (vale para MySQL y para TXT).
- Comprueba con condiciones que lanzan AssertionError; NO basta con imprimir.
- NO accede a MySQL directamente: solo llama a métodos del repositorio.
- Nombres únicos en cada ejecución (UUID) para poder ejecutar varias veces.
- No uses "assert x;" de Java: está desactivado si no ejecutas con -ea.
*/
class PruebasRepositorio {
    public static void ejecutar(RepositorioClubes repo) throws SQLException {
        // Básicas (R05 antigua): buscar inexistente vacío, listar no null
        comprobar(repo.buscar(99999).isEmpty(), "buscar(99999) debería estar vacío");
        comprobar(repo.listar() != null, "listar() no debe devolver null");

        // Alta correcta con 3 jugadores
        String sufijo = UUID.randomUUID().toString();
        String nombre = "Club prueba " + sufijo;
        BigDecimal presupuesto = new BigDecimal("123.45");
        int id = repo.registrarClubConPlantilla(nombre, "Granada", presupuesto,
                List.of(new AltaJugador("Ana", 8), new AltaJugador("Luis", 3), new AltaJugador("Eva", 10)));
        Club club = repo.buscar(id).orElseThrow(() -> new AssertionError("Club no encontrado"));
        comprobar(club.nombre().equals(nombre) && club.presupuesto().compareTo(presupuesto) == 0,
                "Datos del club incorrectos");
        List<Jugador> plantilla = repo.listarPlantilla(id);
        comprobar(plantilla.size() == 3, "No hay tres jugadores");
        for (Jugador j : plantilla) {
            comprobar(j.clubId() == id, "club_id del jugador incorrecto");
        }
        comprobar(plantilla.get(0).dorsal() == 3, "No está ordenado por dorsal");
        comprobar(repo.clubesPorPresupuesto(presupuesto, presupuesto).contains(club), "El filtro debe incluir los extremos");
        comprobar(repo.listarPlantilla(-1).isEmpty(), "Plantilla inexistente no vacía");

        // Argumento inválido -> IllegalArgumentException
        try {
            repo.clubesPorPresupuesto(BigDecimal.TEN, BigDecimal.ZERO);
            throw new AssertionError("No se rechazó el intervalo inválido");
        } catch (IllegalArgumentException esperada) {
            // correcto
        }

        // Dorsal repetido -> SQLException 1062 y NO queda el club
        String nombreFallido = "Club rollback " + sufijo;
        boolean fallo = false;
        try {
            repo.registrarClubConPlantilla(nombreFallido, "Granada", presupuesto,
                    List.of(new AltaJugador("Uno", 1), new AltaJugador("Dos", 2), new AltaJugador("Tres", 2)));
        } catch (SQLException e) {
            if (e.getErrorCode() != 1062) throw e;     // otro error = fallo de verdad
            fallo = true;
        }
        comprobar(fallo, "MySQL no rechazó el dorsal duplicado");
        for (Club c : repo.listar()) {
            comprobar(!c.nombre().equals(nombreFallido), "El rollback no eliminó el club");
        }

        // Escritura (R05 antigua): duplicado lanza SQLException, borrar inexistente = false
        String temporal = "Temporal " + sufijo;
        int idTemp = repo.crearClub(temporal, "Jaén", BigDecimal.ONE);
        try {
            repo.crearClub(temporal, "Jaén", BigDecimal.ONE);
            throw new AssertionError("Aceptó un nombre duplicado");
        } catch (SQLException esperada) {
            // correcto
        }
        comprobar(repo.borrarClub(idTemp), "No borró el temporal");
        comprobar(!repo.borrarClub(idTemp), "Borrar inexistente debe dar false");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}

// ====================================================================
// [BUSCAR: CONSUMIDOR] - Main.java del consumidor
// ====================================================================
// package es.curso.ad.consumidor;
// import java.sql.*; import java.util.*; import java.math.BigDecimal;
// import es.curso.ad.componente.*;        <- las clases vienen del JAR
class MainConsumidor {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/ad_ud2";                  // <<< ADAPTAR base
        // Variable del tipo de la INTERFAZ: cambiar de implementación = cambiar solo esta línea
        RepositorioClubes repo = new RepositorioMysql(url, "ad_user", "ad_pass");
        // RepositorioClubes repo = new RepositorioTxt(Path.of("datos", "clubes.txt"));
        try {
            System.out.println("Clubes: " + repo.listar());
            System.out.println("Club 2: " + repo.buscar(2).orElse(null));
            System.out.println("Entre 1000 y 2500: "
                    + repo.clubesPorPresupuesto(new BigDecimal("1000"), new BigDecimal("2500")));
            System.out.println("Plantilla club 1: " + repo.listarPlantilla(1));
            System.out.println("Plantilla inexistente: " + repo.listarPlantilla(-1));
            System.out.println("Historial club 1: " + repo.historialMovimientos(1));
            // Validación: se rechaza antes de ir a MySQL
            try {
                repo.clubesPorPresupuesto(new BigDecimal("-1"), BigDecimal.TEN);
            } catch (IllegalArgumentException e) {
                System.out.println("Error esperado: " + e.getMessage());
            }
            PruebasRepositorio.ejecutar(repo);
            System.out.println("Pruebas superadas");
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

/*
======================================================================
[BUSCAR: COMPARACION] - ¿JDBC, ORM, MongoDB o FICHERO? (R05.5, teoría)
======================================================================
(a) Fichajes y presupuestos -> JDBC (o ORM) sobre MySQL: necesita
    TRANSACCIONES (todo o nada), FK y CHECK que protegen el dinero.
(b) Histórico de eventos con estructura variable -> MongoDB: cada
    documento puede tener campos distintos sin cambiar un esquema.
(c) Exportar a otro sistema -> FICHERO (CSV / JSON / XML): formato
    portable que el otro sistema puede leer sin acceder a nuestra base.
Criterios: integridad (FK, transacciones), consultas (SQL, JOIN),
estructura (fija o variable) y mantenimiento (ORM = menos SQL a mano).
======================================================================
*/

/*
======================================================================
[BUSCAR: CHECKLIST] - ANTES DE ENTREGAR
======================================================================
ERRORES QUE QUITAN PUNTOS:
 1. Concatenar valores en el SQL ("... WHERE id = " + id): usa "?".
 2. println o Scanner dentro del DAO / RepositorioMysql.
 3. No cerrar recursos: todo dentro de try ( ... ).
 4. Leer el ResultSet sin rs.next().
 5. Devolver null en vez de Optional.empty() / lista vacía / BigDecimal.ZERO.
 6. Transacción: olvidar setAutoCommit(false), commit, o el rollback en el catch.
 7. Transacción: abrir OTRA conexión dentro (llamar a dao.buscar() dentro).
 8. Un UPDATE condicionado sin comprobar las filas (executeUpdate() != 1).
 9. Borrar los hijos para poder borrar el padre (el enunciado dice que
    MySQL debe RECHAZARLO).
10. Comparar BigDecimal con equals o ==  (usa compareTo).
11. Procedimiento no creado en MySQL, o registerOutParameter después de execute.
12. Parte 2: SQL en el consumidor, o copiar las clases del componente.
13. Parte 2: variable con el tipo RepositorioMysql en vez de la INTERFAZ.
14. Parte 2: cambiar el componente y no volver a hacer mvn clean install.
15. Nombre de columna con camelCase en el SQL (plazasLibres) en vez de plazas_libres.

COMPROBACIONES (hazlas en Main):
 - Crear -> buscar -> modificar -> borrar un elemento TEMPORAL.
 - Buscar / modificar / borrar un ID inexistente (empty / false).
 - Datos inválidos -> IllegalArgumentException.
 - Borrar algo con referencias -> SQLException de la FK.
 - Transacción correcta: valores antes/después.
 - Transacción que falla a mitad: los valores NO cambian (rollback).
 - Procedimiento con resultados y con 0.
 - Ejecutar el programa DOS veces seguidas sin que falle (nombres únicos).

ENTREGA: proyectos Maven con pom.xml y src (sin target), el .sql del
procedimiento/tabla y, si lo piden, un README con los comandos mvn.
======================================================================
*/

/*
Adjunto el ZIP del examen de Acceso a Datos junto con los archivos base del proyecto. Resuelve el examen completo siguiendo estrictamente estas reglas sin excepciones:

1. FIDELIDAD AL TEMARIO Y A MI ESTILO:
- Utiliza ÚNICAMENTE las clases, librerías, estructuras, patrones y sintaxis que aparecen en los documentos de este proyecto y en nuestras conversaciones previas.
- Replica exactamente mi estilo de codificación, convenciones de nombres y forma de estructurar las soluciones.
- Prohibido introducir conceptos, atajos, librerías o técnicas más avanzadas que no hayamos trabajado en clase, aunque sean más óptimas o modernas.

2. CERO COMENTARIOS Y CERO TEXTO ADICIONAL:
- No incluyas ningún comentario dentro del código (ni comentarios de línea, ni de bloque, ni Javadoc/documentación).
- No escribas introducciones, explicaciones, notas, advertencias ni despedidas fuera de los bloques de código.
- Manten los propios comentarios de los archivos del examen

3. FORMATO Y ENTREGA COMPLETA EN UN SOLO MENSAJE:
- Genera TODO el código de todos los archivos necesarios en esta única respuesta, completo de principio a fin. Prohibido omitir código, resumir métodos o dejar partes pendientes.
- NO generes archivos descargables ni abras Artifacts. Escribe todo el código directamente en el texto del chat.
- Divide la respuesta únicamente por archivos, usando exactamente este formato para cada uno:
- No generes ningún hilo para esta tarea, se va a resolver en el chat principal
*/

/*

*/