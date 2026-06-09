package com.on.agendapractica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String url = "jdbc:mysql://localhost:3306/agenda";
    private static final String us = "root";
    private static final String ps = "";
    
    public static Connection conexionRealizada() throws SQLException{
        return DriverManager.getConnection(url, us, ps);
    }
}
