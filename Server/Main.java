package com.company;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Enumeration;
import java.util.Hashtable;
public class Main {

    public static void main(String[] args) {
        System.out.println("Starting Server");
        try {
            new ChatBoxServer();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Server Loaded");
    }
}

class ChatBoxServer {
    ServerSocket serverSocket;
    Socket normalSocket;
    UserList userList;


    boolean keepRunning;

    ChatBoxServer() throws IOException {
        serverSocket = new ServerSocket(777);
        userList = new UserList();

        keepRunning = true;
        while(keepRunning){
            System.out.println("Waiting to Accept New Clients");
            normalSocket = serverSocket.accept();
            System.out.println("Accepted New Client");
            ConnectionToClient tempCtc = new ConnectionToClient(normalSocket, this);
        }
    }

    public boolean isInList(String key){
        return (userList.containsKey(key));
    }

    public void addNewUser(String username, String password, ConnectionToClient ctc){
        User tmpUser = new User(username,password,ctc);
        userList.put(username, tmpUser);
    }
}

class UserList extends Hashtable<String,User>{
    public UserList(){
    }
    public UserList(String fileName) throws IOException{
        DataInputStream dis;
        User tmpUser;
        dis = new DataInputStream(new FileInputStream(fileName));
        int numUsers = dis.readInt();
        for(int i=0; i<numUsers; i++){
            tmpUser = new User(dis);
            put(tmpUser.username, tmpUser);
        }
    }
    public void store(String filename) throws IOException{
        Enumeration<User> userEnumeration;
        DataOutputStream dos;

        dos = new DataOutputStream(new FileOutputStream(filename));
        dos.write(size());
        userEnumeration = elements();
        while(userEnumeration.hasMoreElements()){
            userEnumeration.nextElement().store(dos);
        }
    }
}
