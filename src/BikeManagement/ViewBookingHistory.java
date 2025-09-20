
package BikeManagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class ViewBookingHistory extends JFrame implements ActionListener
{
    String x[]={"Booking ID","Customer Username","Brand Name","Bike Model","Bike No","Bike Name","Bike Category","Bike Mielage","Bike Rent","Total Days","Booking Date","Status"};
    JButton bt1;
    String y[][]=new String[20][12];
    int i=0,j=0;
    JTable t;
    JLabel l1,l2,l3;
    JTextField tf1,tf2;
    JPanel p1,p2,p3;
    Font f,f1;
    
    ViewBookingHistory()
    {
         super("View Booking Information");
        setSize(1100,400);
        setLocation(180,160);
        
        f=new Font("MS UI Gothic",Font.BOLD,15);
        try
        {
            ConnectionClass obj=new ConnectionClass();
            String q="select * from bike_booking";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                y[i][j++]=rest.getString("booking_id");
                y[i][j++]=rest.getString("customer_username");
                y[i][j++]=rest.getString("brand_name");
                y[i][j++]=rest.getString("bike_model");
                y[i][j++]=rest.getString("bikeno");
                y[i][j++]=rest.getString("bikename");
                y[i][j++]=rest.getString("bike_category");
                y[i][j++]=rest.getString("bike_mileage");
                y[i][j++]=rest.getString("bike_rent");
                y[i][j++]=rest.getString("total_days");
                y[i][j++]=rest.getString("booking_date");
                y[i][j++]=rest.getString("booking_status");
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
        sp.setFont(f1);
        
        f1=new Font("Arial",Font.BOLD,20);
        
        l1=new JLabel("Cancel Status of any Bike?");
        l1.setForeground(Color.YELLOW);
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f1);
        
        l2=new JLabel("Type Booking ID");
        l2.setFont(f1);
        l2.setForeground(Color.GRAY);
        
        l3=new JLabel("Type Bike No");
        l3.setFont(f1);
        l3.setForeground(Color.GRAY);
        
        tf1=new JTextField();
        tf1.setFont(f);
        
        tf2=new JTextField();
        tf2.setFont(f);
        
        bt1=new JButton("Change Status");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.red);
        bt1.setFont(f);
        bt1.addActionListener(this);
        
        p1=new JPanel();
        p1.setLayout(new GridLayout(1,1,10,10));
        p1.setBackground(Color.BLACK);
        p1.add(l1);
        
        p2=new JPanel();
        p2.setLayout(new GridLayout(1,5,10,10));
        p2.setBackground(Color.BLACK);
        p2.add(l2);
        p2.add(tf1);
        p2.add(l3);
        p2.add(tf2);
        p2.add(bt1);
        
        p3=new JPanel();
        p3.setLayout(new GridLayout(2,1,10,10));
        p3.setBackground(Color.BLACK);
        p3.add(p1);
        p3.add(p2);
        
        add(p3,"South");
        add(sp);
    }
    public void actionPerformed(ActionEvent e1)
    {
         if(e1.getSource()==bt1)
         {
             String booking_id=tf1.getText();
             String bike_no=tf2.getText();
             
             if(booking_id.isEmpty() || bike_no.isEmpty())
             {
                  JOptionPane.showMessageDialog(null, "Please fill the Bike Number or Booking ID");
             }
             else
             {
                 try
                 {
                     ConnectionClass obj=new ConnectionClass();
                     String q="update bike_booking set booking_status='Cancel' where booking_id='"+booking_id+"'";
                     int aa=obj.stm.executeUpdate(q);
                     if(aa==1)
                     {
                         JOptionPane.showMessageDialog(null, "Bike successfully Cancel!");
                         String q1="update add_bike set bike_status='Available' where bikeno='"+bike_no+"'";
                         obj.stm.executeUpdate(q1);
                         this.setVisible(false);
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
       new ViewBookingHistory().setVisible(true);  
    }
}
