package userinterface;

import config.DBConfigurer;
import dao.UtenteDAO; 
import bl.UtenteLogic;

public class GestioneMain 
{
    public static void main(String[] args) 
    {
        // inizializzo il configuratore del database
        DBConfigurer dbConfigurer = new DBConfigurer();
        
        UtenteDAO dao = new UtenteDAO(dbConfigurer);
        
        UtenteLogic logic = new UtenteLogic(dao);
        
        // creo l'interfaccia utente passandogli la business logic
        ConsoleMenu ui = new ConsoleMenu(logic);
        
        // avvio l'applicazione
        ui.start();
    }
}