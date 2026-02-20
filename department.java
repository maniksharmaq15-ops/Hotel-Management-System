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

public class department extends JFrame{
    department(){
        JPanel p1 = new JPanel();
        p1.setBackground(new Color(3,45,48));
        p1.setBounds(5,5,690,490);
        p1.setLayout(null);
        add(p1);

        JTable t1 = new JTable();
        t1.setBounds(0,40,700,350);
        t1.setBackground(new Color(4,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        try{
            conn c = new conn();
            String deptinfo = "select * from department";
            ResultSet rs = c.stm.executeQuery(deptinfo);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }

        JButton b1 = new JButton("Back");
        b1.setBounds(400,410,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
       
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JLabel l1 = new JLabel("Department");
        l1.setBounds(145,11,105,20);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l1);

        JLabel l2 = new JLabel("Budget");
        l2.setBounds(431,11,105,20);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(l2);

        setUndecorated(true);
        setLayout(null);
        setSize(700,500);
        setVisible(true);
        setLocation(550,150);
    }
 public static void main(String[] args) {
    new department();
 }   
}
