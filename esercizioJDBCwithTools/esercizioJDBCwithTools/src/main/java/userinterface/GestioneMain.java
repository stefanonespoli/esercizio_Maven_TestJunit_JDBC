package userinterface;

import java.io.*;
import bl.UtenteController;
import model.Utente;
import java.util.List;

public class GestioneMain 
{
    public static void main(String[] args) 
    {
        
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        UtenteController controller = new UtenteController();
        String testo = null;
        String inputPrint = null;
        
        String nomeUtente = null;
        String cognomeUtente = null;
        int matricolaInput = 0;
        Utente utenteTemp = null;
        List<Utente> listaUtenti = null;

        System.out.println("PROGRAMMA AVVIATO. Comandi: ADD, DELETE, TIMBRA, PRINT, STOP");
        
        try 
        {
            System.out.print("Comando: ");
            while ((testo = in.readLine()) != null) 
            {
                if (testo.equalsIgnoreCase("STOP")) 
                {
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
                            
                            controller.addUtente(new Utente(matricolaInput, nomeUtente, cognomeUtente, 0));
                            System.out.println("Utente inserito correttamente");
                            break;

                        case "TIMBRA":
                            System.out.print("MATRICOLA: ");
                            matricolaInput = Integer.parseInt(in.readLine());
                            
                            utenteTemp = controller.timbra(matricolaInput);
                            System.out.println("Totale Timbrature <" + matricolaInput + "> " + utenteTemp.getTimbrature());
                            break;

                        case "DELETE":
                            System.out.print("Matricola da eliminare: ");
                            matricolaInput = Integer.parseInt(in.readLine());
                            
                            controller.rimuovi(matricolaInput);
                            System.out.println("Utente eliminato");
                            break;

                        case "PRINT":
                            System.out.print("Matricola (ALL per tutti): ");
                            inputPrint = in.readLine();
                            
                            if (inputPrint.equalsIgnoreCase("ALL")) 
                            {
                                listaUtenti = controller.listaTutti();
                                for (Utente u : listaUtenti) 
                                {
                                    System.out.println(u);
                                }
                            } 
                            else 
                            {
                                matricolaInput = Integer.parseInt(inputPrint);
                                utenteTemp = controller.cerca(matricolaInput);
                                System.out.println(utenteTemp);
                            }
                            break;

                        default:
                            System.out.println("Comando non valido");
                    }
                } 
                catch (Exception e) 
                {
                    // stampa il messaggio di errore che arriva dal business logic Layer
                    System.out.println(e.getMessage());
                }
                
                System.out.println("Inserire nuovo comando : ADD, DELETE, TIMBRA, PRINT, STOP");
                System.out.print("Scelta: ");
            }
        } 
        catch (IOException e) 
        {
            e.printStackTrace(); 
        }
    }
}