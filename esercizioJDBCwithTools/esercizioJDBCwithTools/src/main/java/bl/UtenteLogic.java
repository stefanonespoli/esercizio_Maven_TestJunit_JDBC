package bl;

import dao.UtenteDAO;
import model.Utente;
import java.util.List;

public class UtenteLogic 
{
    private final UtenteDAO dao;


    // questo diventa l'UNICO costruttore della classe, l'iniezione avviene sempre da fuori
    public UtenteLogic(UtenteDAO dao) 
    {
        this.dao = dao;
    }

    public void addUtente(Utente u) throws Exception 
    {
        if (dao.getByMatricola(u.getMatricola()) != null) 
        {
            throw new Exception("ERRORE: Matricola già presente a sistema");
        }
        dao.insert(u);
    }

    public Utente timbra(int matricola) throws Exception 
    {
        if (dao.getByMatricola(matricola) == null) 
        {
            throw new Exception("ERRORE: Impossibile timbrare, utente non esiste");
        }
        dao.incrementa(matricola);
        return dao.getByMatricola(matricola);
    }

    public void rimuovi(int matricola) throws Exception 
    {
        Utente u = dao.getByMatricola(matricola);
        if (u == null) 
        {
            throw new Exception("ERRORE: Utente non trovato, cancellazione non eseguita");
        }
        dao.delete(matricola);
    }

    public Utente cerca(int matricola) throws Exception 
    {
        Utente u = dao.getByMatricola(matricola);
       
        if (u == null) { 
        	throw new Exception("ERRORE: Utente non trovato.");
        }
        
        return u;
    }

    public List<Utente> listaTutti() throws Exception 
    {
        return dao.getAll();
    }
}