
package BikeManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateUserDetails extends JFrame implements ActionListener
{
    JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9,tf10,tf11;
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14;
    JButton bt1,bt2;
    Choice ch1;
    JPanel p1,p2,p3;
    Font f,f1;
    
    UpdateUserDetails()
    {
        super("User Information");
        setSize(780,650);
        setLocation(50,10);
        
        f=new Font("Arial",Font.BOLD,18);
        f1=new Font("Arial",Font.BOLD,25);
        
        ch1=new Choice();
        ch1.setFont(f);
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
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/updateuser1.png"));
        Image i1=img.getImage().getScaledInstance(340, 600,Image.SCALE_SMOOTH);
        ImageIcon img1=new ImageIcon(i1);
        l14=new JLabel(img1);
        
        l1=new JLabel("Update User Details");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(new Color(173, 216, 230));
        l1.setFont(f1);
        
        l2=new JLabel("Username");
        l3=new JLabel("Name");
        l4=new JLabel("Email");
        l5=new JLabel("Father Name");
        l6=new JLabel("Phone");
        l7=new JLabel("Qualification");
        l8=new JLabel("City");
        l9=new JLabel("Gender");
        l10=new JLabel("Blood");
        l11=new JLabel("Age");
        l12=new JLabel("Dob");
        l13=new JLabel("Address");
        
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
        
        tf1=new JTextField();
        tf2=new JTextField();
        tf3=new JTextField();
        tf4=new JTextField();
        tf5=new JTextField();
        tf6=new JTextField();
        tf7=new JTextField();
        tf8=new JTextField();
        tf9=new JTextField();
        tf10=new JTextField();
        tf11=new JTextField();
        
        tf1.setFont(f);
        tf2.setFont(f);
        tf3.setFont(f);
        tf4.setFont(f);
        tf5.setFont(f);
        tf6.setFont(f);
        tf7.setFont(f);
        tf8.setFont(f);
        tf9.setFont(f);
        tf10.setFont(f);
        tf11.setFont(f);
       
        bt1=new JButton("Update Details");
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
        p2.setLayout(new GridLayout(13,2,10,10));
        p2.add(l2);
        p2.add(ch1);
        
        p2.add(l3);
        p2.add(tf1);
        
        p2.add(l4);
        p2.add(tf2);
        
        p2.add(l5);
        p2.add(tf3);
        
        p2.add(l6);
        p2.add(tf4);
        
        p2.add(l7);
        p2.add(tf5);
        
        p2.add(l8);
        p2.add(tf6);
        
        p2.add(l9);
        p2.add(tf7);
        
        p2.add(l10);
        p2.add(tf8);
        
        p2.add(l11);
        p2.add(tf9);
        
        p2.add(l12);
        p2.add(tf10);
        
        p2.add(l13);
        p2.add(tf11);
        
        p2.add(bt1);
        p2.add(bt2);
        
        p3=new JPanel();
        p3.setLayout(new GridLayout(1,1,10,10));
        p3.add(l14);
        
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
                try
                {
                    ConnectionClass obj= new ConnectionClass();
                    String username= ch1.getSelectedItem();
                    String q1="select * from user where username='"+username+"'";
                    ResultSet rs=obj.stm.executeQuery(q1);
                    while(rs.next())
                    {
                        tf1.setText(rs.getString("name"));
                        tf2.setText(rs.getString("email"));
                        tf3.setText(rs.getString("father_name"));
                        tf4.setText(rs.getString("phone"));
                        tf5.setText(rs.getString("qualification"));
                        tf6.setText(rs.getString("city"));
                        tf7.setText(rs.getString("gender"));
                        tf8.setText(rs.getString("blood"));
                        tf9.setText(rs.getString("age"));
                        tf10.setText(rs.getString("dob"));
                        tf11.setText(rs.getString("address"));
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
           String email=tf2.getText();
           String fname=tf3.getText();
           String phone=tf4.getText();
           String qualification=tf5.getText();
           String city=tf6.getText();
           String gender=tf7.getText();
           String blood=tf8.getText();
           String age=tf9.getText();
           String dob=tf10.getText();
           String address=tf11.getText();
           
           try
           {
               ConnectionClass obj3= new ConnectionClass();
               String q1="update user set name='"+name+"',email='"+email+"',father_name='"+fname+"',phone='"+phone+"',qualification='"+qualification+"',city='"+city+"',gender='"+gender+"',blood='"+blood+"',age='"+age+"',dob='"+dob+"',address='"+address+"' where username='"+username+"'";
               int aa=obj3.stm.executeUpdate(q1);
               if(aa==1)
               {
                   JOptionPane.showMessageDialog(null, "User details successfully updated");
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
        if(e1.getSource()==bt2)
        {
            this.setVisible(false);
        }
    }
    public static void main(String[] args)
     {
         new UpdateUserDetails().setVisible(true);
     }
}
