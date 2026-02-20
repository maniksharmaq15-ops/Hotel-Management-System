package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Admin extends JFrame implements ActionListener{
    JButton add_Emp,add_Room,add_Driver,logout,back;
    Admin(){
        //add employee button
        add_Emp = new JButton("ADD EMPLOYEE");
        add_Emp.setBounds(250,230,200,30);
        add_Emp.setBackground(Color.WHITE);
        add_Emp.setForeground(Color.BLACK);
        add_Emp.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Emp.addActionListener(this);
        add(add_Emp);

        //add room
        add_Room= new JButton("ADD ROOM");
        add_Room.setBounds(250,380,200,30);
        add_Room.setBackground(Color.WHITE);
        add_Room.setForeground(Color.BLACK);
        add_Room.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Room.addActionListener(this);
        add(add_Room);

        // add driver
        add_Driver = new JButton("ADD DRIVER");
        add_Driver.setBounds(250,530,200,30);
        add_Driver.setBackground(Color.WHITE);
        add_Driver.setForeground(Color.BLACK);
        add_Driver.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Driver.addActionListener(this);
        add(add_Driver);

        // logout
        logout = new JButton("Logout");
        logout.setBounds(10,750,95,30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma",Font.BOLD,15));
        logout.addActionListener(this);
        add(logout);

        //Back
        back = new JButton("Back");
        back.setBounds(110,750,95,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,15));
        back.addActionListener(this);
        add(back);

        // Employee Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
        Image i11 = i1.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        ImageIcon icon1 = new ImageIcon(i11);
        JLabel lbl1 = new JLabel(icon1);
        lbl1.setBounds(70,180,120,120);
        add(lbl1);

        // Room image
        ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image i22 = i2.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        ImageIcon icon2 = new ImageIcon(i22);
        JLabel lbl2 = new JLabel(icon2);
        lbl2.setBounds(70,340,120,120);
        add(lbl2);

        // Driver Image
        ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
        Image i33 = i3.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        ImageIcon icon3 = new ImageIcon(i33);
        JLabel lbl3 = new JLabel(icon3);
        lbl3.setBounds(70,500,120,120);
        add(lbl3);

        // Logo image
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icon/logo.gif"));
        Image i44 = i4.getImage().getScaledInstance(400, 400, Image.SCALE_DEFAULT);
        ImageIcon icon4 = new ImageIcon(i44);
        JLabel lbl4 = new JLabel(icon4);
        lbl4.setBounds(1000,250,400,400);
        add(lbl4);

        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == add_Emp){
            new addemp();
        }else if(e.getSource() == add_Room){
            new addroom();
        }else if(e.getSource() == add_Driver){
            new adddriver();
        }else if(e.getSource() == logout){
            System.exit(102);
        }else if(e.getSource() == back){
            new dashbord();
            this.setVisible(false);
        }
        
    }
    public static void main(String[] args) {
        new Admin();
    }
}
