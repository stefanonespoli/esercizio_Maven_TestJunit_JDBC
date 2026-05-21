package dao;

import java.sql.SQLException;
import model.Utente;


public class UtenteDAOTest extends UtenteDAO {

    public UtenteDAOTest() {
        // non abbiamo un vero DBConfigurer , è per test
        super(null); 
    }


    @Override
    public Utente getByMatricola(int m) throws SQLException {
        if (m == 9999) {
            // se zsi cerca il 9999, facciamo finta che esista già nel DB
            return new Utente(9999, "Mario", "Rossi", 5);
        }
        // per qualsiasi altra matricola, diciamo che il database è vuoto
        return null; 
    }
}