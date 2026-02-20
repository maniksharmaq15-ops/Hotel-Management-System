package Hotel.Management.System;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class room extends JFrame{
    JTable t1;
    JButton b1;
    room(){
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,890,590);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1);

        ImageIcon imgg = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image imggg = imgg.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon imgg1 = new ImageIcon(imggg);
        JLabel lbl = new JLabel(imgg1);
        lbl.setBounds(600,200,200,200);
        p1.add(lbl);

        t1 = new JTable();
        t1.setBounds(10,40,500,400);
        t1.setBackground(new Color(3,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        try{
            conn c = new conn();
            String roominfo = "select * from room";
            ResultSet rs = c.stm.executeQuery(roominfo);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        b1 = new JButton("Back");
        b1.setBounds(200,500,120,30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        JLabel rn = new JLabel("Room No.");
        rn.setBounds(12,15,80,19);
        rn.setForeground(Color.WHITE);
        rn.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(rn);

        JLabel av = new JLabel("Availability");
        av.setBounds(110,15,80,19);
        av.setForeground(Color.WHITE);
        av.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(av);

        JLabel cs = new JLabel("Clean Status");
        cs.setBounds(208,15,150,19);
        cs.setForeground(Color.WHITE);
        cs.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(cs);

        JLabel pr = new JLabel("Price");
        pr.setBounds(320,15,80,19);
        pr.setForeground(Color.WHITE);
        pr.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(pr);

        JLabel bt = new JLabel("Bed Type");
        bt.setBounds(407,15,80,19);
        bt.setForeground(Color.WHITE);
        bt.setFont(new Font("Tahoma",Font.BOLD,14));
        p1.add(bt);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,100);
        setSize(900,600);
        setVisible(true);
    }
    public static void main(String[] args) {
        new room();
    }
    
}
