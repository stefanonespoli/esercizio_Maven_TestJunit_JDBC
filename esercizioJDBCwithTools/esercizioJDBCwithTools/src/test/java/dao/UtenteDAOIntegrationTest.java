package dao;

import config.DBConfigurer;
import model.Utente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.List;

public class UtenteDAOIntegrationTest {

    private UtenteDAO dao;
    private final int matricolaTest = 88888;
    private Utente utenteDiProva;

    @BeforeEach
    public void setUp() throws SQLException {

        DBConfigurer dbTestConfig = new DBConfigurer();  
        dao = new UtenteDAO(dbTestConfig);

        // preparo i dati di prova per i test
        utenteDiProva = new Utente(matricolaTest, "Francesco", "Esposito", 0);

        // pulizia prima di ogni test
        dao.delete(matricolaTest);
    }

    @AfterEach
    public void tearDown() throws SQLException {
        
        dao.delete(matricolaTest);
    }

    @Test
    public void testInserimentoECompatibilitaDatabase() throws SQLException {
        // inseriamo l'utente nel database di test
        dao.insert(utenteDiProva);

        // verifica: lo riprendiamo dal DB 
        Utente utenteLetto = dao.getByMatricola(matricolaTest);

        assertNotNull(utenteLetto, "L'utente dovrebbe essere presente nel DB di test");
        assertEquals("Francesco", utenteLetto.getNome(), "il nome nel DB non corrisponde");
        assertEquals("Esposito", utenteLetto.getCognome(), "il cognome nel DB non corrisponde");
        assertEquals(0, utenteLetto.getTimbrature(), "le timbrature iniziali dovrebbero essere 0");
    }

    @Test
    public void testGetByMatricolaNonTrovato() throws SQLException {
        // cerco una matricola che so per certo non esistere nel DB di test
        Utente utenteLetto = dao.getByMatricola(99999);
        
        assertNull(utenteLetto, "Dovrebbe ritornare null se l'utente non esiste");
    }

    @Test
    public void testIncrementaTimbrature() throws SQLException {
        
    	dao.insert(utenteDiProva);
        
        dao.incrementa(matricolaTest);
        
        Utente utenteLetto = dao.getByMatricola(matricolaTest);
        assertEquals(1, utenteLetto.getTimbrature(), "Le timbrature dovevano essere incrementate a 1");
    }

    @Test
    public void testGetAllVisualizzaUtenti() throws SQLException {
        dao.insert(utenteDiProva);
        
        List<Utente> lista = dao.getAll();
        
        assertFalse(lista.isEmpty(), "La lista non dovrebbe essere vuota dopo l'inserimento");
    }
}