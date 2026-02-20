package Hotel.Management.System;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class pickup extends JFrame{

    pickup(){
        JPanel p1 = new JPanel();
        p1.setBackground(new Color(3,45,48));
        p1.setBounds(5,5,790,590);
        p1.setLayout(null);
        add(p1);

        JLabel lbl = new JLabel("Pick-UP Services");
        lbl.setBounds(90,11,200,15);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Tahoma",Font.BOLD,20));
        p1.add(lbl);

        JLabel l1 = new JLabel("Type of Cars");
        l1.setBounds(30,97,89,14);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l1);

        Choice c1 = new Choice();
        c1.setBounds(127,94,150,25);
        p1.add(c1);

        try{
            conn c = new conn();
            ResultSet rs = c.stm.executeQuery("select * from driver");
            while(rs.next()){
                c1.add(rs.getString("carname"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        JTable t1 = new JTable();
        t1.setBounds(10,233,800,250);
        t1.setBackground(new Color(3,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        try{
            conn c = new conn();
            String q = "select * from driver";
            ResultSet rs = c.stm.executeQuery(q);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel l2 = new JLabel("Driver Name");
        l2.setBounds(24,208,100,14);
        l2.setForeground(Color.WHITE);
        p1.add(l2);

        JLabel l3 = new JLabel("Age");
        l3.setBounds(165,208,46,14);
        l3.setForeground(Color.WHITE);
        p1.add(l3);

        JLabel l4 = new JLabel("Gender");
        l4.setBounds(264,208,46,14);
        l4.setForeground(Color.WHITE);
        p1.add(l4);

        JLabel l5 = new JLabel("Company");
        l5.setBounds(366,208,100,14);
        l5.setForeground(Color.WHITE);
        p1.add(l5);

        JLabel l6 = new JLabel("Car Name");
        l6.setBounds(486,208,100,14);
        l6.setForeground(Color.WHITE);
        p1.add(l6);

        JLabel l7 = new JLabel("Available");
        l7.setBounds(600,208,100,14);
        l7.setForeground(Color.WHITE);
        p1.add(l7);

        JLabel l8 = new JLabel("Location");
        l8.setBounds(700,208,100,14);
        l8.setForeground(Color.WHITE);
        p1.add(l8);
        JButton b2 = new JButton("Back");
        b2.setBounds(420,500,120,30);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        p1.add(b2);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JButton b1 = new JButton("Display");
        b1.setBounds(200,500,120,30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                conn c = new conn();
                String q = "select * from driver where carname = '"+c1.getSelectedItem()+"'";
                ResultSet rs = c.stm.executeQuery(q);
                t1.setModel(DbUtils.resultSetToTableModel(rs));
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        
        setUndecorated(true);
        setLayout(null);
        setSize(800,600);
        setLocation(500,100);
        setVisible(true);
    }
    public static void main(String[] args) {
        new pickup();
    }
}
