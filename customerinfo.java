package Hotel.Management.System;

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

public class customerinfo extends JFrame{
    customerinfo(){
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,890,590);
        p1.setBackground(new Color(3,45,46));
        p1.setLayout(null);
        add(p1);

        JTable t1 = new JTable();
        t1.setBounds(10,40,900,450);
        t1.setBackground(new Color(3,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        try{
            conn c = new conn();
            String q = "select * from customer";
            ResultSet rs = c.stm.executeQuery(q);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel id = new JLabel("ID");
        id.setBounds(31,11,46,14);
        id.setForeground(Color.WHITE);
        id.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(id);

        JLabel no = new JLabel("Number");
        no.setBounds(130,11,100,14);
        no.setForeground(Color.WHITE);
        no.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(no);

        JLabel nm = new JLabel("Name");
        nm.setBounds(240,11,100,14);
        nm.setForeground(Color.WHITE);
        nm.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(nm);

        JLabel gn = new JLabel("GENDER");
        gn.setBounds(355,11,100,14);
        gn.setForeground(Color.WHITE);
        gn.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(gn);

        JLabel cn = new JLabel("COUNTRY");
        cn.setBounds(465,11,100,14);
        cn.setForeground(Color.WHITE);
        cn.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(cn);
        
        JLabel rm = new JLabel("ROOM");
        rm.setBounds(580,11,100,14);
        rm.setForeground(Color.WHITE);
        rm.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(rm);

        JLabel tm = new JLabel("CI TIME");
        tm.setBounds(690,11,100,14);
        tm.setForeground(Color.WHITE);
        tm.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(tm);

        JLabel dp = new JLabel("DEPOSITE");
        dp.setBounds(800,11,100,14);
        dp.setForeground(Color.WHITE);
        dp.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(dp);

        JButton b1 = new JButton("Back");
        b1.setBounds(450,510,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLayout(null);
        setLocation(500,100);
        setSize(900,600);
        setVisible(true);

    }
    public static void main(String[] args) {
        new customerinfo();
    }
}
