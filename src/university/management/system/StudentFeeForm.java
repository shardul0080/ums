package university.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class StudentFeeForm extends JFrame implements ActionListener{
    Choice crollno;
    JComboBox cbcourse,cbbranch,cbsemester;
    JLabel labeltotal;
    JButton cancel,Submit,back;
    StudentFeeForm(){
        setSize(900,500);
        setLocation(300,100);
         setLayout(null);
         
         
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/fee.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,50,500,300);
        add(image);
        
         JLabel lblrollnumber = new JLabel("Select by Roll No");
        lblrollnumber.setBounds(40,60,150,20);
         lblrollnumber.setFont(new Font("Tohma",Font.BOLD,16));
        add(lblrollnumber);
        
        crollno = new Choice();
        crollno.setBounds(200,60,150,20);
        add(crollno);
        
        try{
            conn c= new conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            while(rs.next()){
                crollno.add(rs.getString("rollno"));
            }
        }catch(Exception e){e.printStackTrace();}
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(40,100,150,20);
        lblname.setFont(new Font("Tohma",Font.BOLD,16));
        add(lblname);
        
        JLabel labelname  = new JLabel();
        labelname.setBounds(200,100,150,20);
        labelname.setFont(new Font("Tohma",Font.PLAIN,16));
        add(labelname);
        
        JLabel lbfname = new JLabel("Father's Name");
        lbfname.setBounds(40,140,150,20);
        lbfname.setFont(new Font("Tohma",Font.BOLD,20));
        add(lbfname);
        
        JLabel labelfname  = new JLabel();
        labelfname.setBounds(200,140,150,20);
        labelfname.setFont(new Font("Tohma",Font.PLAIN,16));
        add(labelfname);

        try{
            conn  c = new conn();
            String query= "select * from Student where rollno='"+crollno.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()){
            labelname.setText(rs.getString("name"));
            labelfname.setText(rs.getString("fname"));
        }
           }catch(Exception e){e.printStackTrace();}
        
        
        crollno.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                try{
                    conn  c = new conn();
                    String query= "select * from Student where rollno='"+crollno.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while(rs.next()){
                    labelname.setText(rs.getString("name"));
                    labelfname.setText(rs.getString("fname")); 
                }
                   }catch(Exception e){e.printStackTrace();}
            }
        });
        
        
        JLabel lblcource = new JLabel("Course");
       lblcource.setBounds(40,180,150,20);
        lblcource.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblcource);
        
        String course[]= {"Btech","BBA","bca","Mca","MBA","bsc","Mcom","Msc","HM","MA"};
         cbcourse= new JComboBox(course);
         cbcourse.setBounds(200,180,150,20);
         cbcourse.setBackground(Color.white);
        add(cbcourse);
        
        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(40,220,150,20);
        lblbranch.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblbranch);
        
        String branch[]= {"Computer Science","Electronics","Mechanical","Civil","IT","Polly","HM","Mdical","Pharmacy"};
         cbbranch= new JComboBox(branch);
         cbbranch.setBounds(200,220,150,20);
         cbbranch.setBackground(Color.white);
        add(cbbranch);
        
        JLabel lblsemester = new JLabel("Semester");
        lblsemester.setBounds(40,260,150,20);
        lblsemester.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblsemester);
        
        String semester[]={"Semester1","Semester2","Semester3","Semester4","semester5","Semester6","Semester7","Semester8"};
        cbsemester = new JComboBox(semester);
        cbsemester.setBounds(200,260,150,20);
        cbsemester.setBackground(Color.white);
        add(cbsemester);
        
        JLabel lbltotal = new JLabel("Total Fees");
        lbltotal.setBounds(40,300,150,20);
        lbltotal.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lbltotal);
        labeltotal = new JLabel();
        labeltotal.setBounds(200,300,150,20);
        labeltotal.setFont(new Font("Tahoma",Font.PLAIN,16));
        add(labeltotal);
        
         Submit = new JButton("Update");
        Submit.setBounds(30,380,100,25);
        Submit.setBackground(Color.black);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        Submit.setFont(new Font("serif",Font.BOLD,15));
        add(Submit);
        
        cancel = new JButton("Pay Fee");
        cancel.setBounds(150,380,100,25);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("serif",Font.BOLD,15));
        add(cancel);
        
        back = new JButton("Back");
        back.setBounds(270,380,100,25);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        back.setFont(new Font("serif",Font.BOLD,15));
        add(back);
        
        
        setVisible(true);
    }
    
    public void actionPerformed (ActionEvent ae){
        if(ae.getSource()==Submit){
            String course = (String) cbcourse.getSelectedItem();
             String semester = (String) cbsemester.getSelectedItem();
             try{
                 conn c = new conn();
                 ResultSet rs = c.s.executeQuery("select * from fee where course = '"+course+"'");
                 while(rs.next()){
                     labeltotal.setText(rs.getString(semester));
                 }
             }catch(Exception e ){e.printStackTrace();}
        }else if(ae.getSource()==cancel){
            String rollno= crollno.getSelectedItem();
            String course=(String) cbcourse.getSelectedItem();
             String semester = (String) cbsemester.getSelectedItem();
             String branch= (String) cbbranch.getSelectedItem();
             String total= labeltotal.getText();
             try{
                 conn c = new conn();
                 
                 String query = "insert into collagefee values('"+rollno+"','"+course+"','"+branch+"','"+semester+"','"+total+"')";
                 c.s.executeUpdate(query);
                 JOptionPane.showMessageDialog(null,"college fee submited"); 
                 setVisible(false);
             }catch(Exception e ){e.printStackTrace();}
        }else {
            setVisible(false);
        }
    }
    
    public static void main(String[]args){
         new StudentFeeForm();
    }
}
