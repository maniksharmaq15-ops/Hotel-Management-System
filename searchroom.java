package Hotel.Management.System;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;


public class searchroom extends JFrame implements ActionListener{
    JCheckBox c1;
    Choice ch1;
    JTable t1;
    JButton b1,b2,b3;
    searchroom(){
        JPanel p1 = new JPanel();
        p1.setBackground(new Color(3,45,48));
        p1.setBounds(5,5,690,490);
        p1.setLayout(null);
        add(p1);

        JLabel l1 = new JLabel("Search For Room");
        l1.setBounds(250,11,186,31);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,20));
        p1.add(l1);

        JLabel l2 = new JLabel("Room Bed Type:");
        l2.setBounds(50,73,120,20);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l2);

        JLabel l3 = new JLabel("Room Number");
        l3.setBounds(23,162,150,20);
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l3);
        
        JLabel l4 = new JLabel("Availability");
        l4.setBounds(175,162,120,20);
        l4.setForeground(Color.WHITE);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l4);

        JLabel l5 = new JLabel("Price");
        l5.setBounds(458,162,120,20);
        l5.setForeground(Color.WHITE);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l5);

        JLabel l6 = new JLabel("Bed Type");
        l6.setBounds(580,162,120,20);
        l6.setForeground(Color.WHITE);
        l6.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l6);

        JLabel l7 = new JLabel("Cleaning Status");
        l7.setBounds(306,162,120,20);
        l7.setForeground(Color.WHITE);
        l7.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l7);

        c1 = new JCheckBox("Only Display Available");
        c1.setBounds(400,69,205,23);
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3,45,48));
        p1.add(c1);

        ch1 = new Choice();
        ch1.add("Single Bed");
        ch1.add("Double Bed");
        ch1.setBounds(170,70,120,20);
        p1.add(ch1);

        t1 = new JTable();
        t1.setBounds(0,187,700,150);
        t1.setBackground(new Color(3,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        try{
            conn c = new conn();
            String q = "select * from room";
            ResultSet rs = c.stm.executeQuery(q);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }

        b1 = new JButton("Search");
        b1.setBackground(Color.BLACK);
        b1.setBounds(120,400,120,30);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        p1.add(b1);

        b2 = new JButton("Back");
        b2.setBackground(Color.BLACK);
        b2.setBounds(300,400,120,30);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        p1.add(b2);

        b3 = new JButton("All");
        b3.setBackground(Color.BLACK);
        b3.setBounds(480,400,120,30);
        b3.setForeground(Color.WHITE);
        b3.addActionListener(this);
        p1.add(b3);


        setUndecorated(true);
        setLayout(null);
        setLocation(500,200);
        setSize(700,500);
        setVisible(true);
        
        
    }
  
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            String q1 = "select * from room where bed_type = '"+ch1.getSelectedItem()+"'";        
            String q2 = "select * from room where availability = 'Available' and bed_type = '"+ch1.getSelectedItem()+"'";   
            try {
                conn c = new conn();
                ResultSet rs = c.stm.executeQuery(q1);
                t1.setModel(DbUtils.resultSetToTableModel(rs));

                if(c1.isSelected()){
                    ResultSet rs1 = c.stm.executeQuery(q2);
                    t1.setModel(DbUtils.resultSetToTableModel(rs1));
                }
            }catch(Exception E){
                E.getStackTrace();
            }
        }else if(e.getSource()==b3){
            String q3 = "Select * from room";
            try{
                conn c = new conn();
                ResultSet rs2 = c.stm.executeQuery(q3);
                t1.setModel(DbUtils.resultSetToTableModel(rs2));
            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
        
    }
    public static void main(String[] args) {
        new searchroom();
    }
    
}
