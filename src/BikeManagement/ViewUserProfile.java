
package BikeManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewUserProfile extends JFrame implements ActionListener
{
    String x[]={"Name","UserName","Email","Father Name","Phone","Qualification","City","Gender","Blood Group","Age","Date Of Birth","Driving License","Address"};
    String v[][]=new String[20][13];
    int i=0;
    int j=0;
    JTable t;
    JButton bt1;
    JTextField tf1;
    JLabel l1,l2;
    Font f,f1;
    JPanel p1,p2,p3;
    
    ViewUserProfile()
    {
        super("User Information");
        setSize(1000,400);
        setLocation(180,160);
        
        f=new Font("MS UI Gothic",Font.BOLD,15);
        
        try
        {
            ConnectionClass obj=new ConnectionClass();
            String q="select * from user";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                v[i][j++]=rest.getString("name");
                v[i][j++]=rest.getString("userName");
                v[i][j++]=rest.getString("email");
                v[i][j++]=rest.getString("father_name");
                v[i][j++]=rest.getString("phone");
                v[i][j++]=rest.getString("qualification");
                v[i][j++]=rest.getString("city");
                v[i][j++]=rest.getString("gender");
                v[i][j++]=rest.getString("blood");
                v[i][j++]=rest.getString("age");
                v[i][j++]=rest.getString("dob");
                v[i][j++]=rest.getString("driving_lic");
                v[i][j++]=rest.getString("address");
               i++;
               j=0;
            }
            t=new JTable(v,x);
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
        
        l1=new JLabel("Delete any User?");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setBackground(Color.BLACK);
        l1.setForeground(Color.YELLOW);
        l1.setFont(f1);
        
        l2=new JLabel("Customer UserName");
        l2.setBackground(Color.BLACK);
        l2.setForeground(Color.GRAY);
        l2.setFont(f1);
        
        tf1=new JTextField();
        tf1.setFont(f);
        
        bt1=new JButton("Delete User");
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
    public void actionPerformed(ActionEvent e)
   {
    String username=tf1.getText();
    if(e.getSource()==bt1)
    {
        if(username.isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Please fill the Username!");
        }
        else
        {
            try
            {
                ConnectionClass obj=new ConnectionClass();
                String q="delete from user where username='"+username+"'";
                int temp=obj.stm.executeUpdate(q);
                if(temp==1)
                {
                    JOptionPane.showMessageDialog(null, "User record successfully deleted.");
                    setVisible(true);
                }
                else
                {
                     JOptionPane.showMessageDialog(null, "User record does not match!");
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
        new ViewUserProfile().setVisible(true);
    }
}
