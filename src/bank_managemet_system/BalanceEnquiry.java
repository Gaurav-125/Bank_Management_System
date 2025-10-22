
package bank_managemet_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener{
    
    String pinnumber;
    JButton back;
    BalanceEnquiry(String pinnumber){
        setTitle("Balance Check");
        this.pinnumber=pinnumber;
        
        ImageIcon i1=new ImageIcon("src/icons/atm.jpg");
        Image i2=i1.getImage().getScaledInstance(750, 759, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        add(img);
        
        Conn c=new Conn();
        int balance=0;
        try{
                ResultSet rs=c.s.executeQuery("select * from bank where pin= '"+pinnumber+"'"); 
                
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit"))
                    {
                        balance+=Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance-=Integer.parseInt(rs.getString("amount"));
                    }
                }
            }catch(Exception e){
                System.out.println(e);
            }
        JLabel bal=new JLabel("Your current balance is Rs."+balance);
        bal.setFont(new Font("System",Font.BOLD,15));
        bal.setForeground(Color.WHITE);
        bal.setBounds(130,220,250,30);
        img.add(bal);
        
        back=new JButton("Back");
        back.setFont(new Font("System",Font.BOLD,15));
        back.setBounds(290,340,120,30);
        back.addActionListener(this);
        img.add(back);
        
        setSize(750,750);
        setLocation(250,0);
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }
    
    public static void main(String args[]){
        new BalanceEnquiry("");
    }
}
