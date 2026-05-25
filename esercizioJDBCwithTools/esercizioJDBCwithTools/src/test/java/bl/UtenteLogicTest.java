package bl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import dao.UtenteDAOTest;

import org.junit.jupiter.api.BeforeEach;
import model.Utente;

public class UtenteLogicTest 
{
    private UtenteLogic logic;

    @BeforeEach
    public void setUp() 
    {
        // istanziamo DAO finto 
        UtenteDAOTest daoFinto = new UtenteDAOTest();

        // lo passiamo alla logica
        logic = new UtenteLogic(daoFinto);
    }

    @Test
    public void testAddUtenteDuplicatoLanciaEccezione() 
    {
        // preparo l'utente con matricola 9999
        Utente utenteDuplicato = new Utente(9999, "Mario", "Rossi", 5);

        //  daoFinto dovrebbe risponde che esiste, e UtenteLogic lancerà l'eccezione
        Exception eccezione = assertThrows(Exception.class, () -> {
            logic.addUtente(utenteDuplicato);
        });

        assertEquals("ERRORE: Matricola già presente a sistema", eccezione.getMessage());
    }

    @Test
    public void testTimbraUtenteInesistenteLanciaEccezione() 
    {

        Exception eccezione = assertThrows(Exception.class, () -> {
            logic.timbra(1111);
        });

        assertEquals("ERRORE: Impossibile timbrare, utente non esiste", eccezione.getMessage());
    }
}