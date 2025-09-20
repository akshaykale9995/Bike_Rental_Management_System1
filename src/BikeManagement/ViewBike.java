
package BikeManagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class ViewBike extends JFrame implements ActionListener
{
    String x[]={"Bike No","Brand Name","Bike Model","Bike Name","Bike Seat","Bike Engine","Bike Category","Bike Mielage","Bike Mirror","Bike Status"};
    JButton bt1;
    String y[][]=new String[20][10];
    int i=0,j=0;
    JTable t;
    JLabel l1,l2;
    JTextField tf1;
    JPanel p1,p2,p3;
    Font f,f1;
    
    ViewBike()
    {
        super("New Bike Information");
        setSize(1100,400);
        setLocation(180,160);
        
        f=new Font("MS UI Gothic",Font.BOLD,15);
        try
        {
            ConnectionClass obj=new ConnectionClass();
            String q="select * from add_bike";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                y[i][j++]=rest.getString("bikeno");
                y[i][j++]=rest.getString("brand_name");
                y[i][j++]=rest.getString("bike_model");
                y[i][j++]=rest.getString("bikename");
                y[i][j++]=rest.getString("bikeseat");
                y[i][j++]=rest.getString("bike_engine");
                y[i][j++]=rest.getString("bike_category");
                y[i][j++]=rest.getString("bike_mileage");
                y[i][j++]=rest.getString("bike_mirror");
                y[i][j++]=rest.getString("bike_status");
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
        
        f1=new Font("Arial",Font.BOLD,20);
        
        l1=new JLabel("Delete any Bike?");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(Color.YELLOW);
        l1.setFont(f1);
        
        l2=new JLabel("Type Bike No");
        l2.setForeground(Color.GRAY);
        l2.setFont(f1);
        
        tf1=new JTextField();
        tf1.setFont(f);
        
        bt1=new JButton("Delete Bike");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.red);
        bt1.setFont(f);
        bt1.addActionListener(this);
        
        p1=new JPanel();
        p1.setLayout(new GridLayout(1,1,10,10));
        p1.setBackground(Color.BLACK);
        p1.add(l1);
        
        p2=new JPanel();
        p2.setLayout(new GridLayout(1,3,10,10));
        p2.setBackground(Color.BLACK);
        p2.add(l2);
        p2.add(tf1);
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
        String bikename=tf1.getText();
        if(e1.getSource()==bt1)
       {
        if(bikename.isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Please fill the Bikename!");
        }
        else
        {
            try
            {
                ConnectionClass obj=new ConnectionClass();
                String q="delete from add_bike where bikeno='"+bikename+"'";
                int temp=obj.stm.executeUpdate(q);
                if(temp==1)
                {
                    JOptionPane.showMessageDialog(null, "Bike record successfully deleted.");
                    setVisible(true);
                }
                else
                {
                     JOptionPane.showMessageDialog(null, "Bike record does not match!");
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
       new ViewBike().setVisible(true);  
    }
}
