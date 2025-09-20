
package BikeManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;


public class AddMaintenance implements ActionListener
{
    JLabel l1,l2,l3,l4,l5,l6,l7;
    JTextField tf,tf2,tf3,tf4,tf5;
    JButton b1,b2;
    JFrame f;
    
    AddMaintenance()
    {
       f=new JFrame("Add Bike Maintenance");
       f.setBackground(Color.WHITE);
       f.setLayout(null); 
       
       
        l1=new JLabel();
        l1.setBounds(0,0,600,480);
        l1.setLayout(null);
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/Maintenance.jpg"));
        Image i1=img.getImage().getScaledInstance(600, 480,Image.SCALE_SMOOTH);
        ImageIcon img1=new ImageIcon(i1);
        l1.setIcon(img1);
        
        l2=new JLabel("Add New Bike Maintenance ");
        l2.setBounds(120, 15, 500, 50);
        l2.setFont(new Font("Arial",Font.BOLD,30));
        l2.setForeground(Color.WHITE);
        l1.add(l2);
        f.add(l1);
        
        
        l3 = new JLabel("Insurance Expiry:");
        l3.setBounds(90, 90, 200, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.WHITE);
        l1.add(l3);

        tf = new JTextField();
        tf.setBounds(350, 90, 150, 30);
        tf.setFont(new Font("Arial", Font.BOLD, 15));
        l1.add(tf);

        l4 = new JLabel("RC Book Number:");
        l4.setBounds(90, 135, 200, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.WHITE);
        l1.add(l4);

       tf2 = new JTextField();
       tf2.setBounds(350, 135, 150, 30);
       tf2.setFont(new Font("Arial", Font.BOLD, 15));
        l1.add(tf2);

       l5 = new JLabel("PUC Code:");
       l5.setBounds(90, 180, 200, 30);
       l5.setFont(new Font("Arial", Font.BOLD, 20));
       l5.setForeground(Color.WHITE);
       l1.add(l5);

       tf3 = new JTextField();
       tf3.setBounds(350, 180, 150, 30);
       tf3.setFont(new Font("Arial", Font.BOLD, 15));
       l1.add(tf3);

        l6 = new JLabel("Last Service Date:");
        l6.setBounds(90, 225, 200, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setForeground(Color.WHITE);
        l1.add(l6);

        tf4 = new JTextField();
        tf4.setBounds(350, 225, 150, 30);
        tf4.setFont(new Font("Arial", Font.BOLD, 15));
        l1.add(tf4);

        l7 = new JLabel("Next Service Date:");
        l7.setBounds(90, 270, 200, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setForeground(Color.WHITE);
         l1.add(l7);

        tf5 = new JTextField();
        tf5.setBounds(350, 270, 150, 30);
        tf5.setFont(new Font("Arial", Font.BOLD, 15));
        l1.add(tf5);

        
        b1 = new JButton("Add");
        b2 = new JButton("Back");
        

        b1.setBounds(120, 330, 150, 40); 
        b2.setBounds(320, 330, 150, 40);  

        b1.setBackground(Color.BLACK);
        b2.setBackground(Color.BLACK);

        b1.setForeground(Color.WHITE);
        b2.setForeground(Color.WHITE);

        b1.addActionListener(this);
        b2.addActionListener(this);

        l1.add(b1);
        l1.add(b2);

        
        f.setVisible(true);
        f.setSize(600,480);
        f.setLocation(300, 100);
        f.setResizable(false);
    }
     public void actionPerformed(ActionEvent e)
     {
         if(e.getSource()==b1)
         {
             try
             {
                ConnectionClass obj= new ConnectionClass();
                String insurance_expiry = tf.getText();
                String rc_book = tf2.getText();
                String puc_code = tf3.getText();
                String last_service_date = tf4.getText();
                String next_service_due = tf5.getText();
                
                Random r=new Random();
                String bike_id=""+Math.abs(r.nextInt()% 100000);
                
                if(insurance_expiry.isEmpty() || rc_book.isEmpty() || puc_code.isEmpty() || last_service_date.isEmpty() || next_service_due.isEmpty())
                {
                     JOptionPane.showMessageDialog(null, "Please fill all details");
                }
                else
                {
                    String q="INSERT INTO BikeMaintenance VALUES ('" + bike_id + "','" + insurance_expiry + "','" + rc_book + "','" + puc_code + "','" + last_service_date + "','" + next_service_due + "')";
                    obj.stm.executeUpdate(q);
                     JOptionPane.showMessageDialog(null, "Details Successfully inserted");
                     f.setVisible(false);
                }
             }
             catch(Exception ex)
             {
                     ex.printStackTrace();
             }
         }
         if(e.getSource()==b2)
         {
             f.setVisible(false);
         }
     }
     public static void main(String[] args)
     {
         new AddMaintenance();
     }
}

