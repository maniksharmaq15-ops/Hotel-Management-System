package Hotel.Management.System;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ImageIcon;

public class addroom extends JFrame implements ActionListener{
    JTextField t2,t4;
    JComboBox t3,t5,t6;
    JButton b1,b2;
    addroom(){
        // adding panel
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,875,490);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1);

        //Heading - Add romm
        JLabel l1 = new JLabel("ADD ROOM");
        l1.setBounds(194,10,160,22);
        l1.setFont(new Font("Tahoma",Font.BOLD,22));
        l1.setForeground(Color.WHITE);
        p1.add(l1);

        // Label - Room Number
        JLabel l2 = new JLabel("Room Number");
        l2.setBounds(64,70,152,22);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        l2.setForeground(Color.WHITE);
        p1.add(l2);

        //text Field for room Number
        t2 = new JTextField();
        t2.setBounds(200,70,156,20);
        t2.setFont(new Font("Tahoma",Font.PLAIN,14));
        t2.setForeground(Color.WHITE);
        t2.setBackground(new Color(16,108,115));
        p1.add(t2);

        // Label - Availability
        JLabel l3 = new JLabel("Availability");
        l3.setBounds(64,110,152,22);
        l3.setFont(new Font("Tahoma",Font.BOLD,14)); 
        l3.setForeground(Color.WHITE);
        p1.add(l3);
        // text - availability
        t3 = new JComboBox(new String[] {"Available", "Ocupied"});
        t3.setBounds(200,110,156,20);
        t3.setFont(new Font("Tahoma",Font.PLAIN,14));
        t3.setForeground(Color.WHITE);
        t3.setBackground(new Color(16,108,115));
        p1.add(t3);

        // price
        JLabel l4 = new JLabel("Price");
        l4.setBounds(64,150,152,22);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        l4.setForeground(Color.WHITE);
        p1.add(l4);

        t4 = new JTextField();
        t4.setBounds(200,150,156,20);
        t4.setFont(new Font("Tahoma",Font.PLAIN,14));
        t4.setForeground(Color.WHITE);
        t4.setBackground(new Color(16,108,115));
        p1.add(t4);

        // Cleaning Status
        JLabel l5 = new JLabel("Cleaning Status");
        l5.setBounds(64,190,152,22);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        l5.setForeground(Color.WHITE);
        p1.add(l5);

        t5 = new JComboBox(new String[] {"Cleaned", "Dirty"});
        t5.setBounds(200,190,156,20);
        t5.setFont(new Font("Tahoma",Font.PLAIN,14));
        t5.setForeground(Color.WHITE);
        t5.setBackground(new Color(16,108,115));
        p1.add(t5);

        // Bed Type
        JLabel l6 = new JLabel("Bed Type");
        l6.setBounds(64,230,152,22);
        l6.setFont(new Font("Tahoma",Font.BOLD,14));
        l6.setForeground(Color.WHITE);
        p1.add(l6);

        t6 = new JComboBox(new String[] {"Single Bed", "Double Bed"});
        t6.setBounds(200,230,156,20);
        t6.setFont(new Font("Tahoma",Font.PLAIN,14));
        t6.setForeground(Color.WHITE);
        t6.setBackground(new Color(16,108,115));
        p1.add(t6);

        b1 = new JButton("Add");
        b1.setBounds(64,321,111,33);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        p1.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(198,321,111,33);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        p1.add(b2);

        ImageIcon imgg = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
        Image imggg = imgg.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imgg1 = new ImageIcon(imggg);
        JLabel lbl = new JLabel(imgg1);
        lbl.setBounds(500,60,300,300);
        p1.add(lbl);


        setUndecorated(true);
        setLocation(20,200);
        setLayout(null);
        setSize(885,500);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1){
            try{
                conn c = new conn();
                String room = t2.getText();
                String ava = (String)t3.getSelectedItem();
                String Status = (String)t5.getSelectedItem();
                String price = t4.getText();
                String Bed = (String)t6.getSelectedItem();

                String q = "insert into room values('"+room+"','"+ava+"','"+Status+"','"+price+"','"+Bed+"')";
                c.stm.executeUpdate(q);

                JOptionPane.showMessageDialog(null,"Room Successfully Added");
                setVisible(false);
            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
        
    }
    public static void main(String[] args) {
        new addroom();
    }
}
