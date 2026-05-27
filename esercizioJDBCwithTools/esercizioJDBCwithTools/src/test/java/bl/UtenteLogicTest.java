package bl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import dao.UtenteDAO;
import model.Utente;

public class UtenteLogicTest 
{
    private UtenteLogic logic;
    private UtenteDAO daoMockato; //  DAO finto creato da  mockito

    @BeforeEach
    public void setUp() 
    {

        daoMockato = mock(UtenteDAO.class);
        logic = new UtenteLogic(daoMockato);
    }

    @Test
    public void testAddUtenteDuplicatoLanciaEccezione() throws Exception 
    {
        Utente utenteDuplicato = new Utente(9999, "Mario", "Rossi", 5);

        when(daoMockato.getByMatricola(9999)).thenReturn(utenteDuplicato);

        // UtenteLogic vedrà che esiste e lancerà l'eccezione
        Exception eccezione = assertThrows(Exception.class, () -> {
            logic.addUtente(utenteDuplicato);
        });

        assertEquals("ERRORE: Matricola già presente a sistema", eccezione.getMessage());
    }

    @Test
    public void testTimbraUtenteInesistenteLanciaEccezione() throws Exception 
    {

        when(daoMockato.getByMatricola(1111)).thenReturn(null);

        Exception eccezione = assertThrows(Exception.class, () -> {
            logic.timbra(1111);
        });

        assertEquals("ERRORE: Impossibile timbrare, utente non esiste", eccezione.getMessage());
    }
}