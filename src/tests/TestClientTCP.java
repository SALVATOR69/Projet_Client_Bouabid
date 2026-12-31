package tests;

import couchetcp.Client;
import java.io.IOException;

public class TestClientTCP {

    public static void main(String[] args) {
        try {
            Client cl = new Client("localhost", 5000);
            System.out.println(cl.send("List|"));
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur client : " + e.getMessage());
        }
    }
}
