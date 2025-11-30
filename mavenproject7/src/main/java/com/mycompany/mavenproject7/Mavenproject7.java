

package com.mycompany.mavenproject7;
import javax.swing.*;
import java.awt.event.*;


public class Mavenproject7 extends JFrame implements ActionListener {
    JCheckBox cb1 , cb2 ,cb3;
    JButton b;
    JLabel L;
    String lim []={"1","2","3","4","5"};
    JComboBox c1 = new JComboBox(lim);
    JComboBox c2 = new JComboBox(lim);
    JComboBox c3 = new JComboBox(lim);
    
    public static void main(String[] args) {
       new Mavenproject7();
    }
    Mavenproject7 () {
        L = new JLabel("Food ordering system");
        L.setBounds(50 , 50 , 300 , 20);
        
    
        
        cb1 = new JCheckBox("pizza $100");
        cb1.setBounds( 100, 100, 150, 20);
        c1.setBounds(120, 100, 150, 20);
        
        cb2 = new JCheckBox("Burger $30");
        cb2.setBounds( 100, 150, 150, 20);
        c2.setBounds(120, 150, 150, 20);
        
        cb3 = new JCheckBox("Tea $10");
        cb3.setBounds( 100, 200, 150, 20);
        c3.setBounds(120, 200, 150, 20);
        
        b = new JButton("order");
        b.setBounds(100, 250, 80, 30);
        b.addActionListener(this);
        
        
        add(L);add(cb1);add(cb2);add(cb3);add(b); add(c1);add(c2);add(c3);
        
        setSize(400 , 400);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public void actionPerformed (ActionEvent e) {
        
     int maxPizza = Integer.parseInt(c1.getSelectedItem().toString()); 
     int maxBurger = Integer.parseInt(c2.getSelectedItem().toString());
     int maxTea =Integer.parseInt(c3.getSelectedItem().toString());
         
        float amount = 0 ;
        float sum = 0;
        String s = "";
        if(cb1.isSelected()){
            amount= 100* maxPizza;
            sum = sum + amount;
            s = "pizza : 100\n";
        }
        if (cb2.isSelected()){
            amount = 30 *maxBurger;
            sum = sum + amount;
            s = "Burger : 30\n";
        }
        if(cb3.isSelected()){
            amount = 10 * maxTea;
            sum = sum + amount;
            s = "Tea : 30\n";
        }
        String total = Float.toString(sum);
        s = "-------------------\n";
       JOptionPane.showMessageDialog(this, s+ "total :" +total); 
        
    }
}