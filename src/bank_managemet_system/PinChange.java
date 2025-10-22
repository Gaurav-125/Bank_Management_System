
package bank_managemet_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener{
    
    JButton back,change;
    JPasswordField pin,confPin;
    String pinnumber;
    PinChange(String pinnumber){
        setTitle("Pin Change");
        this.pinnumber=pinnumber;
        
        ImageIcon i1=new ImageIcon("src/icons/atm.jpg");
        Image i2=i1.getImage().getScaledInstance(750,750,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel page=new JLabel(i3);
        add(page);
        
        JLabel text=new JLabel("Change Your PIN");
        text.setFont(new Font("System",Font.BOLD,15));
        text.setForeground(Color.WHITE);
        text.setBounds(210,240,200,30);
        page.add(text);
        
        JLabel pintext=new JLabel("New pin:");
        pintext.setFont(new Font("System",Font.BOLD,12));
        pintext.setForeground(Color.WHITE);
        pintext.setBounds(160,280,100,20);
        page.add(pintext);
        
        pin=new JPasswordField();
        pin.setFont(new Font("System",Font.CENTER_BASELINE,12));
        pin.setBounds(250,280,150,20);
        page.add(pin);
        
        JLabel confpintext=new JLabel("Confirm pin:");
        confpintext.setFont(new Font("System",Font.BOLD,12));
        confpintext.setForeground(Color.WHITE);
        confpintext.setBounds(160,310,100,20);
        page.add(confpintext);
        
        confPin=new JPasswordField();
        confPin.setFont(new Font("System",Font.CENTER_BASELINE,12));
        confPin.setBounds(250,310,150,20);
        page.add(confPin);
        
        change=new JButton("Change");
        change.setBounds(140,350,120,30);
        change.setFont(new Font("Raleway",Font.BOLD,14));
        change.addActionListener(this);
        change.setBorderPainted(false);
        page.add(change);
        
        back=new JButton("Back");
        back.setBounds(290,350,120,30);
        back.setFont(new Font("Raleway",Font.BOLD,14));
        back.addActionListener(this);
        back.setBorderPainted(false);
//        back.setFocusPainted(false);
//        back.setContentAreaFilled(false);
        page.add(back);
        
//        setLayout(null);
//        getContentPane().setBackground(Color.WHITE);
        setUndecorated(true);
        setSize(750,750);
        setLocation(200,0);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }else if(ae.getSource()==change){
            try{
                String npin=pin.getText();
                String rpin=confPin.getText();
                
                 if(npin.equals("")){
                    JOptionPane.showMessageDialog(null,"Enter new pin");
                    return;
                }
                
                if(rpin.equals("")){
                    JOptionPane.showMessageDialog(null,"Enter conf pin");
                    return;
                }
                
                if(!(npin.equals(rpin))){
                    JOptionPane.showMessageDialog(null,"Pin not Matching");
                    return;
                }
               
                Conn c=new Conn();
                String query1="update bank set pin='"+rpin+"' where pin='"+pinnumber+"'";
                String query2="update login set pin='"+rpin+"' where pin='"+pinnumber+"'";
                String query3="update signupthree set pin='"+rpin+"' where pin='"+pinnumber+"'";
                
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                c.s.executeUpdate(query3);
                
                JOptionPane.showMessageDialog(null,"PIN changed Successfully");
                
                setVisible(false);
                new Transactions(rpin).setVisible(true);
                
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
        
    public static void main(String args[]){
        new PinChange("");
    }
}
