package university.management.system;
import javax.swing.*;
import java.awt.*;

public class About extends JFrame{
    
    About(){
        setSize(700,500);
        setLocation(400,150);
        getContentPane().setBackground(Color.white);
        
         ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/IMG_20250723_164015[1].jpg"));
        Image i2 = i1.getImage().getScaledInstance(400,600,Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,0,300,200);
        add(image);
        
        JLabel heading = new JLabel("<html>University<br/>Management System</html>");
        heading.setBounds(70,20,300,130);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        add(heading);
        
        JLabel name = new JLabel("Developed By --> Shardul aka Ricky...");
        name.setBounds(70,220,600,40);
        name.setFont(new Font("Tahoma",Font.BOLD,30));
        add(name);
        
        JLabel Rollno = new JLabel("Roll no : 40");
        Rollno.setBounds(70,280,550,40);
        Rollno.setFont(new Font("Tahoma",Font.PLAIN,30));
        add(Rollno);
        
        JLabel s = new JLabel("Submited to: Dr Nitin Depak");
        s.setBounds(70,340,550,40);
        s.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(s);
        
        setLayout(null);
        
        setVisible(true);
    }
    public static void main(String[]args){
        new About();
    }
}
