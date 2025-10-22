
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import javax.swing.*;

public class Withdraw extends JFrame implements ActionListener {
    
    JButton withdraw,back;
    String pinnumber;
    JTextField amount;
    
    Withdraw(String pinnumber){
        this.pinnumber=pinnumber;
        
        ImageIcon i1=new ImageIcon("src/icons/atm.jpg");
        Image i2=i1.getImage().getScaledInstance(750, 750, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        add(img);
        
        JLabel text=new JLabel("Enter amount to withdraw");
        text.setFont(new Font("System",Font.BOLD,15));
        text.setForeground(Color.WHITE);
        text.setBounds(150,250,220,20);
        img.add(text);
        
        amount=new JTextField();
        amount.setFont(new Font("Raleway",Font.PLAIN,14));
        amount.setBounds(150,290,250,22);
        img.add(amount);
        
        withdraw=new JButton("Withdraw");
        withdraw.setBounds(300,400,100,25);
        withdraw.addActionListener(this);
        img.add(withdraw);
        
        back=new JButton("Back");
        back.setBounds(150,400,100,25);
        back.addActionListener(this);
        img.add(back);
        
        setBounds(270,0,750,750);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==withdraw){
            String amt=amount.getText();
            
            if(amt.equals("")){
                JOptionPane.showMessageDialog(null, "Enter valid amount");
            }else{
                    try{
                        Conn c=new Conn();
                        Date date=new Date();
                        String query="Insert into bank values('"+pinnumber+"','"+date+"','Withdraw','"+amt+"')";
                        c.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null,"Rs."+amt+" Withdrawl Successfully");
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
    
    public static void main(String args[]){
        new Withdraw("");
    }
}
