package dao;

import config.DBConfigurer;
import model.Utente;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.sql.SQLException;

public class UtenteDAOIntegrationTest {

    @Test
    public void testInserimentoECompatibilitaDatabase() throws SQLException {
        // inizializziamo il configurer dicendogli di andare sul DB di test
        //DBConfigurer dbTestConfig = new DBConfigurer("jdbc:postgresql://localhost:5432/gestione_utenti_test");
        DBConfigurer dbTestConfig = new DBConfigurer();  //dovrà capirlo da solo con aiuto file di properties
        
        UtenteDAO dao = new UtenteDAO(dbTestConfig);

        // preparo i dati
        int matricolaTest = 88888;
        Utente utenteDiProva = new Utente(matricolaTest, "Francesco", "Esposito", 0);

        // per sicurezza, pulire magari da test lasciati precedentemente
        dao.delete(matricolaTest);

        try {
            // inseriamo l'utente nel database reale di test
            dao.insert(utenteDiProva);

            // verifica :Lo riprendiamo dal DB per verificare che la query  funzioni

            Utente utenteLetto = dao.getByMatricola(matricolaTest);

            assertNotNull(utenteLetto, "L'utente dovrebbe essere presente nel DB di test");
            assertEquals("Francesco", utenteLetto.getNome(), "il nome nel DB non corrisponde");
            assertEquals("Esposito", utenteLetto.getCognome(), "il cognome nel DB non corrisponde");
            assertEquals(0, utenteLetto.getTimbrature(), "le timbrature iniziali dovrebbero essere 0");

        } finally {

            dao.delete(matricolaTest);
        }
    }
}