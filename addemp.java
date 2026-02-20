package Hotel.Management.System;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;

public class addemp extends JFrame implements ActionListener{
    JTextField txtn,ta,sa,tph,tad,tem;
    JButton b1,b2;
    JRadioButton rb1,rb2;
    JComboBox c1;
    addemp(){
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,890,490);
        p1.setLayout(null);
        p1.setBackground(new Color(3,45,48));
        add(p1);

        // name
        JLabel name = new JLabel("NAME");
        name.setBounds(60,30,150,27);
        name.setFont(new Font("serif",Font.BOLD,17));
        name.setForeground(Color.WHITE);
        p1.add(name);

        txtn =new JTextField();
        txtn.setBounds(200,30,150,27);
        txtn.setBackground(new Color(16,108,115));
        txtn.setFont(new Font("Tahoma",Font.BOLD,14));
        txtn.setForeground(Color.WHITE);
        p1.add(txtn);

        // age
        JLabel age = new JLabel("AGE");
        age.setBounds(60,80,150,27);
        age.setFont(new Font("serif",Font.BOLD,17));
        age.setForeground(Color.WHITE);
        p1.add(age);

        ta =new JTextField();
        ta.setBounds(200,80,150,27);
        ta.setBackground(new Color(16,108,115));
        ta.setFont(new Font("Tahoma",Font.BOLD,14));
        ta.setForeground(Color.WHITE);
        p1.add(ta);

        // gender
        JLabel gen = new JLabel("GENDER");
        gen.setBounds(60,120,150,27);
        gen.setFont(new Font("serif",Font.BOLD,17));
        gen.setForeground(Color.WHITE);
        p1.add(gen);

        ButtonGroup gG = new ButtonGroup();
        rb1 = new JRadioButton("Male");
        rb1.setBounds(200,120,70,27);
        rb1.setBackground(new Color(3,45,48));
        rb1.setFont(new Font("Tahoma",Font.BOLD,14));
        rb1.setForeground(Color.WHITE);
        gG.add(rb1);
        p1.add(rb1);

        rb2 = new JRadioButton("Female");
        rb2.setBounds(280,120,100,27);
        rb2.setBackground(new Color(3,45,48));
        rb2.setFont(new Font("Tahoma",Font.BOLD,14));
        rb2.setForeground(Color.WHITE);
        gG.add(rb2);
        p1.add(rb2);

        // job
        JLabel j = new JLabel("JOB");
        j.setBounds(60,170,150,27);
        j.setFont(new Font("serif",Font.BOLD,17));
        j.setForeground(Color.WHITE);
        p1.add(j);

        c1 = new JComboBox(new String[] {"Front Desk","Housekeeping","Kitchen Staff","Room Service","Manager","Accountant","Chef"});
        c1.setBounds(200,170,150,30);
        c1.setFont(new Font("Tahoma",Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(16,108,115));
        p1.add(c1);

        JLabel sal = new JLabel("SALARY");
        sal.setBounds(60,220,150,27);
        sal.setFont(new Font("serif",Font.BOLD,17));
        sal.setForeground(Color.WHITE);
        p1.add(sal);

        sa =new JTextField();
        sa.setBounds(200,220,150,27);
        sa.setBackground(new Color(16,108,115));
        sa.setFont(new Font("Tahoma",Font.BOLD,14));
        sa.setForeground(Color.WHITE);
        p1.add(sa);

        // phone number
        JLabel ph = new JLabel("PHONE NUMBER");
        ph.setBounds(60,270,150,27);
        ph.setFont(new Font("serif",Font.BOLD,17));
        ph.setForeground(Color.WHITE);
        p1.add(ph);

        tph =new JTextField();
        tph.setBounds(200,270,150,27);
        tph.setBackground(new Color(16,108,115));
        tph.setFont(new Font("Tahoma",Font.BOLD,14));
        tph.setForeground(Color.WHITE);
        p1.add(tph);

        // Adhar card number
        JLabel ad = new JLabel("ADHAR NUMBER");
        ad.setBounds(60,320,150,27);
        ad.setFont(new Font("serif",Font.BOLD,17));
        ad.setForeground(Color.WHITE);
        p1.add(ad);

        tad =new JTextField();
        tad.setBounds(200,320,150,27);
        tad.setBackground(new Color(16,108,115));
        tad.setFont(new Font("Tahoma",Font.BOLD,14));
        tad.setForeground(Color.WHITE);
        p1.add(tad);

        // E-Mail
        JLabel em = new JLabel("E-MAIL");
        em.setBounds(60,370,150,27);
        em.setFont(new Font("serif",Font.BOLD,17));
        em.setForeground(Color.WHITE);
        p1.add(em);

        tem = new JTextField();
        tem.setBounds(200,370,150,27);
        tem.setBackground(new Color(16,108,115));
        tem.setFont(new Font("Tahoma",Font.BOLD,14));
        tem.setForeground(Color.WHITE);
        p1.add(tem);

        JLabel aed = new JLabel("ADD EMPLOYEE DETAILS");
        aed.setBounds(450,24,445,35);
        aed.setFont(new Font("Tahoma",Font.BOLD,31));
        aed.setForeground(Color.WHITE);
        p1.add(aed);

        b1 = new JButton("Add");
        b1.setBounds(80,420,100,30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        p1.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(200,420,100,30);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        p1.add(b2);

        ImageIcon imgg = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image imggg = imgg.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imgg1 = new ImageIcon(imggg);
        JLabel lbl = new JLabel(imgg1);
        lbl.setBounds(500,60,300,300);
        p1.add(lbl);

        setUndecorated(true);
        setLocation(60,160);
        setLayout(null);
        setSize(900,500);
        setVisible(true);


    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==b1){
            String name = txtn.getText();
            String  age = ta.getText();
            String sal = sa.getText();
            String phn = tph.getText();
            String email = tem.getText();
            String aadhar = tad.getText();
            String job = (String)c1.getSelectedItem();
            String gender = null;
            if(rb1.isSelected()){
                gender = "Male";
            }else if(rb2.isSelected()){
                gender = "Femail";
            }
            try{
                if(!name.trim().isEmpty() && !age.trim().isEmpty() && !gender.trim().isEmpty() && !job.trim().isEmpty() && !sal.trim().isEmpty() && !phn.trim().isEmpty() && !email.trim().isEmpty() && !aadhar.trim().isEmpty()){
                conn c1 = new conn();
                String q = "insert into employee values('"+name+"','"+age+"','"+gender+"','"+job+"','"+sal+"','"+phn+"','"+email+"','"+aadhar+"')";

                c1.stm.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Employee Added");
                setVisible(false);
                    
                }else{
                JOptionPane.showMessageDialog(null,"Something is missing");
                }
            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new addemp();
    }
}
