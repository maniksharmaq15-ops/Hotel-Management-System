package Hotel.Management.System;

import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Image;

import java.awt.Font;

public class adddriver extends JFrame implements ActionListener{
    JTextField tn,ta,tcc,tcn,tlc;
    JComboBox c1,c2;
    JButton b1,b2;
    adddriver(){
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,890,490);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1);

        JLabel lbl = new JLabel("ADD DRIVERS");
        lbl.setBounds(174,10,200,22);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Tahoma",Font.BOLD,22));
        p1.add(lbl);

        // add name
        JLabel n = new JLabel("Name");
        n.setBounds(64,70,102,22);
        n.setFont(new Font("Tahoma",Font.BOLD,14));
        n.setForeground(Color.WHITE);
        p1.add(n);

        tn = new JTextField();
        tn.setBounds(174,70,102,22);
        tn.setFont(new Font("Tahoma",Font.BOLD,14));
        tn.setForeground(Color.WHITE);
        tn.setBackground(new Color(16,108,115));
        p1.add(tn);


        // add age
        JLabel a = new JLabel("Age");
        a.setBounds(64,110,102,22);
        a.setFont(new Font("Tahoma",Font.BOLD,14));
        a.setForeground(Color.WHITE);
        p1.add(a);

        ta = new JTextField();
        ta.setBounds(174,110,102,22);
        ta.setFont(new Font("Tahoma",Font.BOLD,14));
        ta.setForeground(Color.WHITE);
        ta.setBackground(new Color(16,108,115));
        p1.add(ta);


        // add gender
        JLabel g = new JLabel("Gender");
        g.setBounds(64,150,102,22);
        g.setFont(new Font("Tahoma",Font.BOLD,14));
        g.setForeground(Color.WHITE);
        p1.add(g);

        c1 = new JComboBox(new String[] {"Male","Femail"});
        c1.setBounds(176,150,102,22);
        c1.setFont(new Font("Tahoma",Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(16,108,115));
        p1.add(c1);

        // add  Car company
        JLabel cc = new JLabel("Car Company");
        cc.setBounds(64,190,102,22);
        cc.setFont(new Font("Tahoma",Font.BOLD,14));
        cc.setForeground(Color.WHITE);
        p1.add(cc);

        tcc = new JTextField();
        tcc.setBounds(174,190,102,22);
        tcc.setFont(new Font("Tahoma",Font.BOLD,14));
        tcc.setForeground(Color.WHITE);
        tcc.setBackground(new Color(16,108,115));
        p1.add(tcc);


        // add car name
        JLabel cn = new JLabel("Car Name");
        cn.setBounds(64,230,102,22);
        cn.setFont(new Font("Tahoma",Font.BOLD,14));
        cn.setForeground(Color.WHITE);
        p1.add(cn);

        tcn = new JTextField();
        tcn.setBounds(174,230,102,22);
        tcn.setFont(new Font("Tahoma",Font.BOLD,14));
        tcn.setForeground(Color.WHITE);
        tcn.setBackground(new Color(16,108,115));
        p1.add(tcn);

        JLabel av = new JLabel("Availability");
        av.setBounds(64,270,102,22);
        av.setFont(new Font("Tahoma",Font.BOLD,14));
        av.setForeground(Color.WHITE);
        p1.add(av);

        c2 = new JComboBox(new String[] {"Yes","No"});
        c2.setBounds(176,270,102,22);
        c2.setFont(new Font("Tahoma",Font.BOLD,14));
        c2.setForeground(Color.WHITE);
        c2.setBackground(new Color(16,108,115));
        p1.add(c2);

        JLabel lc = new JLabel("Location");
        lc.setBounds(64,310,102,22);
        lc.setFont(new Font("Tahoma",Font.BOLD,14));
        lc.setForeground(Color.WHITE);
        p1.add(lc);

        tlc = new JTextField();
        tlc.setBounds(174,310,102,22);
        tlc.setFont(new Font("Tahoma",Font.BOLD,14));
        tlc.setForeground(Color.WHITE);
        tlc.setBackground(new Color(16,108,115));
        p1.add(tlc);

        b1 = new JButton("Add");
        b1.setBounds(64,380,110,33);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        p1.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(198,380,111,33);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        p1.add(b2);

        
        ImageIcon imgg = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image imggg = imgg.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imgg1 = new ImageIcon(imggg);
        JLabel lbl1 = new JLabel(imgg1);
        lbl1.setBounds(500,60,300,300);
        p1.add(lbl1);

        setUndecorated(true);
        setLocation(20,200);
        setLayout(null);
        setSize(900,500);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            String name = tn.getText();
            String age = ta.getText();
            String gender = (String)c1.getSelectedItem();
            String carname = tcn.getText();
            String company = tcc.getText();
            String available = (String)c2.getSelectedItem();
            String location = tlc.getText();
            try{
                conn c1 = new conn();
                String q = "insert into driver values('"+name+"','"+age+"','"+gender+"','"+company+"','"+carname+"','"+available+"','"+location+"')";

                c1.stm.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Driver Added");
                setVisible(false);
            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
        
    }
    public static void main(String[] args) {
        new adddriver();
    }
}
