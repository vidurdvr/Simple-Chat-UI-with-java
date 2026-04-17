package chatui;

import java.io.*;
import java.net.*;

public class Server {
    static DataOutputStream dout;
    static ChatWindow chatWindow;

    public static void main(String[] args) {
        chatWindow = new ChatWindow("Server", "SANYOG", 200, message -> {
            try {
                if (dout != null) {
                    dout.writeUTF(message);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        try {
            ServerSocket skt = new ServerSocket(6001);
            while (true) {
                Socket s = skt.accept();
                DataInputStream din = new DataInputStream(s.getInputStream());
                dout = new DataOutputStream(s.getOutputStream());
                while (true) {
                    String msg = din.readUTF();
                    chatWindow.addMessage(msg, false);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}