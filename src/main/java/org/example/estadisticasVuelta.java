package org.example;
import java.sql.*;

public class estadisticasVuelta {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USUARIO = "RIBERA";
    private static final String CONTRASENA = "ribera";

    public static void main(String[] args) {
        try (Connection conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA)) {

            System.out.println("****TOP 10 ");
            String sqlGeneral = "SELECT ciclista.nombre, equipo.nombre, SUM(participacion.puntos) AS puntos_totales " +
                    "FROM ciclista " +
                    "JOIN equipo ON ciclista.id_equipo = equipo.id_equipo " +
                    "JOIN participacion ON ciclista.id_ciclista = participacion.id_ciclista " +
                    "GROUP BY ciclista.nombre, equipo.nombre " +
                    "ORDER BY puntos_totales DESC";

            try (Statement st = conexion.createStatement(); ResultSet rs = st.executeQuery(sqlGeneral)) {
                int count = 0;
                while (rs.next() && count < 10) {
                    System.out.println(rs.getString(1) + " - " + rs.getString(2) + " - " + rs.getInt(3) + " pts");
                    count++;
                }
            }

            System.out.println("****CLASIFICACIÓN POR EQUIPOS ");
            String sqlEquipos = "SELECT equipo.nombre, equipo.pais, SUM(participacion.puntos) AS puntos_equipo " +
                    "FROM equipo " +
                    "JOIN ciclista ON equipo.id_equipo = ciclista.id_equipo " +
                    "JOIN participacion ON ciclista.id_ciclista = participacion.id_ciclista " +
                    "GROUP BY equipo.nombre, equipo.pais " +
                    "ORDER BY puntos_equipo DESC";

            try (Statement st = conexion.createStatement(); ResultSet rs = st.executeQuery(sqlEquipos)) {
                while (rs.next()) {
                    System.out.println(rs.getString(1) + " (" + rs.getString(2) + ") - " + rs.getInt(3) + " pts");
                }
            }

            System.out.println("****RANKING ETAPAS LARGAS");
            String sqlEtapas = "SELECT numero, origen, destino, distancia_km, fecha " +
                    "FROM etapa " +
                    "ORDER BY distancia_km DESC";

            try (Statement st = conexion.createStatement(); ResultSet rs = st.executeQuery(sqlEtapas)) {
                int count = 0;
                while (rs.next() && count < 3) {
                    System.out.println(rs.getInt(1) + " - " + rs.getString(2) + " a " + rs.getString(3) + " (" + rs.getDouble(4) + " km)");
                    count++;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
