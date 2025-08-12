package university.management.system;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;
import net.proteanit.sql.DbUtils;
public class ExaminationDetails extends JFrame implements ActionListener{
    JTextField search; 
    JButton Submit,cancel;
    JTable table;
    ExaminationDetails(){
        setSize(1000,475);
        setLocation(300,100);
        
         setLayout(null);
        
         getContentPane().setBackground(Color.white);
         
         JLabel heading = new JLabel("Check Result");
        heading.setBounds(80,15,400,50);
        heading.setFont(new Font("Tahoma",Font.BOLD,24));
        add(heading);
        
        search = new JTextField();
        search.setBounds(80,90,200,30);
        search.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(search);
        
        Submit = new JButton("Result");
        Submit.setBounds(300,90,120,30);
        Submit.setBackground(Color.black);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        Submit.setFont(new Font("serif",Font.BOLD,15));
        add(Submit);
        
        cancel = new JButton("Back");
        cancel.setBounds(440,90,120,30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("serif",Font.BOLD,15));
        add(cancel);
        
        table = new JTable();
        table.setFont(new Font("Tahoma",Font.PLAIN,16));
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,130,1000,300);
        add(jsp);
        
        try{
            conn c = new conn();
            ResultSet rs = c.s.executeQuery("select* from student");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){e.printStackTrace();}
        
        table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                int row= table.getSelectedRow();
               search.setText( table.getModel().getValueAt(row,2).toString());
            }
        });
        
        setVisible(true);
    }
    public  void actionPerformed(ActionEvent ae){
        if(ae.getSource()==Submit){
            setVisible(false);
            new Marks(search.getText());
            
        }else {
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new ExaminationDetails();
    }
}
