package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.Socket;

public class Main {

    public static void main(String[] args) {
        new LogInPane();
    }
}
    class LogInPane extends JDialog implements ActionListener {
        JPanel panelExisting;

        JLabel userJL;
        JLabel passwordJL;

        JTextField username;
        JPasswordField password;

        JButton loginBN;
        JButton newUserBN;
        LogInPane(){
            panelExisting = new JPanel(new GridLayout(2,2));
            userJL = new JLabel("Username: ");
            passwordJL = new JLabel("Password: ");
            username = new JTextField();
            password = new JPasswordField();
            panelExisting. add(userJL);
            panelExisting. add(username);
            panelExisting. add(passwordJL);
            panelExisting. add(password);
            add(panelExisting);
            loginBN = new JButton("Login");
            add(loginBN);
            loginBN.addActionListener(this);
            newUserBN = new JButton("Create a new account.");
            add(newUserBN);
            newUserBN.addActionListener(this);


            setTitle("Login into ChatBox");
            setLayout(new FlowLayout());
            setSize(new Dimension(300,120));
            setVisible(true);
        }
        public void actionPerformed(ActionEvent e){
            //Connent to Server
            try {
                Socket normalSocket = new Socket("127.0.0.1", 777);
                ConnectionToServer cts = new ConnectionToServer(normalSocket);
                if (e.getSource().equals(loginBN)) {
                    cts.send("LOGIN_EXISTING_USER");
                    cts.send(username.getText());
                    cts.send(new String(password.getPassword()));
                    //Send the Credentials
                    //PASS OR FAIL
                } else if (e.getSource().equals(newUserBN)) {
                    JOptionPane.showMessageDialog(this, panelExisting, "New User", JOptionPane.QUESTION_MESSAGE);
                    cts.send("CREATE_NEW_USER");
                    cts.send(username.getText());
                    cts.send(new String(password.getPassword()));
                }
            }catch(IOException o){
                o.printStackTrace();
            }
        }
    }