package userinterface;

import config.DBConfigurer;
import bl.UtenteLogic;

public class GestioneMain 
{
    public static void main(String[] args) 
    {
        // Inizializzo il configuratore del database
        DBConfigurer dbConfigurer = new DBConfigurer();
        
        // creo la utente business logic passandogli il db configurer
        UtenteLogic logic = new UtenteLogic(dbConfigurer);
        
        // creo l'interfaccia utente passandogli la business logic
        ConsoleMenu ui = new ConsoleMenu(logic);
        
        // avvio l'applicazione
        ui.start();
    }
}