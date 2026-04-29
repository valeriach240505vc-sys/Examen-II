/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.*;
import conexion.ConexionDB;

public class SalarioDAO {

    
    public ResultSet obtenerSalarios(int idEmpleado, int anio) {

        ResultSet rs = null;

        String sql = "SELECT anio, mes, salario_bruto FROM Salarios " +
                     "WHERE id_empleado = ? AND " +
                     "((anio = ?-1 AND mes = 12) OR (anio = ? AND mes BETWEEN 1 AND 11))";

        try {
            ConexionDB db = new ConexionDB();
            Connection con = db.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idEmpleado);
            ps.setInt(2, anio);
            ps.setInt(3, anio);

            rs = ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    
    public double calcularAguinaldo(int idEmpleado, int anio) {

        double aguinaldo = 0;

        String sql = "SELECT AVG(salario_bruto) AS aguinaldo " +
                     "FROM Salarios " +
                     "WHERE id_empleado = ? AND " +
                     "((anio = ?-1 AND mes = 12) OR (anio = ? AND mes BETWEEN 1 AND 11))";

        try {

            ConexionDB db = new ConexionDB();
            Connection con = db.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idEmpleado);
            ps.setInt(2, anio);
            ps.setInt(3, anio);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                aguinaldo = rs.getDouble("aguinaldo");
            }

            
            aguinaldo = Math.round(aguinaldo * 100.0) / 100.0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return aguinaldo;
    }
}