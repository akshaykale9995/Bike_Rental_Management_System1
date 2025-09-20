package BikeManagement;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AdminHomePage extends JFrame implements ActionListener
{
    
    JLabel l1;
    Font f1,f2;
    
    AdminHomePage()
    {
        this.setTitle("Bike Booking Page for Admin");
        setLocation(0,0);
        setSize(1280,780);
        
        f1=new Font("Lucida Fax",Font.BOLD,18);
        f2=new Font("MS UI Gothic",Font.BOLD,18);
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/admin_home.jpg"));
        Image i1=img.getImage().getScaledInstance(1280, 780,Image.SCALE_SMOOTH);
        ImageIcon img1=new ImageIcon(i1);
        l1=new JLabel(img1);
        
        JMenuBar m1=new JMenuBar();
        
        JMenu men1=new JMenu("User Profile");
        JMenuItem menu1= new JMenuItem("Update User Profile");
        JMenuItem menu2= new JMenuItem("View User Profile");
        
        men1.add(menu1);
        men1.add(menu2);
        
        JMenu men2=new JMenu("Booking History");
        JMenuItem menu3= new JMenuItem("Add New Booking");
        JMenuItem menu4= new JMenuItem("View Booking History");
        
        men2.add(menu3);
        men2.add(menu4);
        
        JMenu men3=new JMenu("Bike Brand");
        JMenuItem menu5= new JMenuItem("Add New Brand");
        JMenuItem menu6= new JMenuItem("View Brand");
        
        men3.add(menu5);
        men3.add(menu6);
        
        JMenu men4=new JMenu("Vehicle");
        JMenuItem menu7= new JMenuItem("Add New Bike");
        JMenuItem menu8= new JMenuItem("View Bike");
        
        men4.add(menu7);
        men4.add(menu8);
        
        JMenu men5=new JMenu("Cancellation");
        JMenuItem menu9= new JMenuItem("Cancel Booking");
        
        men5.add(menu9);
        
        JMenu men7=new JMenu("Maintenance");
        JMenuItem menu11= new JMenuItem("Add Maintenance");
        JMenuItem menu12= new JMenuItem("View Maintenance");
        
        men7.add(menu11);
        men7.add(menu12);
        
        JMenu men6=new JMenu("Payment");
        JMenuItem menu10= new JMenuItem("Check Bill");
        
        men6.add(menu10);
        
        JMenu men8=new JMenu("Logout");
        JMenuItem menu13= new JMenuItem("Exit");
        
        men8.add(menu13);
        
        m1.add(men1);
        m1.add(men2);
        m1.add(men3);
        m1.add(men4);
        m1.add(men5);
        m1.add(men6);
        m1.add(men7);
        m1.add(men8);
        
        men1.setFont(f1);
        men2.setFont(f1);
        men3.setFont(f1);
        men4.setFont(f1);
        men5.setFont(f1);
        men6.setFont(f1);
        men7.setFont(f1);
        men8.setFont(f1);
        
        menu1.setFont(f2);
        menu2.setFont(f2);
        menu3.setFont(f2);
        menu4.setFont(f2);
        menu5.setFont(f2);
        menu6.setFont(f2);
        menu7.setFont(f2);
        menu8.setFont(f2);
        menu9.setFont(f2);
        menu10.setFont(f2);
        menu11.setFont(f2);
        menu12.setFont(f2);
        menu13.setFont(f2);
        
        
        m1.setBackground(new java.awt.Color(4,1,54));
        
        men1.setForeground(Color.GRAY);
        men2.setForeground(Color.GRAY);
        men3.setForeground(Color.GRAY);
        men4.setForeground(Color.GRAY);
        men5.setForeground(Color.GRAY);
        men6.setForeground(Color.GRAY);
        men7.setForeground(Color.GRAY);
        men8.setForeground(Color.RED);
        
        menu1.setBackground(Color.BLACK);
        menu2.setBackground(Color.BLACK);
        menu3.setBackground(Color.BLACK);
        menu4.setBackground(Color.BLACK);
        menu5.setBackground(Color.BLACK);
        menu6.setBackground(Color.BLACK);
        menu7.setBackground(Color.BLACK);
        menu8.setBackground(Color.BLACK);
        menu9.setBackground(Color.BLACK);
        menu10.setBackground(Color.BLACK);
        menu11.setBackground(Color.BLACK);
        menu12.setBackground(Color.BLACK);
        menu13.setBackground(Color.BLACK);
        
        menu1.setForeground(new java.awt.Color(204,102,39));
        menu2.setForeground(new java.awt.Color(204,102,39));
        menu3.setForeground(new java.awt.Color(204,102,39));
        menu4.setForeground(new java.awt.Color(204,102,39));
        menu5.setForeground(new java.awt.Color(204,102,39));
        menu6.setForeground(new java.awt.Color(204,102,39));
        menu7.setForeground(new java.awt.Color(204,102,39));
        menu8.setForeground(new java.awt.Color(204,102,39));
        menu9.setForeground(new java.awt.Color(204,102,39));
        menu10.setForeground(new java.awt.Color(204,102,39));
        menu11.setForeground(new java.awt.Color(204,102,39));
        menu12.setForeground(new java.awt.Color(204,102,39));
        menu13.setForeground(new java.awt.Color(204,102,39));
        
        menu1.addActionListener(this);
        menu2.addActionListener(this);
        menu3.addActionListener(this);
        menu4.addActionListener(this);
        menu5.addActionListener(this);
        menu6.addActionListener(this);
        menu7.addActionListener(this);
        menu8.addActionListener(this);
        menu9.addActionListener(this);
        menu10.addActionListener(this);
        menu11.addActionListener(this);
        menu12.addActionListener(this);
        menu13.addActionListener(this);
        
        setJMenuBar(m1);
        add(l1);
    }
    public void actionPerformed(ActionEvent e)
    {
        String comnd = e.getActionCommand();
        
        if(comnd.equals("Update User Profile"))
        {
           new UpdateUserDetails().setVisible(true);
        }
        else if(comnd.equals("View User Profile"))
        {
            new ViewUserProfile().setVisible(true);
        }
        else if(comnd.equals("Add New Booking"))
        {
            new AddNewBooking().setVisible(true);
        }
        else if(comnd.equals("View Booking History"))
        {
            new ViewBookingHistory().setVisible(true);
        }
        else if(comnd.equals("Add New Brand"))
        {
            new AddNewBrand();
        }
        else if(comnd.equals("View Brand"))
        {
            new ViewBrand().setVisible(true);
        }
        else if(comnd.equals("Add New Bike"))
        {
            new AddNewBike().setVisible(true);
        }
        else if(comnd.equals("View Bike"))
        {
            new ViewBike().setVisible(true);
        }
        else if(comnd.equals("Cancel Booking"))
        {
            
        }
        else if(comnd.equals("Add Maintenance"))
        {
            new AddMaintenance();
        }
        else if(comnd.equals("View Maintenance"))
        {
            new ViewMaintenance().setVisible(true);
        }
        else if(comnd.equals("Check Bill"))
        {
            new CheckBill().setVisible(true);
        }
        else if(comnd.equals("Exit"))
        {
            System.exit(0);
        }
    }
  
    public static void main(String [] args)
    {
       new AdminHomePage().setVisible(true);
       
    }
}
