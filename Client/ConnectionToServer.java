package com.company;

import javax.swing.*;
import java.io.IOException;
import java.net.Socket;

public class ConnectionToServer implements Runnable{

    Talker talker;
    Thread thread;
    Boolean keepRunning;
    String str;

    ConnectionToServer(Socket normalSocket){
        try{
            talker = new Talker(normalSocket);
        }catch(IOException e){
            e.printStackTrace();
        }
        thread = new Thread(this);
        thread.start();
    }

    public void run(){
        keepRunning = true;
        while(keepRunning) {
            try {
                str = talker.receive();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if(str.equals("NEW_USER_APPROVED")){
                System.out.println("login");
            }
            else if(str.equals("USER_ALREADY_EXISTS")){
                System.out.println("do not login");
            }
            else if(str.equals("USER_LOGIN_APPROVED")){

            }
            else if(str.equals("USER_LOGIN_REJECTED")){

            }
        }
    }

    public void send(String str) throws IOException{
        talker.send(str);
    }
    public String receive()throws IOException{
        return talker.receive();
    }
}
