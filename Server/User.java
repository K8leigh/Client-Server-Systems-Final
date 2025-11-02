package com.company;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;

public class User {
    String username;
    String password;
    Vector<String> buddyList;
    //Vector<String> toDoList;
    ConnectionToClient ctc;

    User(String username, String password, ConnectionToClient ctc){
        this.username = username;
        this.password = password;
        this.ctc = ctc;
        buddyList = new Vector<>();
        //toDoList = new Vector<>();
    }

    User(DataInputStream dis){
        //read Username
        //read Password
        //read Buddies

    }

    public void store(DataOutputStream dos){
        //write Username
        //write Password
        //write Buddies
    }
}
