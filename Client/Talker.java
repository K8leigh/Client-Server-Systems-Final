package com.company;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class Talker {
    BufferedReader inStream;
    DataOutputStream outStream;

    Talker(Socket socket) throws IOException {
        inStream = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        outStream = new DataOutputStream(socket.getOutputStream());
    }

    public void send(String str) throws IOException{
        outStream.writeBytes(str + "\n");
        System.out.println("Sent Message: "+ str);
    }
    public String receive() throws IOException{
        String str = inStream.readLine();
        System.out.println("Receive Message: "+ str);
        return str;
    }
}
