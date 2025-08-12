package university.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
public class UpdateTeacher extends JFrame implements ActionListener {
    JTextField tfaddress,tffphone,tfemail,tfcource,tfbranch;
    JLabel labelrollno;
    JButton Submit,cancel;
    Choice crollno;
    
    UpdateTeacher(){
        setSize(900,650);
        setLocation(350,50);
        setLayout(null);
        JLabel heading = new JLabel("Update Teacher Details");
        heading.setBounds(50,10,500,50);
        heading.setFont(new Font("Tahoma",Font.ITALIC,35));
        add(heading);
        
        JLabel lblrollnumber = new JLabel("select by Employe Id");
        lblrollnumber.setBounds(50,100,200,20);
         lblrollnumber.setFont(new Font("srif",Font.PLAIN,20));
        add(lblrollnumber);
        
        crollno = new Choice();
        crollno.setBounds(250,100,200,20);
        add(crollno);
        
        try{
            conn c= new conn();
            ResultSet rs = c.s.executeQuery("select * from teacher");
            while(rs.next()){
                crollno.add(rs.getString("rollno"));
            }
        }catch(Exception e){e.printStackTrace();}
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("srif",Font.BOLD,20));
        add(lblname);
        
        JLabel labelname  = new JLabel();
        labelname.setBounds(200,150,150,30);
        labelname.setFont(new Font("Tohma",Font.PLAIN,18));
        add(labelname);
        
        JLabel lbfname = new JLabel("Father's Name");
        lbfname.setBounds(400,150,200,30);
        lbfname.setFont(new Font("srif",Font.BOLD,20));
        add(lbfname);
        
        JLabel labelfname  = new JLabel();
        labelfname.setBounds(600,150,150,30);
        labelfname.setFont(new Font("Tohma",Font.PLAIN,18));
        add(labelfname);
        
        JLabel lblrollno = new JLabel("Emplyee Id");
        lblrollno.setBounds(50,200,200,30);
        lblrollno.setFont(new Font("srif",Font.BOLD,20));
        add(lblrollno);
        
        labelrollno = new JLabel();
         labelrollno.setBounds(200,200,200,30);
        labelrollno.setFont(new Font("Tohma",Font.PLAIN,18));
        add( labelrollno);
        
        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400,200,200,30);
        lbldob.setFont(new Font("srif",Font.BOLD,20));
        add(lbldob);
        
        JLabel labeldob = new JLabel();
        labeldob.setBounds(600,200,150,30);
        labeldob.setFont(new Font("Tohma",Font.PLAIN,18));
        add(labeldob);
        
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
        
        JLabel labelx = new JLabel();
        labelx.setBounds(600,300,150,30);
        labelx.setFont(new Font("Tohma",Font.PLAIN,18));
        add(labelx);
        
        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(50,350,200,30);
        lblxii.setFont(new Font("srif",Font.BOLD,20));
        add(lblxii);
        
        JLabel labelxii = new JLabel();
        labelxii.setBounds(200,350,150,30);
        labelxii.setFont(new Font("Tohma",Font.PLAIN,18));
        add(labelxii);
        
        JLabel lbladhar = new JLabel("Aadhar Number");
        lbladhar.setBounds(400,350,200,30);
        lbladhar.setFont(new Font("srif",Font.BOLD,20));
        add(lbladhar);
        
        JLabel labelaadhar = new JLabel();
        labelaadhar.setBounds(600,350,150,30);
        labelaadhar.setFont(new Font("Tohma",Font.PLAIN,18));
        add(labelaadhar);
        
         JLabel lblcource = new JLabel("Education");
       lblcource.setBounds(50,400,200,30);
        lblcource.setFont(new Font("srif",Font.BOLD,20));
        add(lblcource);
        
       
         tfcource = new JTextField();
         tfcource.setBounds(200,400,150,30);
        add(tfcource);
        
        JLabel lblbranch = new JLabel("Department");
        lblbranch.setBounds(400,400,200,30);
        lblbranch.setFont(new Font("srif",Font.BOLD,20));
        add(lblbranch);
        
        
         tfbranch= new JTextField();
         tfbranch.setBounds(600,400,150,30);
        add(tfbranch);
        
        try{
            conn  c = new conn();
            String query= "select * from teacher where rollno='"+crollno.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()){
            labelname.setText(rs.getString("name"));
            labelfname.setText(rs.getString("fname"));
            labeldob.setText(rs.getString("dob"));
            tfaddress.setText(rs.getString("address"));
            tffphone.setText(rs.getString("phone"));
            tfemail.setText(rs.getString("email"));
            labelx.setText(rs.getString("class_x"));
            labelxii.setText(rs.getString("class_xii"));
            labelaadhar.setText(rs.getString("adhar"));
            labelrollno.setText(rs.getString("rollno"));
            tfcource.setText(rs.getString("cource"));
            tfbranch.setText(rs.getString("branch"));
        }
           }catch(Exception e){e.printStackTrace();}
        
        crollno.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                try{
                    conn  c = new conn();
                    String query= "select * from teacher where rollno='"+crollno.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while(rs.next()){
                    labelname.setText(rs.getString("name"));
                    labelfname.setText(rs.getString("fname"));
                    labeldob.setText(rs.getString("dob"));
                    tfaddress.setText(rs.getString("address"));
                    tffphone.setText(rs.getString("phone"));
                    tfemail.setText(rs.getString("email"));
                    labelx.setText(rs.getString("class_x"));
                    labelxii.setText(rs.getString("class_xii"));
                    labelaadhar.setText(rs.getString("adhar"));
                    labelrollno.setText(rs.getString("rollno"));
                    tfcource.setText(rs.getString("cource"));
                    tfbranch.setText(rs.getString("branch"));
                }
                   }catch(Exception e){e.printStackTrace();}
            }
        });
        
         Submit = new JButton("Update");
        Submit.setBounds(250,500,120,30);
        Submit.setBackground(Color.black);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        Submit.setFont(new Font("serif",Font.BOLD,15));
        add(Submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(450,500,120,30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("serif",Font.BOLD,15));
        add(cancel);

        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==Submit){
            
              String rollno = labelrollno.getText();
                String address = tfaddress.getText();
                String phone = tffphone.getText();
                 String email = tfemail.getText();
                  String course =tfcource.getText();
                   String branch = tfbranch.getText();
                   
                   try{
                      String query= "update teacher set address = '"+address+"',phone = '"+phone+"',email = '"+email+"',cource='"+course+"',branch='"+branch+"'where rollno= '"+rollno+"'";
                      
                      conn con = new conn();
                      con.s.executeUpdate(query);
                      
                      JOptionPane.showMessageDialog(null,"teacher Details updated Successfully");
                      setVisible(false);
                   }catch(Exception e){ e.printStackTrace();}
                   
        }else{
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new UpdateTeacher();
    }
}

