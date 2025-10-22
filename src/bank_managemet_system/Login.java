
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;  // for result set

public class Login extends JFrame implements ActionListener{
    
    JButton login,clear,signUp;
    JTextField cardText;
    JPasswordField pinText; 
    
    Login(){
        setTitle("ATM Machine");
        
        ImageIcon i1=new ImageIcon("src/icons/logo.jpg"); // to import icon , Image Icon is in swing package
        Image i2=i1.getImage().getScaledInstance(120, 120,Image.SCALE_DEFAULT); // to set size of image i1 ,
        ImageIcon i3=new ImageIcon(i2);  // we can not directly add Image to JLabel, hence it is converted to ImageIcon
        JLabel label1=new JLabel(i3);  // to make image i1 visible on frame
        label1.setBounds(60,20,120,120);
        add(label1);  // to add JLabel on frame
        
        JLabel text=new JLabel("Welcome To ATM");
        text.setFont(new Font("osward",Font.BOLD,38));
        text.setBounds(230,60,400,40);
        add(text);
        
        JLabel cardno=new JLabel("Card No:");
        cardno.setFont(new Font("Raleway",Font.BOLD,28));
        cardno.setBounds(120,170,130,30);
        add(cardno);
        
        cardText=new JTextField();
        cardText.setBounds(260,170,200,30);
        cardText.setFont(new Font("Arial",Font.BOLD,15));
        add(cardText);
        
        JLabel pin=new JLabel("Pin: ");
        pin.setFont(new Font("Raleway",Font.BOLD,28));
        pin.setBounds(185,220,65,30);
        add(pin);
        
        pinText=new JPasswordField();
        pinText.setBounds(260,220,200,30);
        pinText.setFont(new Font("Arial",Font.BOLD,15));
        add(pinText);
        
        login=new JButton("Sign In");
        login.setBackground(Color.BLACK);
        login.setForeground(Color.white);
        login.setBounds(260,270,85,30);
        login.addActionListener(this);
        add(login);
        
        clear=new JButton("Clear");
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setBounds(375,270,85,30);
        clear.addActionListener(this);
        add(clear);
        
        signUp=new JButton("Sign Up");
        signUp.setBackground(Color.BLACK);
        signUp.setForeground(Color.white);
        signUp.setBounds(260,330,200,30);
        signUp.addActionListener(this);
        add(signUp);
        
        getContentPane().setBackground(Color.white);
        setLayout(null);
        setSize(800,480);
        setVisible(true);
        setLocation(300,100); // it is use to set location of opening frame, 300 from left 200 from top
    }
    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==login)
        {
            Conn c=new Conn();
            String cardnumber=cardText.getText();
            String pinnumber=pinText.getText();
            
            String query="Select * from login where cardnumber='"+cardnumber+"' and pin='"+pinnumber+"'" ;
            try{
              ResultSet rs = c.s.executeQuery(query);
              
              if(rs.next()){ // if rs.next() is true then data is there and correct
                  setVisible(false);
                  new Transactions(pinnumber).setVisible(true);
              }else{
                  JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin");
              }
            }catch(Exception ex){
                System.out.println(ex);
            }
        }
        if(e.getSource()==clear)
        {
            cardText.setText("");
            pinText.setText("");
        }
        if(e.getSource()==signUp){
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }
    
    public static void main(String args[])
    {
        new Login();
    }
}
