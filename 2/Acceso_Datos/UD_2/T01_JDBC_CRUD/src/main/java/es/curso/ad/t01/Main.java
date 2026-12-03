package es.curso.ad.t01;

import java.math.BigDecimal;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        ClubDao clubDao = new ClubDao();


        try {
            // ---------- EJERCICIO 1 ----------
            System.out.println("EJERCICIO 1: listarPorCiudad");

            System.out.println("Clubes de Granada:");
            for (Club club : clubDao.listarPorCiudad("Granada")) {
                System.out.println("  " + club);
            }

            System.out.println("Clubes de Narnia: " + clubDao.listarPorCiudad("Narnia"));
            System.out.println("Clubes de L'Escala: " + clubDao.listarPorCiudad("L'Escala"));

        } catch (SQLException e) {
            System.err.println("Error de base de datos: " + e.getMessage());
        }

                    // ---------- EJERCICIO 2 ----------
            System.out.println("EJERCICIO 2: insertarJugador");
            JugadorDao jugadorDao = new JugadorDao();

            // a) alta correcta
            try {
                int id = jugadorDao.insertarJugador("Marcos", 23, 3);
                System.out.println("a) Creado con ID " + id);
            } catch (SQLException e) {
                System.out.println("a) Error " + e.getErrorCode() + ": " + e.getMessage());
            }

            // b) dorsal repetido: el 10 del club 1 ya es de Lucía
            try {
                jugadorDao.insertarJugador("Repetido", 10, 1);
                System.out.println("b) MAL: debería haber fallado");
            } catch (SQLException e) {
                System.out.println("b) Error " + e.getErrorCode() + ": " + e.getMessage());
            }

            // c) club inexistente
            try {
                jugadorDao.insertarJugador("Sin club", 5, 99999);
                System.out.println("c) MAL: debería haber fallado");
            } catch (SQLException e) {
                System.out.println("c) Error " + e.getErrorCode() + ": " + e.getMessage());
            }
    }
}
