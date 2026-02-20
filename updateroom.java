package Hotel.Management.System;

import java.awt.Choice;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class updateroom extends JFrame{
    updateroom(){
        
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,940,490);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
        Image i1 = img.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon img1 = new ImageIcon(i1);
        JLabel lbl = new JLabel(img1);
        lbl.setBounds(500,60,300,300);
        p1.add(lbl);

        JLabel l1 = new JLabel("Update Room Status");
        l1.setBounds(124,11,222,25);
        l1.setFont(new Font("Tahoma",Font.BOLD,20));
        l1.setForeground(Color.WHITE);
        p1.add(l1);

        JLabel l2 = new JLabel("ID:");
        l2.setBounds(25,88,46,14);
        l2.setFont(new Font("Tahoma",Font.PLAIN,14));
        l2.setForeground(Color.WHITE);
        p1.add(l2);

        Choice ch1 = new Choice();
        ch1.setBounds(248,85,140,20);
        p1.add(ch1);

        try{
            conn c = new conn();
            ResultSet rs = c.stm.executeQuery("select * from customer");
            while(rs.next()){
                ch1.add(rs.getString("number"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel l3 = new JLabel("Room Number:");
        l3.setBounds(25,129,107,14);
        l3.setFont(new Font("Tahoma",Font.PLAIN,14));
        l3.setForeground(Color.WHITE);
        p1.add(l3);

        JTextField t3 = new JTextField();
        t3.setBounds(248,129,140,20);
        p1.add(t3);

        JLabel l4 = new JLabel("Availability:");
        l4.setBounds(25,174,97,14);
        l4.setFont(new Font("Tahoma",Font.PLAIN,14));
        l4.setForeground(Color.WHITE);
        p1.add(l4);

        JTextField t4 = new JTextField();
        t4.setBounds(248,174,140,20);
        p1.add(t4);

        JLabel l5 = new JLabel("Cleaning Status:");
        l5.setBounds(25,216,97,14);
        l5.setFont(new Font("Tahoma",Font.PLAIN,14));
        l5.setForeground(Color.WHITE);
        p1.add(l5);

        JTextField t5 = new JTextField();
        t5.setBounds(248,216,140,20);
        p1.add(t5);



        JButton b1 = new JButton("Update");
        b1.setBounds(120,315,89,23);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               try{
                conn c = new conn();
                String status = t5.getText();
                String Av = t4.getText();
                c.stm.executeUpdate("update room set cleaning_status = '"+status+"',availability = '"+Av+"' where roomnumber = "+t3.getText());
                JOptionPane.showMessageDialog(null,"Updated Successfully");
                setVisible(false);
               }catch(Exception E){
                E.printStackTrace();
               } 
            }
        });
        p1.add(b1);

        JButton b2 = new JButton("Back");
        b2.setBounds(180,355,89,23);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        p1.add(b2);


        JButton b3 = new JButton("Check");
        b3.setBounds(60,355,89,23);
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = ch1.getSelectedItem();
                String q = "select * from customer where number = '"+id+"'";
                try{
                    conn c = new conn();
                    ResultSet rs = c.stm.executeQuery(q);
                    while(rs.next()){
                        t3.setText(rs.getString("room"));
                        
                    }
                    ResultSet rs1 = c.stm.executeQuery("select * from room where roomnumber = '"+t3.getText()+"'");
                    while(rs1.next()){
                       t4.setText(rs1.getString("availability"));
                        t5.setText(rs1.getString("cleaning_status"));
                    }
                }catch(Exception E){
                    E.printStackTrace();
                }
                
            }
        });
        p1.add(b3);


        setUndecorated(true);
        setLayout(null);
        setSize(950,450);
        setLocation(400,200);
        setVisible(true);
        
    }
    public static void main(String[] args) {
        new updateroom();
    }
}
