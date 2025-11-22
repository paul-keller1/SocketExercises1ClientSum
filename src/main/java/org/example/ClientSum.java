package org.example;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientSum {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 4000);
             ObjectOutputStream os = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream is = new ObjectInputStream(socket.getInputStream());
        ){

            os.flush();

            Integers ints = new Integers(4, 6);
            os.writeObject(ints);
            os.flush();
            Integers intsSum  = (Integers) is.readObject();
            System.out.println(intsSum.getSum());



        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}