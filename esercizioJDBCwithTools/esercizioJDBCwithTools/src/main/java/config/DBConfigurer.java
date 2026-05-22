package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfigurer 
{
    private String url;
    private String user;
    private String pass;

//costruttoe originale
    public DBConfigurer() 
    {
        this.url = "jdbc:postgresql://localhost:5432/gestione_utenti";
        this.user = "postgres";
        this.pass = "admin"; 
    }

//costruttore nel caso si faranno test al database di test
    public DBConfigurer(String urlDatabaseTest) 
    {
        this.url = urlDatabaseTest;
        this.user = "postgres";
        this.pass = "admin";
    }

    public Connection getConnection() throws SQLException 
    {
        return DriverManager.getConnection(url, user, pass);
    }
}