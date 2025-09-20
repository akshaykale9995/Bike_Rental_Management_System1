
package BikeManagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;
import java.util.Date;

public class AddNewBooking extends JFrame implements ActionListener
{
     Font f,f1;
     Choice ch1,ch2,ch3,ch4,ch5;
     JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16;
     JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9;
     JButton bt1,bt2;
     JPanel p1,p2,p3;
    
    AddNewBooking()
    {
        super("Add New Bike Booking");
        setSize(1000,640);
        setLocation(130,40);
        setResizable(false);
        
        f=new Font("Arial",Font.BOLD,16);
        f1=new Font("Arial",Font.BOLD,25);
        
        ch1=new Choice();
        ch2=new Choice();
        ch3=new Choice();
        ch4=new Choice();
        ch5=new Choice();
        
        try
        {
            ConnectionClass obj= new ConnectionClass();
            String q="select username from user";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                ch1.add(rest.getString("username"));
            }
            rest.close();
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        
        try
        {
            ConnectionClass obj1= new ConnectionClass();
            String q="select  brand_name from  add_bike";
            ResultSet rest=obj1.stm.executeQuery(q);
            while(rest.next())
            {
                ch2.add(rest.getString("brand_name"));
            }
            rest.close();
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        
        ch5.add("1");
        ch5.add("2");
        ch5.add("3");
        ch5.add("4");
        ch5.add("5");
        
        ch1.setFont(f);
        ch2.setFont(f);
        ch3.setFont(f);
        ch4.setFont(f);
        ch5.setFont(f);
        
        l1=new JLabel("Add New Bike Booking");
        l1.setForeground(Color.YELLOW);
        l1.setHorizontalAlignment(JLabel.CENTER);
        
        l1.setFont(f1);
        
        l2=new JLabel("Customer Username");
        l3=new JLabel("Customer Name");
        l4=new JLabel("Customer Phone");
        l5=new JLabel("Brand Name");
        l6=new JLabel("Bike Model");
        l7=new JLabel("Bike No");
        l8=new JLabel("Bike Name");
        l9=new JLabel("Bike Seater");
        l10=new JLabel("Bike Engine");
        l11=new JLabel("Bike Category");
        l12=new JLabel("Bike Mileage");
        l13=new JLabel("Bike Side Mirror");
        l14=new JLabel("Bike Price Per Day");
        l15=new JLabel("How Many Days?");
        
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
        l12.setForeground(Color.white);
        l13.setForeground(Color.white);
        l14.setForeground(Color.white);
        l15.setForeground(Color.white);
        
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
        l12.setFont(f);
        l13.setFont(f);
        l14.setFont(f);
        l15.setFont(f);
        
        tf1=new JTextField();
        tf2=new JTextField();
        tf3=new JTextField();
        tf4=new JTextField();
        tf5=new JTextField();
        tf6=new JTextField();
        tf7=new JTextField();
        tf8=new JTextField();
        tf9=new JTextField();
        
        tf1.setFont(f);
        tf2.setFont(f);
        tf3.setFont(f);
        tf4.setFont(f);
        tf5.setFont(f);
        tf6.setFont(f);
        tf7.setFont(f);
        tf8.setFont(f);
        tf9.setFont(f);
        
        tf1.setEditable(false);
        tf2.setEditable(false);
        tf3.setEditable(false);
        tf4.setEditable(false);
        tf5.setEditable(false);
        tf6.setEditable(false);
        tf7.setEditable(false);
        tf8.setEditable(false);
        tf9.setEditable(false);
        
        bt1=new JButton("Add Bike");
        bt2=new JButton("Back");
        
        bt1.setBackground(Color.YELLOW);
        bt2.setBackground(Color.BLACK);
        
        bt1.setForeground(Color.BLACK);
        bt2.setForeground(Color.white);
        
        bt1.setFont(f);
        bt2.setFont(f);
        
        bt1.addActionListener(this);
        bt2.addActionListener(this);
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/booking1.png"));
        Image i1=img.getImage().getScaledInstance(550, 420,Image.SCALE_SMOOTH);
        ImageIcon img1=new ImageIcon(i1);
        l16=new JLabel(img1);
        
        p1=new JPanel();
        p1.setLayout(new GridLayout(1,1,10,10));
        p1.add(l1);
        
        
        p2=new JPanel();
        p2.setLayout(new GridLayout(1,1,10,10));
        p2.add(l16);
        
        p3=new JPanel();
        p3.setLayout(new GridLayout(15,2,10,10));
        p3.add(l2);
        p3.add(ch1);
        
        p3.add(l3);
        p3.add(tf1);
        
        p3.add(l4);
        p3.add(tf2);
        
        p3.add(l5);
        p3.add(ch2);
        
        p3.add(l6);
        p3.add(ch3);
        
        p3.add(l7);
        p3.add(ch4);
        
        p3.add(l8);
        p3.add(tf3);
        
        p3.add(l9);
        p3.add(tf4);
        
        p3.add(l10);
        p3.add(tf5);
        
        p3.add(l11);
        p3.add(tf6);
        
        p3.add(l12);
        p3.add(tf7);
        
        p3.add(l13);
        p3.add(tf8);
        
        p3.add(l14);
        p3.add(tf9);
        
        p3.add(l15);
        p3.add(ch5);
        
        p3.add(bt1);
        p3.add(bt2);
        
        p3.setBackground(new Color(39,41,46));
        p2.setBackground(new Color(39,41,46));
        p1.setBackground(new Color(39,41,46));
        
        setLayout(new BorderLayout(0,0));
        add(p1,"North");
        add(p2,"West");
        add(p3,"Center");
        
        ch1.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent arg0)
            {
                try
                {
                    ConnectionClass obj= new ConnectionClass();
                    String username= ch1.getSelectedItem();
                    String q1="select name,phone from user where username ='"+username+"'";
                    ResultSet rs=obj.stm.executeQuery(q1);
                    while(rs.next())
                    {
                        tf1.setText(rs.getString("name"));
                        tf2.setText(rs.getString("phone"));
                    }
                    
                }
                catch(Exception ex)
                {
                    ex.printStackTrace();
                }
            }
        });
        
        ch2.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent arg0)
            {
                ch3.removeAll();
                try
                {
                    ConnectionClass obj= new ConnectionClass();
                    String brand_name= ch2.getSelectedItem();
                    String q1="select bike_model from add_bike where brand_name ='"+brand_name+"'";
                    ResultSet rs=obj.stm.executeQuery(q1);
                    while(rs.next())
                    {
                        ch3.add(rs.getString("bike_model"));
                        
                    }
                    
                }
                catch(Exception ex)
                {
                    ex.printStackTrace();
                }
            }
        });
        
        ch3.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent arg0)
            {
                ch4.removeAll();
                try
                {
                    ConnectionClass obj= new ConnectionClass();
                    String bikemodel= ch3.getSelectedItem();
                    String q1="select bikeno from add_bike where bike_model ='"+bikemodel+"' and bike_status='Available'";
                    ResultSet rs=obj.stm.executeQuery(q1);
                    while(rs.next())
                    {
                        ch4.add(rs.getString("bikeno"));
                        
                    }
                    
                }
                catch(Exception ex)
                {
                    ex.printStackTrace();
                }
            }
        });
        
        ch4.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent arg0)
            {
                try
                {
                    ConnectionClass obj= new ConnectionClass();
                    String bike_no= ch4.getSelectedItem();
                    String bmodel= ch3.getSelectedItem();
                    String bname= ch2.getSelectedItem();
                    String q1="select * from add_bike where brand_name='"+bname+"' and bike_model ='"+bmodel+"' and  bikeno='"+bike_no+"'";
                    ResultSet rs=obj.stm.executeQuery(q1);
                    while(rs.next())
                    {
                        tf3.setText(rs.getString("bikename"));
                        tf4.setText(rs.getString("bikeseat"));
                        tf5.setText(rs.getString("bike_engine"));
                        tf6.setText(rs.getString("bike_category"));
                        tf7.setText(rs.getString("bike_mileage"));
                        tf8.setText(rs.getString("bike_mirror"));
                        tf9.setText(rs.getString("rent"));
                        
                    }
                    
                }
                catch(Exception ex)
                {
                    ex.printStackTrace();
                }
            }
        });
    }
    
    public void actionPerformed(ActionEvent e1)
    {
       if(e1.getSource()==bt1)
       {
           String username=ch1.getSelectedItem();
           String name=tf1.getText();
           String phone=tf2.getText();
           String brandname=ch2.getSelectedItem();
           String brandmodel=ch3.getSelectedItem();
           String bikeno=ch4.getSelectedItem();
           String bikename=tf3.getText();
           String bikeseat=tf4.getText();
           String bike_engine=tf5.getText();
           String bike_category=tf6.getText();
           String bike_mileage=tf7.getText();
           String bike_mirror=tf8.getText();
           int days_count=Integer.parseInt(ch5.getSelectedItem());
           int bike_price=days_count*(Integer.parseInt(tf9.getText()));
           String booking_status="Booked";
           Random r =new Random();
           String booking_id=""+Math.abs(r.nextInt() % 100000);
           Date d=new Date();
           
           try
           {
              ConnectionClass obj3 = new ConnectionClass();
              String q="insert into bike_booking values ('"+booking_id+"','"+username+"','"+name+"','"+phone+"','"+brandname+"','"+brandmodel+"','"+bikeno+"','"+bikename+"','"+bikeseat+"','"+bike_engine+"','"+bike_category+"','"+bike_mileage+"','"+bike_mirror+"','"+bike_price+"','"+days_count+"','"+d+"','"+booking_status+"')";
              int aa = obj3.stm.executeUpdate(q);
              if(aa==1)
              {
              
                      JOptionPane.showMessageDialog(null, "Bike successfully Booked");
                      String q1="update add_bike set bike_status='Booked' where bikeno='"+bikeno+"'";
                      obj3.stm.executeUpdate(q1);
                      this.setVisible(false);
               }
               else
               {
                   JOptionPane.showMessageDialog(null, "Please fill all details carefully");
                   
               } 
           }
           catch(Exception e)
           {
               e.printStackTrace();
           }
           
       }
       if(e1.getSource()==bt2)
       {
           this.setVisible(false);
       }
   }
    
    public static void main(String [] args)
    {
       new AddNewBooking().setVisible(true);  
    }
}
