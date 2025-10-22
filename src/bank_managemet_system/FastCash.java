
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener{
    
    JButton Rs100,Rs500,Rs1000,Rs2000,Rs5000,Rs10000,back;
    String pinnumber;
    
    FastCash(String pinnumber){
        this.pinnumber=pinnumber;
        setTitle("Transaction");
        
        ImageIcon i1=new ImageIcon("src/icons/atm.jpg"); // to import image from source
        Image i2=i1.getImage().getScaledInstance(750, 750,Image.SCALE_DEFAULT); // to set size of image
        ImageIcon i3=new ImageIcon(i2); // we cant directly add Image to Jlabel
        JLabel img=new JLabel(i3); // use JLabel to add image on frame
        add(img);
        
        JLabel l1=new JLabel("Select Amount to withdraw");
        l1.setFont(new Font("System",Font.BOLD,14));
        l1.setBounds(170,240,300,20);
        l1.setForeground(Color.WHITE);
        img.add(l1);
        
        Rs100=new JButton("Rs.100");
        Rs100.setBounds(130,320,110,25);
        Rs100.addActionListener(this);
        img.add(Rs100);
        
        Rs500=new JButton("Rs.500");
        Rs500.setBounds(270,320,150,25);
        Rs500.addActionListener(this);
        img.add(Rs500);
        
        Rs1000=new JButton("Rs.1000");
        Rs1000.setBounds(130,350,110,25);
        Rs1000.addActionListener(this);
        img.add(Rs1000);
        
        Rs2000=new JButton("Rs.2000");
        Rs2000.setBounds(270,350,150,25);
        Rs2000.addActionListener(this);
        img.add(Rs2000);
        
        Rs5000=new JButton("Rs.5000");
        Rs5000.setBounds(130,380,110,25);
        Rs5000.addActionListener(this);
        img.add(Rs5000);
        
        Rs10000=new JButton("Rs.10000");
        Rs10000.setBounds(270,380,150,25);
        Rs10000.addActionListener(this);
        img.add(Rs10000);
        
        back=new JButton("Back");
        back.setBounds(130,410,110,25);
        back.addActionListener(this);
        img.add(back);
        
//        setLayout(null);  // do not set layout null , otherwise image will disappear
//        getContentPane().setBackground(Color.WHITE);
//        setSize(750,750);
        setUndecorated(true); // this will remove top panel of frame
        setBounds(250,0,750,750);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back)
        {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }else{
            String amount=((JButton)ae.getSource()).getText().substring(3);
            Conn c=new Conn();
            try{
                ResultSet rs=c.s.executeQuery("select * from bank where pin= '"+pinnumber+"'"); 
                int balance=0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit"))
                    {
                        balance+=Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance-=Integer.parseInt(rs.getString("amount"));
                    }
                }
                
                if(ae.getSource()!=back && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                    return;
                }
                
                Date date=new Date();
                String query="insert into bank values('"+pinnumber+"','"+date+"','Withdraw','"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs."+amount+"Debited Successfully");
                
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
                
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
    
    public static void main(String args[]){
        new FastCash("");
    }
}
