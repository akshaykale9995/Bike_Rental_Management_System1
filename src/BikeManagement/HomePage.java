
package BikeManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomePage extends JFrame {
    
    String loggedInUsername;

    public HomePage(String loggedInUsername)
    {
        this.loggedInUsername = loggedInUsername;
        setTitle("Bike Rental - My Ride");
        setSize(1280, 780);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        ImageIcon icon=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/homepage.png"));
        Image img = icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        ImageIcon icon2 = new ImageIcon(img);

      JLabel logo = new JLabel("Ride", icon2, JLabel.LEFT);
      logo.setFont(new Font("Garamond", Font.BOLD, 25));
      logo.setBounds(30, 20, 270, 50);
      add(logo);

 
      JButton loginBtn = new JButton("LOGIN");
      loginBtn.setBounds(1020, 20, 100, 30);
      loginBtn.setFocusPainted(false);
      add(loginBtn);


      JButton signUpBtn = new JButton("SIGN UP");
      signUpBtn.setBounds(1130, 20, 100, 30);
      signUpBtn.setBackground(Color.BLACK);
      signUpBtn.setForeground(Color.WHITE);
      signUpBtn.setFocusPainted(false);
      add(signUpBtn);
      
       loginBtn.addActionListener(e ->
       {
          new Login();   
       });

      signUpBtn.addActionListener(e -> 
      {
        new Signup_User();  
      });

     
       JLabel title = new JLabel("<html><b>Rent a bike,<br> Feel the Wind,<br> and Enjoy the Ride!</b></html>");
        title.setFont(new Font("Baskerville Old Face", Font.BOLD, 65));
        title.setBounds(60, 140, 700, 250);
        add(title);

       
        JLabel subtitle = new JLabel("Save money, meet awesome people, and consume less.");
        subtitle.setFont(new Font("Garamond", Font.PLAIN, 25));
        subtitle.setBounds(60, 270, 600, 200);
        add(subtitle);

      
        try {
           ImageIcon bikeIcon=new ImageIcon(ClassLoader.getSystemResource("BikeManagement/Icons/homepage.png"));
            Image scaledImg = bikeIcon.getImage().getScaledInstance(500, 450, Image.SCALE_SMOOTH);
            JLabel bikeLabel = new JLabel(new ImageIcon(scaledImg));
            bikeLabel.setBounds(700, 130, 500, 350);
            add(bikeLabel);
        } catch (Exception e) {
            JLabel error = new JLabel("Image not found");
            error.setBounds(700, 250, 200, 30);
            add(error);
        }

        JPanel footer = new JPanel();
        footer.setLayout(null);
        footer.setBackground(Color.BLACK);
        footer.setBounds(0, 590, 1280, 150);
        add(footer);

       
        footer.setLayout(null); 
        footer.setPreferredSize(new Dimension(800, 200)); 
        footer.setBackground(Color.BLACK);


        JLabel footerText = new JLabel("Save the earth, ride bicycle!");
        footerText.setForeground(Color.WHITE);
        footerText.setFont(new Font("Britannic Bold", Font.BOLD, 30));
        footerText.setBounds(40, 10, 400, 25);
        footer.add(footerText);


        JLabel f1 = new JLabel("🚲 FIND THE RIGHT BIKE");
        f1.setForeground(Color.WHITE);
        f1.setFont(new Font("Garamond", Font.PLAIN, 16));
        f1.setBounds(900, 10, 250, 20);  // shifted from 500 → 580
        footer.add(f1);

        JLabel f2 = new JLabel("🔑 COLLECT YOUR BIKE ON ARRIVAL");
        f2.setForeground(Color.WHITE);
        f2.setFont(new Font("Garamond", Font.PLAIN, 16));
        f2.setBounds(900, 35, 300, 20);  // shifted from 500 → 580
        footer.add(f2);

        setVisible(true);
    }
   
    public static void main(String[] args) 
    {
        new HomePage("testuser").setVisible(true);
    }

    
}
