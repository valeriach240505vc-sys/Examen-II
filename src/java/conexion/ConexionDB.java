package conexion;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {

    public Connection getConnection(){

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/TicoSoftRH",
                "root",
                "Admin$1234"
            );

            return conn;
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
}