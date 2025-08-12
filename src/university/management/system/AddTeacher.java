package university.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class AddTeacher extends JFrame implements ActionListener {
    JTextField tfname,tffname,tfaddress,tffphone,tfemail,tfx,tfxi,tfadhar;
    JLabel labelrollno;
    JDateChooser dcdob;
    JComboBox cbcourse,cbbranch;
    JButton Submit,cancel;
    Random ran= new Random();
    long first4= Math.abs((ran.nextLong()%9000l)+1000l);
    
    AddTeacher(){
        setSize(900,700);
        setLocation(350,50);
        setLayout(null);
        JLabel heading = new JLabel("New Teacher Details");
        heading.setBounds(310,30,500,50);
        heading.setFont(new Font("srif",Font.BOLD,30));
        add(heading);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("srif",Font.BOLD,20));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(200,150,150,30);
        add(tfname);
        
        JLabel lbfname = new JLabel("Father's Name");
        lbfname.setBounds(400,150,200,30);
        lbfname.setFont(new Font("srif",Font.BOLD,20));
        add(lbfname);
        
        tffname = new JTextField();
        tffname.setBounds(600,150,150,30);
        add(tffname);
        
        JLabel lblrollno = new JLabel("Employ Id");
        lblrollno.setBounds(50,200,200,30);
        lblrollno.setFont(new Font("srif",Font.BOLD,20));
        add(lblrollno);
        
        labelrollno = new JLabel("1111"+first4);
         labelrollno.setBounds(200,200,200,30);
        labelrollno.setFont(new Font("srif",Font.BOLD,20));
        add( labelrollno);
        
        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400,200,200,30);
        lbldob.setFont(new Font("srif",Font.BOLD,20));
        add(lbldob);
        
        dcdob = new JDateChooser();
        dcdob.setBounds(600,200,150,30);
        add(dcdob);
        
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(50,250,200,30);
        lbladdress.setFont(new Font("srif",Font.BOLD,20));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200,250,150,30);
        add( tfaddress);
        
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(400,250,200,30);
        lblphone.setFont(new Font("srif",Font.BOLD,20));
        add(lblphone);
        
        tffphone = new JTextField();
        tffphone.setBounds(600,250,150,30);
        add(tffphone);
        
        JLabel lblemail = new JLabel("Email Id");
        lblemail.setBounds(50,300,200,30);
        lblemail.setFont(new Font("srif",Font.BOLD,20));
        add(lblemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200,300,150,30);
        add( tfemail);
        
        JLabel lblx = new JLabel("Class x (%)");
        lblx.setBounds(400,300,200,30);
        lblx.setFont(new Font("srif",Font.BOLD,20));
        add(lblx);
        
        tfx= new JTextField();
        tfx.setBounds(600,300,150,30);
        add(tfx);
        
        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(50,350,200,30);
        lblxii.setFont(new Font("srif",Font.BOLD,20));
        add(lblxii);
        
        tfxi = new JTextField();
        tfxi.setBounds(200,350,150,30);
        add( tfxi);
        
        JLabel lbladhar = new JLabel("Aadhar Number");
        lbladhar.setBounds(400,350,200,30);
        lbladhar.setFont(new Font("srif",Font.BOLD,20));
        add(lbladhar);
        
        tfadhar= new JTextField();
        tfadhar.setBounds(600,350,150,30);
        add(tfadhar);
        
         JLabel lblcource = new JLabel("Qalification");
       lblcource.setBounds(50,400,200,30);
        lblcource.setFont(new Font("srif",Font.BOLD,20));
        add(lblcource);
        
        String course[]= {"B.Tech","BBA","BCA","MCA","MBA","B.SC","MCOM","M.SC","BA","MA"};
         cbcourse= new JComboBox(course);
         cbcourse.setBounds(200,400,150,30);
         cbcourse.setBackground(Color.white);
        add(cbcourse);
        
        JLabel lblbranch = new JLabel("Department");
        lblbranch.setBounds(400,400,200,30);
        lblbranch.setFont(new Font("srif",Font.BOLD,20));
        add(lblbranch);
        
        String branch[]= {"Computer Science","Electronics","Mechanical","Civil","IT","Polly","HM","Mdical","Pharmacy"};
         cbbranch= new JComboBox(branch);
         cbbranch.setBounds(600,400,150,30);
         cbbranch.setBackground(Color.white);
        add(cbbranch);
        
         Submit = new JButton("Submit");
        Submit.setBounds(250,550,120,30);
        Submit.setBackground(Color.black);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        Submit.setFont(new Font("serif",Font.BOLD,15));
        add(Submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(450,550,120,30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("serif",Font.BOLD,15));
        add(cancel);

        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==Submit){
            String name = tfname.getText();
             String fname = tffname.getText();
              String rollno = labelrollno.getText();
               String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
                String address = tfaddress.getText();
                String phone = tffphone.getText();
                 String email = tfemail.getText();
                  String x = tfx.getText();
                  String xii = tfxi.getText();
                  String adhar = tfadhar.getText();
                  String course = (String)cbcourse.getSelectedItem();
                   String branch = (String)cbbranch.getSelectedItem();
                   
                   try{
                      String query= "insert into teacher values('"+name+"','"+fname+"','"+rollno+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+xii+"','"+adhar+"','"+course+"','"+branch+"')";
                      conn con = new conn();
                      con.s.executeUpdate(query);
                      
                      JOptionPane.showMessageDialog(null,"Teacher Details Inserted Successfully");
                      setVisible(false);
                   }catch(Exception e){ e.printStackTrace();}
                   
        }else{
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new AddTeacher();
    }
}

