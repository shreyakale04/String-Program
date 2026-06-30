package com.atmPrj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Scintific extends JFrame implements ActionListener {

    JTextField input;

    JButton add, sub, mul, div;
    JButton square, cube, sqrt, power, log, clear;

    double num1, num2;


    Scintific() {

        setTitle("Scientific Calculator");

        setSize(400,500);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        // Input Field

        input = new JTextField();

        input.setBounds(50,40,300,40);

        input.setFont(new Font("Arial",Font.BOLD,18));

        add(input);



        // Buttons

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");


        square = new JButton("x²");
        cube = new JButton("x³");
        sqrt = new JButton("√");
        power = new JButton("x^y");

        log = new JButton("Log");
        clear = new JButton("Clear");



        add.setBounds(50,120,60,40);
        sub.setBounds(120,120,60,40);
        mul.setBounds(190,120,60,40);
        div.setBounds(260,120,60,40);



        square.setBounds(50,180,80,40);
        cube.setBounds(150,180,80,40);
        sqrt.setBounds(250,180,80,40);



        power.setBounds(50,240,80,40);
        log.setBounds(150,240,80,40);
        clear.setBounds(250,240,80,40);



        add(add);
        add(sub);
        add(mul);
        add(div);

        add(square);
        add(cube);
        add(sqrt);

        add(power);
        add(log);
        add(clear);



        // Action Listener

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        square.addActionListener(this);
        cube.addActionListener(this);
        sqrt.addActionListener(this);

        power.addActionListener(this);
        log.addActionListener(this);

        clear.addActionListener(this);



        setVisible(true);

    }




    public void actionPerformed(ActionEvent e) {


        try {


            double value;



            // Addition

            if(e.getSource()==add) {

                num1 = Double.parseDouble(input.getText());

                input.setText("");

                num2 = Double.parseDouble(
                        JOptionPane.showInputDialog("Enter second number"));

                input.setText("" + (num1+num2));

            }



            // Subtraction

            else if(e.getSource()==sub) {

                num1 = Double.parseDouble(input.getText());

                input.setText("");

                num2 = Double.parseDouble(
                        JOptionPane.showInputDialog("Enter second number"));

                input.setText("" + (num1-num2));

            }




            // Multiplication

            else if(e.getSource()==mul) {

                num1 = Double.parseDouble(input.getText());

                input.setText("");

                num2 = Double.parseDouble(
                        JOptionPane.showInputDialog("Enter second number"));

                input.setText("" + (num1*num2));

            }




            // Division

            else if(e.getSource()==div) {

                num1 = Double.parseDouble(input.getText());

                input.setText("");

                num2 = Double.parseDouble(
                        JOptionPane.showInputDialog("Enter second number"));


                if(num2==0)
                    input.setText("Cannot divide by zero");

                else
                    input.setText("" + (num1/num2));

            }





            // Square

            else if(e.getSource()==square) {

                value = Double.parseDouble(input.getText());

                input.setText("" + (value*value));

            }




            // Cube

            else if(e.getSource()==cube) {

                value = Double.parseDouble(input.getText());

                input.setText("" + (value*value*value));

            }





            // Square Root

            else if(e.getSource()==sqrt) {

                value = Double.parseDouble(input.getText());

                input.setText("" + Math.sqrt(value));

            }




            // Power

            else if(e.getSource()==power) {


                num1 = Double.parseDouble(input.getText());


                num2 = Double.parseDouble(
                        JOptionPane.showInputDialog("Enter power"));


                input.setText("" + Math.pow(num1,num2));

            }





            // Log

            else if(e.getSource()==log) {


                value = Double.parseDouble(input.getText());


                input.setText("" + Math.log10(value));

            }





            // Clear

            else if(e.getSource()==clear) {

                input.setText("");

            }


        }


        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid number"
            );

        }

    }




    public static void main(String[] args) {

        new Scintific();

    }

}
