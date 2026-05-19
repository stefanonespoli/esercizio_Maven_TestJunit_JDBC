package model;

public class Utente 
{
    private int matricola;
    private String nome;
    private String cognome;
    private int timbrature;

    public Utente(int matricola, String nome, String cognome, int timbrature) 
    {
        this.matricola = matricola;
        this.nome = nome;
        this.cognome = cognome;
        this.timbrature = timbrature;
    }


    public int getMatricola() { 
    	return matricola;
    	
    }
    public String getNome() { 
    	return nome; 
    	
    }
    public String getCognome() { 
    	return cognome; 
    	
    }
    public int getTimbrature() { 
    	return timbrature; 
    	
    }

    @Override
    public String toString() 
    {
        return "MATRICOLA: " + matricola + " | NOME: " + nome + " | COGNOME: " + cognome + " | TIMBRATURE: " + timbrature;
    }
}