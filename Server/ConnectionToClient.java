package com.company;

import java.io.IOException;
import java.net.Socket;
import java.util.Vector;

public class ConnectionToClient implements Runnable{

    Socket normalSocket;
    Talker talker;
    Thread thread;
    Vector<ConnectionToClient> listOfCTC;
    String str;
    ChatBoxServer server;

    boolean keepRunning;

    ConnectionToClient(Socket normalSocket, ChatBoxServer server) throws IOException {
        this.normalSocket = normalSocket;
        this.listOfCTC = listOfCTC;
        talker = new Talker(normalSocket);
        thread = new Thread(this);
        this.server = server;
        System.out.println("Starting Thread in CTC");
        thread.start();

    }

    public void run(){
        keepRunning = false;
        try {
            //COMMAND
            str = talker.receive();
            if(str.equals("LOGIN_EXISTING_USER")){
                String username = talker.receive();
                String password = talker.receive();
                if(server.isInList(username)){
                    for(int i=0; i<server.userList.size(); i++){
                        System.out.println(server.userList.get(username).password.equals(password));
                        if(server.userList.get(username).password.equals(password)){
                            talker.send("USER_LOGIN_APPROVED");
                        }
                        else{
                            talker.send("USER_LOGIN_REJECTED");
                        }
                    }
                }
                else{
                    talker.send("USER_LOGIN_REJECTED");
                }
            }
            else if(str.equals("CREATE_NEW_USER")){
                String username = talker.receive();
                String password = talker.receive();
                if(server.isInList(username)){
                    talker.send("USER_ALREADY_EXISTS");
                }
                else{
                    talker.send("NEW_USER_APPROVED");
                    server.addNewUser(username,password,this);
                    keepRunning = true;
                }
            }
            //USERNAME
            //PASSWORD
            //CHECK IF IN SERVER LIST BY CALLING isInList
                //PASSING USERNAME
            //IF NOT IN LIST CREATE USER BY CALLING createUser
                //PASSING USERNAME, PASSWORD, THIS (CTC)
            //SEND CLIENT WELCOME BACK MESSAGE

        }catch (IOException e){
            e.printStackTrace();
        }
    }



}
