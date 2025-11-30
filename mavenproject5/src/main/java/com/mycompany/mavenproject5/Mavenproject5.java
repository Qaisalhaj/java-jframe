

package com.mycompany.mavenproject5;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class mavenproject5 extends JFrame implements ActionListener {
    /**
     * Default frame width
     */
    private static final int FRAME_WIDTH    = 300;

    /**
     * Default frame height
     */
    private static final int FRAME_HEIGHT   = 200;

    /**
     * X coordinate of the frame default origin point
     */
    private static final int FRAME_X_ORIGIN = 150;

    /**
     * Y coordinate of the frame default origin point
     */
    private static final int FRAME_Y_ORIGIN = 250;

    /**
     * The Swing button for Cancel
     */
    private JButton cancelButton;


    /**
     * The Swing button for OK
     */
    private JButton okButton;


    public static void main(String[] args) {
      
        mavenproject5 frame = new mavenproject5();
        frame.setVisible(true);
        
       /* JFrame defJFrame;
        defJFrame = new JFrame();
        defJFrame.getContentPane();
        contentpane = defJFrame.getContentPane();
        contentpane.setBackground(Color.yellow);
        contentpane.setLayout(new FlowLayout());
        
        JButton okbuttone = new JButton("ok");
        JButton cancelbutton = new JButton("cancel");
        contentpane.add(okbuttone);
        contentpane.add(cancelbutton);
        defJFrame.setVisible(true);
        
        
        JOptionPane.showMessageDialog(null, "I love java ");
       String InpString = JOptionPane.showInputDialog(null , " what is your name ?");*/
    }
    public mavenproject5() {
         Container contentpane = getContentPane();
         //JButton but1 , but2 , but3 , but4 ,but5;
         //ButtonHandler handler;
         
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable (false);
        setTitle     ("welcome");
        setLocation  (FRAME_X_ORIGIN, FRAME_Y_ORIGIN);
        
        
        contentpane.setLayout(new FlowLayout());
        contentpane.setBackground( Color.WHITE );
        
        okButton = new JButton("ok");
        contentpane.add(okButton);
        
        cancelButton = new JButton("cancel");
        contentpane.add(cancelButton);
        
        cancelButton.addActionListener(this);
        okButton.addActionListener(this);
        
        setDefaultCloseOperation( EXIT_ON_CLOSE );
    }
    
    public void actionperformed (ActionEvent event){
        JButton cliButton = (JButton) event.getSource();
        String Buttontext = cliButton.getText();
        this.setTitle("you clicked "+Buttontext);
    }
}
