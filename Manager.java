package Hotel.Management.System;

import java.awt.Color;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import java.awt.Font;

import net.proteanit.sql.DbUtils;

public class Manager extends JFrame{

    Manager(){
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,990,590);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1); 

        JTable t1 = new JTable();
        t1.setBounds(10,34,980,450);
        t1.setBackground(new Color(3,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        try {
            conn c = new conn();
            String q = "select * from employee where job = 'Manager'";
            ResultSet rs = c.stm.executeQuery(q);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }

        JButton b1 = new JButton("Back");
        b1.setBounds(350,500,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
       
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JLabel rn = new JLabel("Name");
        rn.setBounds(41,11,70,19);
        rn.setForeground(Color.WHITE);
        rn.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(rn);

        JLabel av = new JLabel("Age");
        av.setBounds(159,11,70,19);
        av.setForeground(Color.WHITE);
        av.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(av);

        JLabel cs = new JLabel("Gender");
        cs.setBounds(273,11,70,19);
        cs.setForeground(Color.WHITE);
        cs.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(cs);

        JLabel pr = new JLabel("Job");
        pr.setBounds(416,11,70,19);
        pr.setForeground(Color.WHITE);
        pr.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(pr);

        JLabel bt = new JLabel("Salary");
        bt.setBounds(536,11,80,19);
        bt.setForeground(Color.WHITE);
        bt.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(bt);

        JLabel pn = new JLabel("Phone");
        pn.setBounds(656,11,70,19);
        pn.setForeground(Color.WHITE);
        pn.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(pn);

        JLabel em = new JLabel("Email");
        em.setBounds(786,11,70,19);
        em.setForeground(Color.WHITE);
        em.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(em);

        JLabel ad = new JLabel("Aadhaar");
        ad.setBounds(896,11,70,19);
        ad.setForeground(Color.WHITE);
        ad.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(ad);

        setUndecorated(true);
        setLayout(null);
        setLocation(430,100);
        setSize(1000,600);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Manager();
    }
}
