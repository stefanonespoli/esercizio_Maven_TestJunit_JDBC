package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UtenteTest 
{
    @Test
    public void testCreazioneEGetters() 
    {
        // Prepariamo un utente di test
        Utente u = new Utente(1234, "TestNome", "TestCognome", 0);
        
        // Verifichiamo che i getter restituiscano i valori corretti
        assertEquals(1234, u.getMatricola());
        assertEquals("TestNome", u.getNome());
        assertEquals("TestCognome", u.getCognome());
        assertEquals(0, u.getTimbrature());
    }

    @Test
    public void testToStringFormattato() 
    {
        Utente u = new Utente(5555, "Leo", "Verdi", 2);
        String atteso = "MATRICOLA: 5555 | NOME: Leo | COGNOME: Verdi | TIMBRATURE: 2";
        
        assertEquals(atteso, u.toString(), "Il metodo toString non è formattato come ci si aspetta");
    }
}