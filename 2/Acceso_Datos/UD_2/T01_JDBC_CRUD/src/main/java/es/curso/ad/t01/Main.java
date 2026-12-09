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

            try {
                int id = jugadorDao.insertarJugador("Marcos", 23, 3);
                System.out.println("a) Creado con ID " + id);
            } catch (SQLException e) {
                System.out.println("a) Error " + e.getErrorCode() + ": " + e.getMessage());
            }

            try {
                jugadorDao.insertarJugador("Repetido", 10, 1);
                System.out.println("b) MAL: debería haber fallado");
            } catch (SQLException e) {
                System.out.println("b) Error " + e.getErrorCode() + ": " + e.getMessage());
            }

            try {
                jugadorDao.insertarJugador("Sin club", 5, 99999);
                System.out.println("c) MAL: debería haber fallado");
            } catch (SQLException e) {
                System.out.println("c) Error " + e.getErrorCode() + ": " + e.getMessage());
            }

                    // ---------- EJERCICIO 3 ----------
        System.out.println("EJERCICIO 3: resumenPorClub");
        try {
            for (ResumenClub r : clubDao.resumenPorClub()) {
                System.out.println("  " + r.nombre() + ": " + r.totalJugadores() + " jugadores");
            }
        } catch (SQLException e) {
            System.out.println("Error " + e.getErrorCode() + ": " + e.getMessage());
        }

                // ---------- EJERCICIO 4 ----------
        System.out.println("EJERCICIO 4: borrarClub");
        try {
            System.out.println("a) ID inexistente: " + clubDao.borrarClub(99999));
            System.out.println("b) Club 1, con jugadores: " + clubDao.borrarClub(1));
            int idVacio = clubDao.insertar("Club vacio R01", "Jaén", BigDecimal.ZERO);
            System.out.println("c) Club nuevo vacío (ID " + idVacio + "): " + clubDao.borrarClub(idVacio));
        } catch (SQLException e) {
            System.out.println("Error " + e.getErrorCode() + ": " + e.getMessage());
        }

                // ---------- EJERCICIO 5 ----------
        System.out.println("EJERCICIO 5: aumentarPresupuesto");
        try {
            System.out.println("a) Club inexistente: " + clubDao.aumentarPresupuesto(99999, new BigDecimal("10.00")));

            int idPrueba = clubDao.insertar("Club prueba R01", "Jaén", BigDecimal.ZERO);
            System.out.println("b) Sumar 0.25: " + clubDao.aumentarPresupuesto(idPrueba, new BigDecimal("0.25")));
            System.out.println("   Presupuesto ahora: " + clubDao.buscar(idPrueba).orElseThrow().presupuesto());
            clubDao.borrarClub(idPrueba);

            clubDao.aumentarPresupuesto(1, new BigDecimal("-5"));
            System.out.println("c) MAL: debería haber fallado");
        } catch (IllegalArgumentException e) {
            System.out.println("c) Cantidad negativa: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error " + e.getErrorCode() + ": " + e.getMessage());
        }
    }
}
