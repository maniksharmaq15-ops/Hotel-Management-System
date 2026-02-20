package Hotel.Management.System;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class newCustomer extends JFrame implements ActionListener{
    JTextField t1,t2,t3,t4,t5;
    JRadioButton r1,r2;
    JButton b1,b2; 
    Choice c1;
    JLabel date;
    newCustomer(){
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,840,540);
        p1.setLayout(null);
        p1.setBackground(new Color(3,45,48));
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image imgs = img.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(imgs);
        JLabel lb = new JLabel(img2);
        lb.setBounds(550,150,200,200);
        p1.add(lb);

        JLabel lbnm = new JLabel("New Customer Form");
        lbnm.setBounds(110,11,260,53);
        lbnm.setFont(new Font("Tahoma",Font.BOLD,20));
        lbnm.setForeground(Color.WHITE);
        p1.add(lbnm);

        JLabel id = new JLabel("Aadhar ID: ");
        id.setBounds(35,76,200,14);
        id.setFont(new Font("Tahoma",Font.PLAIN,14));
        id.setForeground(Color.WHITE);
        p1.add(id);

        t1 = new JTextField();
        t1.setBounds(271,70,150,20);
        t1.setFont(new Font("Tahoma",Font.PLAIN,14));
        t1.setForeground(Color.BLACK);
        p1.add(t1);

        JLabel ph = new JLabel("Phone Number: ");
        ph.setBounds(35,111,200,14);
        ph.setFont(new Font("Tahoma",Font.PLAIN,14));
        ph.setForeground(Color.WHITE);
        p1.add(ph);

        t2 = new JTextField();
        t2.setBounds(271,111,150,20);
        t2.setFont(new Font("Tahoma",Font.PLAIN,14));
        t2.setForeground(Color.BLACK);
        p1.add(t2);

        JLabel nm = new JLabel("Name: ");
        nm.setBounds(35,151,200,14);
        nm.setFont(new Font("Tahoma",Font.PLAIN,14));
        nm.setForeground(Color.WHITE);
        p1.add(nm);

        t3 = new JTextField();
        t3.setBounds(271,151,150,20);
        t3.setFont(new Font("Tahoma",Font.PLAIN,14));
        t3.setForeground(Color.BLACK);
        p1.add(t3);

        JLabel gen = new JLabel("Gender: ");
        gen.setBounds(35,191,200,14);
        gen.setFont(new Font("Tahoma",Font.PLAIN,14));
        gen.setForeground(Color.WHITE);
        p1.add(gen);

        ButtonGroup gG = new ButtonGroup();
        r1 = new JRadioButton("Male");
        r1.setBackground(new Color(3,45,48));
        r1.setFont(new Font("Tahoma",Font.BOLD,14));
        r1.setForeground(Color.WHITE);
        r1.setBounds(271,191,80,12);
        gG.add(r1);
        p1.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Tahoma",Font.BOLD,14));
        r2.setForeground(Color.WHITE);
        r2.setBounds(350,191,80,12);
        r2.setBackground(new Color(3,45,48));
        gG.add(r2);
        p1.add(r2);

        JLabel cr = new JLabel("Country: ");
        cr.setBounds(35,231,200,14);
        cr.setFont(new Font("Tahoma",Font.PLAIN,14));
        cr.setForeground(Color.WHITE);
        p1.add(cr);

        t4 = new JTextField();
        t4.setBounds(271,231,150,20);
        t4.setFont(new Font("Tahoma",Font.PLAIN,14));
        t4.setForeground(Color.BLACK);
        p1.add(t4);

        JLabel rn = new JLabel("Room Number Allocated: ");
        rn.setBounds(35,274,200,14);
        rn.setFont(new Font("Tahoma",Font.PLAIN,14));
        rn.setForeground(Color.WHITE);
        p1.add(rn);

        c1 = new Choice();
        try{
            conn c = new conn();
            ResultSet rs = c.stm.executeQuery("select * from room where availability = 'Available' and cleaning_status = 'Cleaned'");
            while(rs.next()){
                c1.add(rs.getString("roomnumber"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        c1.setBounds(271,274,150,20);
        c1.setFont(new Font("Tahoma",Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3,45,48));
        p1.add(c1);

        JLabel ci = new JLabel("Checked-IN: ");
        ci.setBounds(35,316,200,14);
        ci.setFont(new Font("Tahoma",Font.PLAIN,14));
        ci.setForeground(Color.WHITE);
        p1.add(ci);

        Date d1 = new Date();

        date = new JLabel(""+d1);
        date.setBounds(271,316,200,14);
        date.setFont(new Font("Tahoma",Font.PLAIN,14));
        date.setForeground(Color.WHITE);
        p1.add(date);

        JLabel dep = new JLabel("Deposite: ");
        dep.setBounds(35,359,200,14);
        dep.setFont(new Font("Tahoma",Font.PLAIN,14));
        dep.setForeground(Color.WHITE);
        p1.add(dep);

        t5 = new JTextField();
        t5.setBounds(271,359,150,20);
        t5.setFont(new Font("Tahoma",Font.PLAIN,14));
        t5.setForeground(Color.BLACK);
        p1.add(t5);

        b1 =new JButton("Add");
        b1.setBounds(100,430,120,30);
        b1.setForeground((Color.WHITE));
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        p1.add(b1);

        b2 =new JButton("Back");
        b2.setBounds(260,430,120,30);
        b2.setForeground((Color.WHITE));
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        p1.add(b2);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,150);
        setSize(850,550);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==b1){
        conn c = new conn();
        String rd = null;
        if(r1.isSelected()){
            rd = "Male";
        }else{
            rd = "Female";
        }
        String s1 = t1.getText();
        String s2 = t2.getText();
        String s3 = t3.getText();
        String s4 = rd;
        String s5 = t4.getText();
        Object selectedItem = c1.getSelectedItem();
        String s6 = (selectedItem != null) ? selectedItem.toString() : null;
        String s7 = date.getText();
        String s8 = t5.getText();

        try{
            if(s1 != null && !s1.trim().isEmpty() && s2 != null && !s2.trim().isEmpty() && s3 != null && !s3.trim().isEmpty() && s4 != null && !s4.trim().isEmpty() && s5 != null && !s5.trim().isEmpty() && s6 != null && !s6.trim().isEmpty() && s7 != null && !s7.trim().isEmpty() && s8 != null && !s8.trim().isEmpty()){
            String q = "insert into customer values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
            String q2 = "update room set availability = 'Occupied' where roomnumber = "+s6;
            
            c.stm.executeUpdate(q);
            c.stm.executeUpdate(q2);
            JOptionPane.showMessageDialog(null,"Added Successfully");
            setVisible(false);
            }else{
                JOptionPane.showMessageDialog(null,"Any field cannot be empty");
            }
        }catch(Exception E){
            E.printStackTrace();
        }
        }else{
            setVisible(false);
        }
       }
    public static void main(String[] args) {
         new newCustomer();
    }
}
