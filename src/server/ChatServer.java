import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

// Aufgabe des Servers (Management-Protokoll, TCP)
// - nimmt TCP_Verbindung von Clients an 
// - verwaltet Benutzer über die UserRegistry
// - startet pro Client einen eigenen ClientHandler-Thread

//! Durch ein Thread pro Client (laut Aufgabenstellung) können mehrere Client gleichzeitig laufen

public class ChatServer {

    private final int port; //TCP Port auf dem der Server auf Verbindungen wartet
    private final UserRegistry registry = new UserRegistry(); //zentrale Benutzerverwaltung (!kommt noch!)

    //Konstruktor
    //@param port Portnummer des Servers (bspw. 5000 oder so)
    public ChatServer(int port) {
        this.port = port;
    }

    //start-Methode des Servers
    //1. ServerPocket auf dem Port öffnen
    //2. endlos auf neue Clients warten
    //3. für jeden Client auch einen ClientHandler erstellen
    //4. ClientHandler in einem neuen Thread starten
    public void starten() {
        System.out.print("[S] Starte den Server auf Port" + port);
         
        //try with ressources: serverpocket wird am ende automatisch auch geschlossen
        try (ServerPocket serverPocket = new ServerPocket(port)) {
            System.out.println("[S] Server bereit. Warte auf Verbindung.");

            //endlosschleife weil server läuft dauerhaft
            
        }
    } 
}
