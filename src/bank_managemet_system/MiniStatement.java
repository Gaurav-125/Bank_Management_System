
package bank_managemet_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MiniStatement extends JFrame{
    
    JLabel cardno,mini,balance;
    String pinnumber;
    MiniStatement(String pinnumber){
        this.pinnumber=pinnumber;
        setTitle("Mini Statement");
        
        JLabel title=new JLabel("New Bank");
        title.setFont(new Font("System",Font.BOLD,15));
        title.setForeground(Color.BLACK);
        title.setBounds(160,10,100,20);
        add(title);
        
        JLabel card=new JLabel("Card No:");
        card.setFont(new Font("System",Font.BOLD,15));
        card.setBounds(30,60,100,20);
        add(card);
        
        cardno=new JLabel();
        cardno.setFont(new Font("System",Font.BOLD,15));
        cardno.setBounds(130,60,160,20);
        add(cardno);
        
        mini=new JLabel();
//        mini.setFont(new Font("System",Font.BOLD,12));
//        mini.setBounds(30,190,300,400);
        add(mini);
        
        balance=new JLabel();
        balance.setBounds(30,320,300,30);
        add(balance);
        
        try{
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from login where pin='"+pinnumber+"'");
            while(rs.next()){
                cardno.setText(rs.getString("cardnumber").substring(0,4)+"XXXXXXXX"+rs.getString("cardnumber").substring(12));
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
        
        
        try{
            Conn c=new Conn();
            int bal=0;
            ResultSet rs=c.s.executeQuery("select * from bank where pin='"+pinnumber+"'");
            while(rs.next()){
                mini.setText(mini.getText()+"<html>"+rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +rs.getString("amount")+"<br><br><html>"); //&nbsp; is used to give space
                
                if(rs.getString("type").equals("Deposit"))
                    {
                        bal+=Integer.parseInt(rs.getString("amount"));
                    }else{
                        bal-=Integer.parseInt(rs.getString("amount"));
                    }
            }
            balance.setText("Your current balance is "+bal);
        }catch(Exception e){
            System.out.println(e);
        }
        
        mini.setBounds(30,100,400,200);
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(400,450);
        setLocation(200,20);
        setVisible(true);
    }
    
    public static void main(String args[]){
        new MiniStatement("");
    }
}
