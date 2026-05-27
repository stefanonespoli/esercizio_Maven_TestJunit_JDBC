package config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConfigurer {
    private String url;
    private String user;
    private String pass;

    // costruttore vuoto che carica tutto dal file properties
    public DBConfigurer() {
        Properties props = new Properties();
        
        // Carica il file dal classpath (pesca in automatico da main o da test a seconda di chi lo lancia)
        // prima era //try (InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties")) {
        try (InputStream input = getClass().getResourceAsStream("/db.properties")) {
            if (input == null) {
                throw new RuntimeException("Impossibile trovare il file db.properties!");
            }

            props.load(input);
            
            this.url = props.getProperty("db.url");
            this.user = props.getProperty("db.user");
            this.pass = props.getProperty("db.pass");
            
        } catch (IOException ex) {
            throw new RuntimeException("Errore durante la lettura della configurazione del database", ex);
        }
    }

    // costruttore per test col DB
    public DBConfigurer(String urlDatabaseTest) {
        this(); // chiama prima il caricamento standard per user e pass
        this.url = urlDatabaseTest; // urldatabse per quello di test
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}