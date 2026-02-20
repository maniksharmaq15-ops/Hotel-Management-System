package Hotel.Management.System;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class checkout extends JFrame{
    checkout(){
    
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,790,390);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1);

        JLabel lbl = new JLabel("Check-Out");
        lbl.setBounds(100,20,100,30);
        lbl.setFont(new Font("Tahoma",Font.PLAIN,20));
        lbl.setForeground(Color.WHITE);
        p1.add(lbl);

        JLabel l1 = new JLabel("Customer Id:");
        l1.setBounds(30,80,150,30);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        l1.setForeground(Color.WHITE);
        p1.add(l1);

        Choice cus = new Choice();
        cus.setBounds(200,80,150,25);
        p1.add(cus);

        JLabel l2 = new JLabel("Room Number:");
        l2.setBounds(30,130,150,30);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        l2.setForeground(Color.WHITE);
        p1.add(l2);

        JLabel l3 = new JLabel();
        l3.setBounds(200,130,150,30);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        l3.setForeground(Color.WHITE);
        p1.add(l3);

        JLabel l4 = new JLabel("Check-IN Time:");
        l4.setBounds(30,180,150,30);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        l4.setForeground(Color.WHITE);
        p1.add(l4);

        JLabel l5 = new JLabel();
        l5.setBounds(200,180,250,30);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        l5.setForeground(Color.WHITE);
        p1.add(l5);

        JLabel l6 = new JLabel("Check-Out Time:");
        l6.setBounds(30,230,150,30);
        l6.setFont(new Font("Tahoma",Font.BOLD,14));
        l6.setForeground(Color.WHITE);
        p1.add(l6);

        Date d = new Date();

        JLabel l7 = new JLabel(""+d);
        l7.setBounds(200,230,250,30);
        l7.setFont(new Font("Tahoma",Font.BOLD,14));
        l7.setForeground(Color.WHITE);
        p1.add(l7);

        try{
            conn c = new conn();
            ResultSet rs = c.stm.executeQuery("select * from customer");
            while (rs.next()) {
                cus.add(rs.getString("number"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JButton b1 = new JButton("Check-Out");
        b1.setBounds(30,300,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               try{
                conn c = new conn();
                c.stm.executeUpdate("delete from customer where number = '"+cus.getSelectedItem()+"'");
                c.stm.executeUpdate("update room set availability = 'Available' where roomnumber = '"+l3.getText()+"'");
                JOptionPane.showMessageDialog(null,"Changes Successfull");
               }catch(Exception e2){
                e2.printStackTrace();
               }
                
            }
        });

        JButton b2 = new JButton("Check");
        b2.setBounds(300,300,120,30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        p1.add(b2);
        b2.addActionListener(new ActionListener() {
        
            public void actionPerformed(ActionEvent e) {
                try{
                    conn c = new conn();
                    ResultSet rs = c.stm.executeQuery("select * from customer where number = '"+cus.getSelectedItem()+"'");
                    while(rs.next()){
                        l3.setText(rs.getString("room"));
                        l5.setText(rs.getString("checkintime"));
                        
                    }
                }catch(Exception e1){
                    e1.printStackTrace();
                }
                
            }
        });

        JButton b3 = new JButton("Back");
        b3.setBounds(163,300,120,30);
        b3.setForeground(Color.WHITE);
        b3.setBackground(Color.BLACK);
        p1.add(b3);
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLayout(null);
        setSize(800,400);
        setLocation(500,200);
        setVisible(true);
    }
    public static void main(String[] args) {
        new checkout();
    }
}
