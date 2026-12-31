/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientTCP;

import java.io.*;
import java.net.*;

/**
 *
 * @author salvator69
 */
public class Client {
    private Socket ss;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    
    public Client(String IP,int port){
        try {
            ss = new Socket(IP,port);
            in =  new ObjectInputStream(ss.getInputStream());
            out = new ObjectOutputStream(ss.getOutputStream());
            out.flush();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
