package com.atmPrj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMGUI {

    static String PIN = "1234";
    static double balance = 10000;

    JFrame frame;

    JPanel loginPanel;
    JPanel atmPanel;

    JTextField pinField;
    JTextField amountField;

    JLabel balanceLabel;


    public ATMGUI() {

        frame = new JFrame("ATM Machine");
        frame.setSize(450,450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.CYAN);



        // ================= LOGIN PANEL =================

        loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setBackground(Color.CYAN);
        loginPanel.setBounds(0,0,450,450);


        JLabel title = new JLabel("Welcome to ATM");
        title.setFont(new Font("Arial",Font.BOLD,20));
        title.setBounds(120,40,250,40);

        loginPanel.add(title);


        JLabel pinLabel = new JLabel("Enter PIN");
        pinLabel.setFont(new Font("Arial",Font.PLAIN,16));
        pinLabel.setBounds(170,100,100,30);

        loginPanel.add(pinLabel);


        pinField = new JTextField();
        pinField.setBounds(120,140,200,35);

        loginPanel.add(pinField);



        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150,200,120,40);
        loginBtn.setBackground(Color.GREEN);

        loginPanel.add(loginBtn);


        frame.add(loginPanel);



        // ================= ATM PANEL =================


        atmPanel = new JPanel();
        atmPanel.setLayout(null);
        atmPanel.setBackground(Color.CYAN);
        atmPanel.setBounds(0,0,450,450);



        JLabel atmTitle = new JLabel("ATM Dashboard");

        atmTitle.setFont(new Font("Arial",Font.BOLD,20));
        atmTitle.setBounds(130,30,200,40);

        atmPanel.add(atmTitle);



        balanceLabel = new JLabel("Current Balance: ₹10000");

        balanceLabel.setFont(new Font("Arial",Font.PLAIN,16));
        balanceLabel.setBounds(120,80,250,30);

        atmPanel.add(balanceLabel);



        amountField = new JTextField();

        amountField.setBounds(120,120,200,35);

        atmPanel.add(amountField);



        JButton checkBtn = new JButton("Check Balance");

        checkBtn.setBounds(120,170,200,35);

        atmPanel.add(checkBtn);



        JButton depositBtn = new JButton("Deposit");

        depositBtn.setBounds(120,220,200,35);
        depositBtn.setBackground(Color.GREEN);

        atmPanel.add(depositBtn);



        JButton withdrawBtn = new JButton("Withdraw");

        withdrawBtn.setBounds(120,270,200,35);
        withdrawBtn.setBackground(Color.ORANGE);

        atmPanel.add(withdrawBtn);



        JButton exitBtn = new JButton("Exit");

        exitBtn.setBounds(120,320,200,35);
        exitBtn.setBackground(Color.RED);

        atmPanel.add(exitBtn);





        // ================= BUTTON ACTIONS =================



        loginBtn.addActionListener(e -> {

            if(pinField.getText().equals(PIN)) {

                loginPanel.setVisible(false);
                atmPanel.setVisible(true);

            }
            else {

                JOptionPane.showMessageDialog(frame,
                        "Incorrect PIN");

            }

        });



        checkBtn.addActionListener(e -> {

            balanceLabel.setText(
                    "Current Balance: "+balance);

        });



        depositBtn.addActionListener(e -> {

            try {

                double amount =
                 Double.parseDouble(amountField.getText());


                if(amount <= 0){

                    JOptionPane.showMessageDialog(frame,
                            "Enter valid amount");

                    return;
                }


                balance += amount;


                JOptionPane.showMessageDialog(frame,
                        "" +amount+" Deposited Successfully");


                balanceLabel.setText(
                        "Current Balance: ₹"+balance);

            }
            catch(Exception ex){

                JOptionPane.showMessageDialog(frame,
                        "Enter numbers only");
            }


        });




        withdrawBtn.addActionListener(e -> {

            try {

                double amount =
                Double.parseDouble(amountField.getText());


                if(amount > balance){

                    JOptionPane.showMessageDialog(frame,
                            "Insufficient Balance");

                    return;
                }


                balance -= amount;


                JOptionPane.showMessageDialog(frame,
                        "₹"+amount+
                        " Withdrawn Successfully");


                balanceLabel.setText(
                        "Current Balance: "+balance);


            }
            catch(Exception ex){

                JOptionPane.showMessageDialog(frame,
                        "Enter numbers only");
            }


        });




        exitBtn.addActionListener(e -> {

            frame.dispose();

        });



        atmPanel.setVisible(false);

        frame.add(atmPanel);


        frame.setVisible(true);

    }



    public static void main(String[] args) {

        new ATMGUI();

    }

}


