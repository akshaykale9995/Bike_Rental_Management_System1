
package BikeManagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class CheckBill extends JFrame implements ActionListener
{
    JLabel l1,l2;
    JButton bt1,bt2;
    JTextArea ta;
    Choice ch1,ch2;
    JPanel p1;
    Font f;
    String q;
    
    CheckBill()
    {
        super("Generate Bill");
        setSize(500,500);
        setLocation(100,100);
        setResizable(false);
        
        f=new Font("MS UI Gothic",Font.BOLD,16);
        
        l1=new JLabel("Customer Username");
        l2=new JLabel("Booking Id");
        l1.setFont(f);
        l2.setFont(f);
        
        ch1=new Choice();
        ch2=new Choice();
        
         try
         {
            ConnectionClass obj=new ConnectionClass();
            q="select distinct customer_username from bike_booking";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                ch1.add(rest.getString("customer_username"));
            }
         }
         catch(Exception ex)
         {
            ex.printStackTrace();
         }
         
         ch1.setFont(f);
         ch2.setFont(f);
         
         bt1=new JButton("Show");
         bt2=new JButton("Print Pdf");
         
         bt1.setBackground(Color.BLACK);
         bt2.setBackground(Color.BLACK);
         bt1.setForeground(Color.WHITE);
         bt2.setForeground(Color.WHITE);
         
         bt1.setFont(f);
         bt2.setFont(f);
         
         bt1.addActionListener(this);
         bt2.addActionListener(this);
         
         ta=new JTextArea();
         JScrollPane sp=new JScrollPane(ta);
         ta.setFont(f);
         ta.setEditable(false);
         
         p1=new JPanel();
         p1.setLayout(new GridLayout(3,2,10,10));
         p1.add(l1);
         p1.add(ch1);
         p1.add(l2);
         p1.add(ch2);
         p1.add(bt1);
         p1.add(bt2);
         
         setLayout(new BorderLayout());
         add(sp,"Center");
         add(p1,"South");
         
         ch1.addMouseListener(new MouseAdapter()
         {
             @Override
             public void mouseClicked(MouseEvent arg0)
             {
                 ch2.removeAll();
                 try
                 {
                     ConnectionClass obj=new ConnectionClass(); 
                     String c_username=ch1.getSelectedItem();
                     String q1="select distinct booking_id from bike_booking where customer_username='"+c_username+"'";
                     ResultSet rest1=obj.stm.executeQuery(q1);
                     while(rest1.next())
                     {
                         ch2.add(rest1.getString("booking_id"));
                     }
                 }
                 catch(Exception e)
                 {
                     e.printStackTrace();
                 }
             }
         });
         
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==bt1)
        {
            ta.setText("---------------------Bike Booking Bill----------------------");
            try
            {
                ConnectionClass obj=new ConnectionClass(); 
                String user_name=ch1.getSelectedItem();
                String booking_id=ch2.getSelectedItem();
                String q3="select * from bike_booking where customer_username='"+user_name+"' and booking_id='"+booking_id+"'";
                ResultSet rest2=obj.stm.executeQuery(q3);
                while(rest2.next())
                {
                    ta.append("\n\n Customer Name : "+rest2.getString("customer_name"));
                    ta.append("\n\n Customer Phone : "+rest2.getString("customer_phone"));
                    ta.append("\n------------------------------------------------------\n");
                    
                    ta.append("\n\n Bike Brand Name : "+rest2.getString("brand_name"));
                    ta.append("\n\n Bike Brand Model : "+rest2.getString("bike_model"));
                    ta.append("\n\n Bike Number : "+rest2.getString("bikeno"));
                    ta.append("\n\n Bike Name : "+rest2.getString("bikename"));
                    ta.append("\n------------------------------------------------------\n");
                    
                    ta.append("\n\n Total Days : "+rest2.getString("total_days"));
                    ta.append("\n\n Booking Date : "+rest2.getString("booking_date"));
                    
                    ta.append("\n------------------------------------------------------\n");
                    
                    float gross_payment=Float.parseFloat(rest2.getString("bike_rent"));
                    double tax=(gross_payment*2.1)/100;
                    ta.append("\n Gross Payment : "+gross_payment+" Rs");
                    double total_payment=gross_payment+tax;
                    
                    ta.append("\n Tax : "+tax);
                    ta.append("\n Total Payment : "+total_payment);
                }
            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }
        }
        if(e.getSource()==bt2)
        {
            try
            {
                ta.print();
            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }
        }
    }
    public static void main(String [] args)
    {
       new CheckBill().setVisible(true);  
    }
}
