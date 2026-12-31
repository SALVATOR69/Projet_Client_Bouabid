package couchetcp;

import java.io.*;
import java.net.Socket;


public class Client {

    private Socket ss;
    private PrintWriter out;
    private ObjectInputStream in;

    public Client(String IP, int port) throws IOException {
        ss = new Socket(IP, port);
        out = new PrintWriter(ss.getOutputStream(), true);
        in = new ObjectInputStream(ss.getInputStream());
    }

    public Object send(String cmd) throws IOException, ClassNotFoundException {
        out.println(cmd);
        return in.readObject();
    }
}
