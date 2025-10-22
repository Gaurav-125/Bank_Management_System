
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;  // for date

public class Deposit extends JFrame implements ActionListener {
    
    JButton deposit,back;
    String pinnumber;
    JTextField amount;
    Deposit(String pinnumber){
        this.pinnumber=pinnumber;
        
        ImageIcon i1=new ImageIcon("src/icons/atm.jpg");
        Image i2=i1.getImage().getScaledInstance(750, 750, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        add(img);
        
        JLabel text=new JLabel("Enter amount to Deposit");
        text.setFont(new Font("System",Font.BOLD,15));
        text.setForeground(Color.WHITE);
        text.setBounds(150,250,200,28);
        img.add(text);
        
        amount=new JTextField();
        amount.setFont(new Font("Raleway",Font.PLAIN,14));
        amount.setBounds(150,290,250,22);
        img.add(amount);
        
        deposit=new JButton("Deposit");
        deposit.setBounds(300,400,100,25);
        deposit.addActionListener(this);
        img.add(deposit);
        
        back=new JButton("Back");
        back.setBounds(150,400,100,25);
        back.addActionListener(this);
        img.add(back);
        
        setBounds(270,0,750,750);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==deposit){
            String amt=amount.getText();
            
            if(amt.equals("")){
                JOptionPane.showMessageDialog(null, "Enter valid amount");
            }else{
                    try{
                        Conn c=new Conn();
                        Date date=new Date();
                        String query="Insert into bank values('"+pinnumber+"','"+date+"','Deposit','"+amt+"')";
                        c.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null,"Rs."+amt+" Deposited Successfully");
                        setVisible(false);
                        new Transactions(pinnumber).setVisible(true);
                    }catch(Exception e){
                        System.out.println(e);
                    }
            }
        }else if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true); 
        }
    }
    
    public static void main(String args[])
    {
        new Deposit("");
    }
}
