package Hotel.Management.System;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class dashbord extends JFrame implements ActionListener{
    JButton addb,rec;
    dashbord(){
        super("Hotel Reservation System");

        rec = new JButton("Reception");
        rec.setBounds(475,510,140,30);
        rec.setFont(new Font("Thoma",Font.BOLD,15));
        rec.setBackground(new Color(255,98,0));
        rec.setForeground(Color.WHITE);
        add(rec);
        rec.addActionListener(this);

        addb = new JButton("Admin");
        addb.setBounds(875,510,140,30);
        addb.setFont(new Font("Thoma",Font.BOLD,15));
        addb.setBackground(new Color(255,98,0));
        addb.setForeground(Color.WHITE);
        add(addb);
        addb.addActionListener(this);

        ImageIcon imgb = new ImageIcon(ClassLoader.getSystemResource("icon/boss.png"));
        Image i1b =imgb.getImage().getScaledInstance(200, 195, Image.SCALE_DEFAULT);
        ImageIcon img1b = new ImageIcon(i1b);
        JLabel lblb = new JLabel(img1b);
        lblb.setBounds(850,300,200,195);
        add(lblb);

        ImageIcon imgr = new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
        Image i1r =imgr.getImage().getScaledInstance(200, 195, Image.SCALE_DEFAULT);
        ImageIcon img1r = new ImageIcon(i1r);
        JLabel lblr = new JLabel(img1r);
        lblr.setBounds(450,300,200,195);
        add(lblr);


        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
        Image i1 =img.getImage().getScaledInstance(1950, 1090, Image.SCALE_DEFAULT);
        ImageIcon img1 = new ImageIcon(i1);
        JLabel lbl = new JLabel(img1);
        lbl.setBounds(0,0,1950,1090);
        add(lbl);

        
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==rec){
            new reception();
            setVisible(false);
        }else{
            new Login2();
            setVisible(false);
        }
        
    }
    public static void main(String[] args) {
        new dashbord();
    }
}
