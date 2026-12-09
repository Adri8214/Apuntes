package es.curso.ad.t01;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JugadorDao {
    public int insertarJugador(String nombre, int dorsal, int clubId) throws SQLException {
        String sql = "Insert into jugador (nombre, dorsal, club_id) values (?,?,?)";
        try (Connection conexion = Conexion.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            sentencia.setString(1, nombre);
            sentencia.setInt(2, dorsal);
            sentencia.setInt(3, clubId);

            sentencia.executeUpdate();

            try (ResultSet filas = sentencia.getGeneratedKeys()) {
    
                if (filas.next()) {
                    return filas.getInt(1);
                }
            }
            throw new SQLException("No se ha generado ningún id");
        }
    }
}
