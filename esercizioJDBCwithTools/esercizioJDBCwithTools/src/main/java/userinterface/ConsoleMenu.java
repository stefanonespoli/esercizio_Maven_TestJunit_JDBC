package userinterface;

import java.io.*;
import bl.UtenteLogic;
import model.Utente;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ConsoleMenu
{
    // DICHIARAZIONE LOGGER PER LA INTERFACCIA UTENTE
    private final static Logger LOG = LogManager.getLogger(ConsoleMenu.class);
    private final UtenteLogic logic;

    public ConsoleMenu(UtenteLogic logic) 
    {
        this.logic = logic;
    }

    public void start() 
    {
        String testo = null;
        String inputPrint = null;
        
        String nomeUtente = null;
        String cognomeUtente = null;
        int matricolaInput = 0;
        Utente utenteTemp = null;
        List<Utente> listaUtenti = null;

        LOG.info("APPLICAZIONE AVVIATA - In attesa di comandi");
        System.out.println("PROGRAMMA AVVIATO. Comandi: ADD, DELETE, TIMBRA, PRINT, STOP");
        
        try (BufferedReader in = new BufferedReader(new InputStreamReader(System.in))) 
        {
            System.out.print("Comando: ");
            while ((testo = in.readLine()) != null) 
            {
                if (testo.equalsIgnoreCase("STOP")) 
                {
                    LOG.info("Ricevuto comando di STOP. Chiusura in corso...");
                    break;
                }

                try 
                {
                    switch (testo.toUpperCase()) 
                    {
                        case "ADD":
                            System.out.println("Inserimento nuovo utente");
                            System.out.print("NOME: "); 
                            nomeUtente = in.readLine();
                            
                            System.out.print("COGNOME: ");
                            cognomeUtente = in.readLine();
                            
                            System.out.print("MATRICOLA: "); 
                            matricolaInput = Integer.parseInt(in.readLine());
                            
                            logic.addUtente(new Utente(matricolaInput, nomeUtente, cognomeUtente, 0));
                            System.out.println("Utente inserito correttamente");
                            break;

                        case "TIMBRA":
                            System.out.print("MATRICOLA: ");
                            matricolaInput = Integer.parseInt(in.readLine());
                            
                            utenteTemp = logic.timbra(matricolaInput);
                            System.out.println("Totale Timbrature <" + matricolaInput + "> " + utenteTemp.getTimbrature());
                            break;

                        case "DELETE":
                            System.out.print("Matricola da eliminare: ");
                            matricolaInput = Integer.parseInt(in.readLine());
                            
                            logic.rimuovi(matricolaInput);
                            System.out.println("Utente eliminato");
                            break;

                        case "PRINT":
                            System.out.print("Matricola (ALL per tutti): ");
                            inputPrint = in.readLine();
                            
                            if (inputPrint.equalsIgnoreCase("ALL")) 
                            {
                                listaUtenti = logic.listaTutti();
                                for (Utente u : listaUtenti) 
                                {
                                    System.out.println(u);
                                }
                            } 
                            else 
                            {
                                matricolaInput = Integer.parseInt(inputPrint);
                                utenteTemp = logic.cerca(matricolaInput);
                                System.out.println(utenteTemp);
                            }
                            break;

                        default:
                            System.out.println("Comando non valido");
                    }
                } 
                catch (NumberFormatException e) 
                {
                    LOG.error("Input numerico non valido inserito dall'utente per il comando: {}", testo, e);
                    System.out.println("MESSAGGIO PER L'UTENTE: Hai inserito caratteri non validi.");
                }
                catch (Exception e) 
                {
                    LOG.error("Errore di business logic durante l'esecuzione del comando: {}", testo, e);
                    System.out.println("MESSAGGIO PER L'UTENTE: Si è verificato un problema durante l'operazione: " + e.getMessage());
                }
                
                System.out.println("Inserire nuovo comando : ADD, DELETE, TIMBRA, PRINT, STOP");
                System.out.print("Scelta: ");
            }
        } 
        catch (IOException e) 
        {
            LOG.error("Errore critico di I/O nel menu a console", e);
        }
    }
}