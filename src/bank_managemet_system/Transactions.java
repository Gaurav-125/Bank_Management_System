
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Transactions extends JFrame implements ActionListener{
    
    JButton deposit,withdraw,fastcash,statement,pinchange,enq,exit;
    String pinnumber;
    
    Transactions(String pinnumber){
        this.pinnumber=pinnumber;
        setTitle("Transaction");
        
        ImageIcon i1=new ImageIcon("src/icons/atm.jpg"); // to import image from source
        Image i2=i1.getImage().getScaledInstance(750, 750,Image.SCALE_DEFAULT); // to set size of image
        ImageIcon i3=new ImageIcon(i2); // we cant directly add Image to Jlabel
        JLabel img=new JLabel(i3); // use JLabel to add image on frame
        add(img);
        
        JLabel l1=new JLabel("Please select your transaction.");
        l1.setFont(new Font("System",Font.BOLD,14));
        l1.setBounds(170,240,300,20);
        l1.setForeground(Color.WHITE);
        img.add(l1);
        
        deposit=new JButton("Deposit");
        deposit.setBounds(130,320,110,25);
        deposit.addActionListener(this);
        img.add(deposit);
        
        withdraw=new JButton("Withdraw");
        withdraw.setBounds(270,320,150,25);
        withdraw.addActionListener(this);
        img.add(withdraw);
        
        fastcash=new JButton("Fast Cash");
        fastcash.setBounds(130,350,110,25);
        fastcash.addActionListener(this);
        img.add(fastcash);
        
        statement=new JButton("Mini Statement");
        statement.setBounds(270,350,150,25);
        statement.addActionListener(this);
        img.add(statement);
        
        pinchange=new JButton("Pin Change");
        pinchange.setBounds(130,380,110,25);
        pinchange.addActionListener(this);
        img.add(pinchange);
        
        enq=new JButton("Balance Check");
        enq.setBounds(270,380,150,25);
        enq.addActionListener(this);
        img.add(enq);
        
        exit=new JButton("Exit");
        exit.setBounds(130,410,110,25);
        exit.addActionListener(this);
        img.add(exit);
        
//        setLayout(null);  // do not set layout null , otherwise image will disappear
//        getContentPane().setBackground(Color.WHITE);
//        setSize(750,750);
        setUndecorated(true); // this will remove top panel of frame
        setBounds(250,0,750,750);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==exit)
        {
            System.exit(0);
        }else if(ae.getSource()==deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }else if(ae.getSource()==withdraw){
            setVisible(false);
            new Withdraw(pinnumber).setVisible(true);
        }else if(ae.getSource()==fastcash){
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
        }else if(ae.getSource()==pinchange){
            setVisible(false);
            new PinChange(pinnumber).setVisible(true);
        }else if(ae.getSource()==enq){
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        }else if(ae.getSource()==statement){
//            setVisible(false);
            new MiniStatement(pinnumber).setVisible(true);
        }
    }
    
    public static void main(String args[]){
        new Transactions("");
    }
}
