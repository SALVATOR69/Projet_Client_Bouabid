package couchetcp;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PrintWriter;
import java.net.Socket;

/**
 *
 * @author salvator69
 */
public class Client {

    private Socket ss;
    private PrintWriter out;
    private ObjectInputStream in;

    public Client(String IP, int port) throws IOException {
        ss = new Socket(IP, port);
        out = new PrintWriter(ss.getOutputStream(), true); // autoFlush
        in = new ObjectInputStream(ss.getInputStream());
    }

    public Object send(String cmd) throws IOException, ClassNotFoundException {
        out.println(cmd);
        return in.readObject();
    }
}
