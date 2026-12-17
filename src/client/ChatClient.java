package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.Socket;

public class ChatClient {

    private Socket tcpSocket;
    private DatagramSocket udpSocket;
    private BufferedReader in;
    private PrintWriter out;

    public void connect(String host, int port) throws IOException{
        tcpSocket = new Socket(host,port); 
        in = new BufferedReader(new InputStreamReader(tcpSocket.getInputStream(), "UTF-8"));
        out = new PrintWriter(tcpSocket.getOut)

        
    }

}
