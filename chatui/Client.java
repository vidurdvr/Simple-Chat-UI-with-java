package chatui;

import java.io.*;
import java.net.*;

public class Client {
    static DataOutputStream dout;
    static ChatWindow chatWindow;

    public static void main(String[] args) {
        chatWindow = new ChatWindow("Client", "UNKNOWN", 800, message -> {
            try {
                if (dout != null) {
                    dout.writeUTF(message);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        try {
            Socket s = new Socket("127.0.0.1", 6001);
            DataInputStream din = new DataInputStream(s.getInputStream());
            dout = new DataOutputStream(s.getOutputStream());
            while (true) {
                String msg = din.readUTF();
                chatWindow.addMessage(msg, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}