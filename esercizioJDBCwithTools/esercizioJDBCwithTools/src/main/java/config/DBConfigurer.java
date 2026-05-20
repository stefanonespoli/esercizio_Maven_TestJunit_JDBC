package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfigurer 
{
    private final String url = "jdbc:postgresql://localhost:5432/gestione_utenti";
    private final String user = "postgres";
    private final String pass = "admin";

    public Connection getConnection() throws SQLException 
    {
        return DriverManager.getConnection(url, user, pass);
    }
}