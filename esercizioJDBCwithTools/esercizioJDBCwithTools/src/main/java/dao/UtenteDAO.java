package dao;

import java.sql.*;
import java.util.*;
import model.Utente;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UtenteDAO 
{

    private final static Logger LOG = LogManager.getLogger(UtenteDAO.class);

    private final String url = "jdbc:postgresql://localhost:5432/gestione_utenti";
    private final String user = "postgres";
    private final String pass = "admin";

    private Connection getConnection() throws SQLException 
    {
        return DriverManager.getConnection(url, user, pass);
    }

    public Utente getByMatricola(int m) throws SQLException 
    {
        LOG.debug("Esecuzione query cerca utente da matricola: {}", m);
        String sql = "SELECT * FROM utenti WHERE matricola = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) 
        {
            ps.setInt(1, m);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) 
            {
                LOG.debug("Utente trovato nel database per la matricola: {}", m);
                return new Utente(rs.getInt("matricola"), rs.getString("nome"), rs.getString("cognome"), rs.getInt("timbrature"));
            }
        }
        LOG.debug("Nessun utente trovato per la matricola: {}", m);
        return null;
    }

    public void insert(Utente u) throws SQLException 
    {
        LOG.debug("Inserimento nel database dell'utente matricola: {}", u.getMatricola());
        String sql = "INSERT INTO utenti (matricola, nome, cognome, timbrature) VALUES (?, ?, ?, ?)";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) 
        {
            ps.setInt(1, u.getMatricola());
            ps.setString(2, u.getNome());
            ps.setString(3, u.getCognome());
            ps.setInt(4, 0);
            ps.executeUpdate();
        }
    }

    public void delete(int m) throws SQLException 
    {
        LOG.debug("Eliminazione dal database dell'utente matricola: {}", m);
        String sql = "DELETE FROM utenti WHERE matricola = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) 
        {
            ps.setInt(1, m);
            ps.executeUpdate();
        }
    }

    public void incrementa(int m) throws SQLException 
    {
        LOG.debug("Incremento timbrature  per matricola: {}", m);
        String sql = "UPDATE utenti SET timbrature = timbrature + 1 WHERE matricola = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) 
        {
            ps.setInt(1, m);
            ps.executeUpdate();
        }
    }

    public List<Utente> getAll() throws SQLException 
    {
        LOG.debug("Esecuzione query per recupero lista completa di utenti");
        List<Utente> lista = new ArrayList<>();
        String sql = "SELECT * FROM utenti";
        try (Connection c = getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) 
        {
            while (rs.next()) 
            {
                lista.add(new Utente(rs.getInt("matricola"), rs.getString("nome"), rs.getString("cognome"), rs.getInt("timbrature")));
            }
        }
        LOG.debug("Trovati {} utenti dal database", lista.size());
        return lista;
    }
}