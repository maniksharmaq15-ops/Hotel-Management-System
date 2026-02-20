package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
public class Login2 extends JFrame implements ActionListener{
    JTextField txt1;
    JPasswordField txt2;
    JButton b1;
    JButton b2;
    Login2(){
        //Label = Username
        JLabel lbl1 = new JLabel("Username");
        lbl1.setBounds(40,20,100,30);
        lbl1.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lbl1);

        //Label = Password
        JLabel lbl2 = new JLabel("Password");
        lbl2.setBounds(40,70,100,30);
        lbl2.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lbl2);

        //Adding Textfield 1
        txt1 = new JTextField();
        txt1.setBounds (150,20,150,30);
        txt1.setForeground(Color.WHITE);
        txt1.setFont(new Font("Tahoma",Font.PLAIN,16));
        txt1.setBackground(new Color(26,104,110));
        add(txt1);

        //Adding textfield 2
        txt2 = new JPasswordField();
        txt2.setBounds(150,70,150,30);
        txt2.setForeground(Color.WHITE);
        txt2.setBackground(new Color(26,104,110));
        add(txt2);

        //Adding logo
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/logo.gif"));
        JLabel lbl = new JLabel(img);
        lbl.setBounds(320, 30, 200, 200);
        add(lbl);

        //Button 1(login)
        b1 = new JButton("Login");
        b1.setBounds(40,140,120,30);
        b1.setFont(new Font("serif",Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        //Button 2(Cancel)
        b2 = new JButton("Cancel");
        b2.setBounds(180,140,120,30);
        b2.setFont(new Font("serif",Font.BOLD,15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        getContentPane().setBackground(new Color(3,45,48));
        lbl1.setForeground(Color.WHITE);
        lbl2.setForeground(Color.WHITE);
        setLayout(null);
        setLocation(400,270);
        setSize(600,300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1){
            try {
                conn c = new conn();
                String user = txt1.getText();
                String pass = txt2.getText();

                String q = "select * from login2 where user_name = '"+user+"' and password = '"+pass+"'";
                ResultSet rs = c.stm.executeQuery(q);


                if (rs.next()){
                    new Admin();
                    setVisible(false);
                }else{
                    JOptionPane.showMessageDialog(null, "invailid input");
                }
            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            new dashbord();
            setVisible(false);
        }
        
    }
        
    public static void main(String[] args) {
        new Login2();
    }
}
