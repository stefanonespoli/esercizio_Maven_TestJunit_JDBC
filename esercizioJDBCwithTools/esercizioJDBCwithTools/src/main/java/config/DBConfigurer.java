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

    // Il costruttore vuoto che usa il tuo Main. Adesso carica tutto dal file properties!
    public DBConfigurer() {
        Properties props = new Properties();
        
        // Carica il file dal classpath (pesca in automatico da main o da test a seconda di chi lo lancia)
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new RuntimeException("Impossibile trovare il file db.properties!");
            }
            // Carica le proprietà nel formato non-xml richiesto
            props.load(input);
            
            this.url = props.getProperty("db.url");
            this.user = props.getProperty("db.user");
            this.pass = props.getProperty("db.pass");
            
        } catch (IOException ex) {
            throw new RuntimeException("Errore durante la lettura della configurazione del database", ex);
        }
    }

    // Teniamo questo costruttore vecchio SOLO per non rompere il tuo test di integrazione scritto prima
    public DBConfigurer(String urlDatabaseTest) {
        this(); // Chiama prima il caricamento standard per user e pass
        this.url = urlDatabaseTest; // Sovrascrive solo l'URL se richiesto esplicitamente
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}