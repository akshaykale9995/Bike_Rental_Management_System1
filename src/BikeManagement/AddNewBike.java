
package BikeManagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class AddNewBike extends JFrame implements ActionListener
{
     JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
     JTextField tf1,tf2,tf3,tf4,tf5;
     Choice ch1,ch2,ch3,ch4,ch5;
     JButton bt1,bt2;
     JPanel p1,p2,p3;
     Font f,f1;
     
    AddNewBike()
    {
        super("Add New Bike Information");
        setSize(900,600);
        setLocation(50,10);
        
        f=new Font("Arial",Font.BOLD,18);
        f1=new Font("Arial",Font.BOLD,25);
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/addbike.png"));
        Image i1=img.getImage().getScaledInstance(490, 360,Image.SCALE_SMOOTH);
        ImageIcon img1=new ImageIcon(i1);
        l12=new JLabel(img1);
        
        l1=new JLabel("Add New Bike Details");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(Color.blue);
        l1.setFont(f1);
        
        l2=new JLabel("Brand Name");
        l3=new JLabel("Bike Model");
        l4=new JLabel("Bike Name");
        l5=new JLabel("Bike Seater");
        l6=new JLabel("Bike Engine");
        l7=new JLabel("Bike Category");
        l8=new JLabel("Bike Mileage");
        l9=new JLabel("Bike Side Mirror");
        l10=new JLabel("Bike No");
        l11=new JLabel("Rent Per Day(Rs)");
        
        l2.setForeground(Color.white);
        l3.setForeground(Color.white);
        l4.setForeground(Color.white);
        l5.setForeground(Color.white);
        l6.setForeground(Color.white);
        l7.setForeground(Color.white);
        l8.setForeground(Color.white);
        l9.setForeground(Color.white);
        l10.setForeground(Color.white);
        l11.setForeground(Color.white);
        
        l2.setFont(f);
        l3.setFont(f);
        l4.setFont(f);
        l5.setFont(f);
        l6.setFont(f);
        l7.setFont(f);
        l8.setFont(f);
        l9.setFont(f);
        l10.setFont(f);
        l11.setFont(f);
        
        tf1=new JTextField();
        tf2=new JTextField();
        tf3=new JTextField();
        tf4=new JTextField();
        tf5=new JTextField();
        
        tf1.setFont(f);
        tf2.setFont(f);
        tf3.setFont(f);
        tf4.setFont(f);
        tf5.setFont(f);
        
        ch1=new Choice();
        ch2=new Choice();
        ch3=new Choice();
        ch4=new Choice();
        ch5=new Choice();
        
        ch1.setFont(f);
        ch2.setFont(f);
        ch3.setFont(f);
        ch4.setFont(f);
        ch5.setFont(f);
        
        try
        {
            ConnectionClass obj= new ConnectionClass();
            String q="select brand_name from bikebrand";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                ch1.add(rest.getString("brand_name"));
            }
            rest.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        ch3.add("Single Seater");
        ch3.add("Double Seater");
        
        ch4.add("Petrol");
        //ch4.add("Diesel");
        ch4.add("Electric");
        
        ch5.add("Yes");
        ch5.add("No");
        
        bt1=new JButton("Add Bike");
        bt2=new JButton("Back");
        
        bt1.setBackground(Color.red);
        bt2.setBackground(Color.BLACK);
        
        bt1.setFont(f);
        bt2.setFont(f);
        
        bt1.setForeground(Color.WHITE);
        bt2.setForeground(Color.WHITE);
        
        bt1.addActionListener(this);
        bt2.addActionListener(this);
        
        p1=new JPanel();
        p1.setLayout(new GridLayout(1,1,10,10));
        p1.add(l1);
        
        p2=new JPanel();
        p2.setLayout(new GridLayout(11,2,10,10));
        p2.add(l2);
        p2.add(ch1);
        
        p2.add(l3);
        p2.add(ch2);
        
        p2.add(l4);
        p2.add(tf1);
        
        p2.add(l5);
        p2.add(ch3);
        
        p2.add(l6);
        p2.add(tf2);
        
        p2.add(l7);
        p2.add(ch4);
        
        p2.add(l8);
        p2.add(tf3);
        
        p2.add(l9);
        p2.add(ch5);
        
        p2.add(l10);
        p2.add(tf4);
        
        p2.add(l11);
        p2.add(tf5);
        
        p2.add(bt1);
        p2.add(bt2);
        
        p3=new JPanel();
        p3.setLayout(new GridLayout(1,1,10,10));
        p3.add(l12);
        p3.setBackground(new Color(48,62,82));
        p2.setBackground(new Color(48,62,82));
        p1.setBackground(new Color(48,62,82));
        
        setLayout(new BorderLayout(0,0));
        add(p1,"North");
        add(p2,"Center");
        add(p3,"West");
        
        ch1.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent arg0)
            {
                ch2.removeAll();
                try
                {
                    ConnectionClass obj= new ConnectionClass();
                    String brand_name= ch1.getSelectedItem();
                    String q1="select * from bikebrand where brand_name ='"+brand_name+"'";
                    ResultSet rs=obj.stm.executeQuery(q1);
                    while(rs.next())
                    {
                        ch2.add(rs.getString("bike_model"));
                        
                    }
                    
                }
                catch(Exception ex)
                {
                    ex.printStackTrace();
                }
            }
        });
        
    }
    public void actionPerformed(ActionEvent e)
   {
       if(e.getSource()==bt1)
       {
           String brand_name=ch1.getSelectedItem();
           String bike_model=ch2.getSelectedItem();
           String bikename=tf1.getText();
           String bikeseat=ch3.getSelectedItem();
           String bike_engine=tf2.getText();
           String bike_category=ch4.getSelectedItem();
           String bike_mileage=tf3.getText();
           String bike_mirror=ch5.getSelectedItem();
           String bike_no=tf4.getText();
           int rent=Integer.parseInt(tf5.getText());
           String bike_status="Available";
           
           try
           {
               ConnectionClass obj= new ConnectionClass();
               String q="insert into add_bike values ('"+bike_no+"','"+brand_name+"','"+bike_model+"','"+bikename+"','"+bikeseat+"','"+bike_engine+"','"+bike_category+"','"+bike_mileage+"','"+bike_mirror+"','"+rent+"','"+bike_status+"')";
               int aa=obj.stm.executeUpdate(q);
               if(aa==1)
               {
                      JOptionPane.showMessageDialog(null, "Bike details successfully added");
                   this.setVisible(false);
               }
               else
               {
                   JOptionPane.showMessageDialog(null, "Please fill all details carefully");
               }  
           }
           catch(Exception ee)
           {
               ee.printStackTrace();
           }
           
       }
       if(e.getSource()==bt2)
       {
           this.setVisible(false);
       }
   }
    
     public static void main(String [] args)
   {
       new  AddNewBike().setVisible(true);
   }

}
