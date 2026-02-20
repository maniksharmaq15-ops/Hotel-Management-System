package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class reception extends JFrame{
   
    reception(){
        //Large panel
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBounds(280,5,1245,820);
        p1.setBackground(new Color(3,45,48));
        add(p1);

        //Small panel
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(5,5,270,820);
        p2.setBackground(new Color(3,45,48));
        add(p2);

        //large panel image
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/cccc.gif"));
        Image i1b = img .getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon img1  = new ImageIcon(i1b);
        JLabel lbl = new JLabel(img1);
        lbl.setBounds(500,300,200,200);
        p1.add(lbl);

        //Small panel image
        ImageIcon img2 = new ImageIcon(ClassLoader.getSystemResource("icon/logo.gif"));
        Image i1b2 = img2 .getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon img3  = new ImageIcon(i1b2);
        JLabel lbl3 = new JLabel(img3 );
        lbl3.setBounds(5,530,250,250);
        p2.add(lbl3);

        //Customer Form button
        JButton btnNCN = new JButton("New Customer Form");
        btnNCN.setBounds(30,30,200,30);
        btnNCN.setBackground(Color.BLACK);
        btnNCN.setForeground(Color.WHITE);
        p2.add(btnNCN);
        btnNCN.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new newCustomer();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        //Room Button
        JButton btnROOM = new JButton("Room");
        btnROOM.setBounds(30,70,200,30);
        btnROOM.setBackground(Color.BLACK);
        btnROOM.setForeground(Color.WHITE);
        p2.add(btnROOM);
        btnROOM.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new room();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        //Department button
        JButton btnDept = new JButton("Department");
        btnDept.setBounds(30,110,200,30);
        btnDept.setBackground(Color.BLACK);
        btnDept.setForeground(Color.WHITE);
        p2.add(btnDept);
        btnDept.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new department();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // All employees
        JButton btnEmp = new JButton("All Employees Info");
        btnEmp.setBounds(30,150,200,30);
        btnEmp.setBackground(Color.BLACK);
        btnEmp.setForeground(Color.WHITE);
        p2.add(btnEmp);
        btnEmp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new empl();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // Customer Info
        JButton btnCst = new JButton("Customer Info");
        btnCst.setBounds(30,190,200,30);
        btnCst.setBackground(Color.BLACK);
        btnCst.setForeground(Color.WHITE);
        p2.add(btnCst);
        btnCst.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new customerinfo();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // manager info
        JButton btnMgr = new JButton("Manager Info");
        btnMgr.setBounds(30,230,200,30);
        btnMgr.setBackground(Color.BLACK);
        btnMgr.setForeground(Color.WHITE);
        p2.add(btnMgr);
        btnMgr.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new Manager();
                    
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // Check out
        JButton btnCO = new JButton("Check-Out");
        btnCO.setBounds(30,270,200,30);
        btnCO.setBackground(Color.BLACK);
        btnCO.setForeground(Color.WHITE);
        p2.add(btnCO);
        btnCO.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new checkout();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // Update Check in Details
        JButton btnUC = new JButton("Update Check-IN Details");
        btnUC.setBounds(30,310,200,30);
        btnUC.setBackground(Color.BLACK);
        btnUC.setForeground(Color.WHITE);
        p2.add(btnUC);
        btnUC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new updatecheck();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // Update Room Status
        JButton btnRs = new JButton("Update Room Status");
        btnRs.setBounds(30,350,200,30);
        btnRs.setBackground(Color.BLACK);
        btnRs.setForeground(Color.WHITE);
        p2.add(btnRs);
        btnRs.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new updateroom();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });
        // Update Pickup Service
        JButton btnPC = new JButton("Pick-Up Services");
        btnPC.setBounds(30,390,200,30);
        btnPC.setBackground(Color.BLACK);
        btnPC.setForeground(Color.WHITE);
        p2.add(btnPC);
        btnPC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new pickup();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        // Search Room
        JButton btnSR = new JButton("Search Room");
        btnSR.setBounds(30,430,200,30);
        btnSR.setBackground(Color.BLACK);
        btnSR.setForeground(Color.WHITE);
        p2.add(btnSR);
        btnSR.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    new searchroom();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton b1 = new JButton("Back");
        b1.setBounds(60,470,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        p2.add(b1);
        b1.addActionListener(new ActionListener() {
       
            public void actionPerformed(ActionEvent e) {
                new dashbord();
                setVisible(false);
            }
        });
        //Frame
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);
    }
    public static void main(String[] args) {
        new reception();
    }
}
