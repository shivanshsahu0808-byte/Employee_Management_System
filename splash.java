package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class splash extends JFrame{


    splash(){
     ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("employee/icons/front.gif"));
     Image i2 = i1.getImage().getScaledInstance(1170,650, Image.SCALE_DEFAULT);
     ImageIcon i3 = new ImageIcon(i2);
     JLabel image = new JLabel(i3);
     image.setBounds(0,0,1170,650);
     add(image);



        setSize(1170,650);
        setLocation(200,50);
        setLayout(null);
        setVisible(true);


        try {
             Thread.sleep(5000);
             setVisible(false);
             new Login();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new splash();
    }
}


//“This class creates a splash screen using Java Swing.
// An image is loaded and displayed using JLabel.
// The screen stays for 5 seconds using Thread.sleep, after which it transitions to the login screen.”
