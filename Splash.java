package Hotel.Management.System;


import javax.swing.*;

public class Splash extends JFrame {
    Splash(){
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/loading.gif"));
        JLabel imlbl = new JLabel(img);
        imlbl.setBounds(0,0,858,680);
        add(imlbl);

        setLayout(null);
        setLocation(300,80);
        setSize(858,680);
        setVisible(true);
        
        try{
            Thread.sleep(2500);
            new Login();
            setVisible(false);
        }catch(Exception e){
            e.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new Splash();
    }
}
