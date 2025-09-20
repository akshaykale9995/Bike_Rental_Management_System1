
package BikeManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewMaintenance extends JFrame implements ActionListener
{
   String x[]={"Bike ID","Insurance Expiry","RC Book","PUC Code","Last Service Date","Next Service Due"};
    String y[][]=new String[20][6];
    int i=0,j=0;
    JTable t;
    Font f,f1;
    JLabel l1,l2;
    JPanel p1,p2,p3;
    JTextField tf1;
    JButton b1;
    
    ViewMaintenance()
    {
        super("Maintenance Information");
        setSize(1000,400);
        setLocation(180,160);
        
        f=new Font("MS UI Gothic",Font.BOLD,15);
        try
        {
            ConnectionClass obj=new ConnectionClass();
            String q="select * from BikeMaintenance";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                y[i][j++]=rest.getString("bike_id");
                y[i][j++]=rest.getString("insurance_expiry");
                y[i][j++]=rest.getString("rc_book");
                y[i][j++]=rest.getString("puc_code");
                y[i][j++]=rest.getString("last_service_date");
                y[i][j++]=rest.getString("next_service_due");
                i++;
                j=0;
            }
            t=new JTable(y,x);
            t.setFont(f);
            t.setBackground(Color.BLACK);
            t.setForeground(Color.WHITE);
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        JScrollPane sp=new JScrollPane(t);
        
        f1=new Font("Lucida Fax",Font.BOLD,20);
        
        l1=new JLabel("Delete any maintenance Details?");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f1);
        l1.setForeground(Color.YELLOW);
        
        l2=new JLabel("Bike ID");
        l2.setFont(f1);
        l2.setForeground(Color.GRAY);
        
        p1=new JPanel();
        p1.setLayout(new GridLayout(1,1,10,10));
        p1.add(l1);
        
        tf1=new JTextField();
        tf1.setFont(f);
        
        b1=new JButton("Delete");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.red);
        b1.setFont(f);
        b1.addActionListener(this);
        
        p2=new JPanel();
        p2.setLayout(new GridLayout(1,3,10,10));
        p2.add(l2);
        p2.add(tf1);
        p2.add(b1);
        
        p3=new JPanel();
        p3.setLayout(new GridLayout(2,1,10,10));
        p3.add(p1);
        p3.add(p2);
        
        p1.setBackground(Color.BLACK);
        p2.setBackground(Color.BLACK);
        p3.setBackground(Color.BLACK);
        
        add(p3,"South");
        
        add(sp);
    }
     public void actionPerformed(ActionEvent e)
     {
         if(e.getSource()==b1)
         {
             String bike_id=tf1.getText();
             if(bike_id.isEmpty())
             {
                 JOptionPane.showMessageDialog(null, "Please fill Bike Id");
             }
             else
             {
                 try
                 {
                     ConnectionClass obj= new ConnectionClass();
                     String q="delete from BikeMaintenance where bike_id='"+bike_id+"'";
                     int res=obj.stm.executeUpdate(q);
                     if(res==1)
                     {
                         JOptionPane.showMessageDialog(null, "Bike maintenance details are deleted."); 
                         setVisible(false);
                     }
                     else
                     {
                          JOptionPane.showMessageDialog(null, "Bike maintenance details are not match !"); 
                     }
                 }
                 catch(Exception ex)
                 {
                     ex.printStackTrace();
                 }
             }
         }
     }
    public static void main(String [] args)
    {
        new ViewMaintenance().setVisible(true);
    }
}

