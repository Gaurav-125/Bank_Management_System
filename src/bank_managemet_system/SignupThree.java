
package bank_managemet_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*; // for generating random number

public class SignupThree extends JFrame implements ActionListener{
    
    JRadioButton sav_acc,fd_acc,curr_acc,rec_acc;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit,cancel;
    String formno;
    
    SignupThree(String formno){
        
        setTitle("Account Details page 3");
        this.formno=formno;
        
        JLabel page=new JLabel("Account Details");
        page.setFont(new Font("Raleway",Font.BOLD,25));
        page.setBounds(270,20,200,45);
        page.setBackground(Color.WHITE);
        add(page);
        
        JLabel acc=new JLabel("Account Type");
        acc.setFont(new Font("Raleway",Font.BOLD,20));
        acc.setBounds(100,100,200,30);
        acc.setBackground(Color.WHITE);
        add(acc);
        
        sav_acc=new JRadioButton("Saving Account");
        sav_acc.setFont(new Font("Raleway",Font.BOLD,14));
        sav_acc.setBounds(100,140,200,30);
        sav_acc.setBackground(Color.WHITE);
        add(sav_acc);
        
        fd_acc=new JRadioButton("Fixed Deposit Account");
        fd_acc.setFont(new Font("Raleway",Font.BOLD,14));
        fd_acc.setBounds(350,140,200,30);
        fd_acc.setBackground(Color.WHITE);
        add(fd_acc);
        
        curr_acc=new JRadioButton("Current Account");
        curr_acc.setFont(new Font("Raleway",Font.BOLD,14));
        curr_acc.setBounds(100,180,200,30);
        curr_acc.setBackground(Color.WHITE);
        add(curr_acc);
        
        rec_acc=new JRadioButton("Recurring Account");
        rec_acc.setFont(new Font("Raleway",Font.BOLD,14));
        rec_acc.setBounds(350,180,200,30);
        rec_acc.setBackground(Color.WHITE);
        add(rec_acc);
        
        
        JLabel card=new JLabel("Card Number:");
        card.setFont(new Font("Raleway",Font.BOLD,14));
        card.setBounds(100,230,200,30);
        card.setBackground(Color.WHITE);
        add(card);
        
        JLabel carddetail=new JLabel("Your 16 digit Card Number");
        carddetail.setFont(new Font("Raleway",Font.BOLD,10));
        carddetail.setBackground(Color.WHITE);
        carddetail.setBounds(100,250,200,20);
        add(carddetail);
        
        
        JLabel cardNum=new JLabel("XXXX-XXXX-XXXX-1943");
        cardNum.setFont(new Font("Raleway",Font.BOLD,14));
        cardNum.setBounds(240,230,300,30);
        cardNum.setBackground(Color.WHITE);
        add(cardNum);
        
        JLabel pin=new JLabel("Pin:");
        pin.setFont(new Font("Raleway",Font.BOLD,14));
        pin.setBounds(100,270,100,30);
        pin.setBackground(Color.WHITE);
        add(pin);
        
        JLabel pindetail=new JLabel("Your 4 digit password");
        pindetail.setFont(new Font("Raleway",Font.BOLD,10));
        pindetail.setBackground(Color.WHITE);
        pindetail.setBounds(100,290,200,20);
        add(pindetail);
        
        JLabel pinNum=new JLabel("XXXX");
        pinNum.setFont(new Font("Raleway",Font.BOLD,14));
        pinNum.setBounds(240,270,100,30);
        pinNum.setBackground(Color.white);
        add(pinNum);
        
        ButtonGroup accgroup=new ButtonGroup();
        accgroup.add(sav_acc);
        accgroup.add(fd_acc);
        accgroup.add(curr_acc);
        accgroup.add(rec_acc);
        
        JLabel service=new JLabel("Services Required");
        service.setFont(new Font("Raleway",Font.BOLD,18));
        service.setBackground(Color.WHITE);
        service.setBounds(100,350,200,20);
        add(service);
        
        c1=new JCheckBox("ATM Card");
        c1.setFont(new Font("Raleway",Font.BOLD,10));
        c1.setBackground(Color.WHITE);
        c1.setBounds(100,380,200,20);
        add(c1);
        
        c2=new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway",Font.BOLD,10));
        c2.setBackground(Color.WHITE);
        c2.setBounds(320,380,200,20);
        add(c2);
        
        c3=new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Raleway",Font.BOLD,10));
        c3.setBackground(Color.WHITE);
        c3.setBounds(100,410,200,20);
        add(c3);
        
        c4=new JCheckBox("Email & SMS Alert");
        c4.setFont(new Font("Raleway",Font.BOLD,10));
        c4.setBackground(Color.WHITE);
        c4.setBounds(320,410,200,20);
        add(c4);
        
        c5=new JCheckBox("Checkbook");
        c5.setFont(new Font("Raleway",Font.BOLD,10));
        c5.setBackground(Color.WHITE);
        c5.setBounds(100,440,200,20);
        add(c5);
        
        c6=new JCheckBox("E-Statement");
        c6.setFont(new Font("Raleway",Font.BOLD,10));
        c6.setBackground(Color.WHITE);
        c6.setBounds(320,440,200,20);
        add(c6);
        
        c7=new JCheckBox("I hereby declare that above entered details are correct to the best of knowledge.");
        c7.setFont(new Font("Raleway",Font.BOLD,12));
        c7.setBackground(Color.WHITE);
        c7.setBounds(100,500,600,30);
        add(c7);
        
        submit=new JButton("Submit");
        submit.setFont(new Font("Raleway",Font.BOLD,13));
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(220,550,100,30);
        submit.addActionListener(this);
        add(submit);
        
        cancel=new JButton("Cancel");
        cancel.setFont(new Font("Raleway",Font.BOLD,13));
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(420,550,100,30);
        cancel.addActionListener(this);
        add(cancel);
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(750,800);
        setLocation(100,0);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==submit)
        {
            String acctype=null;
            if(sav_acc.isSelected())
            {
                acctype="Saving Account";
            }else if(fd_acc.isSelected()){
                acctype="Fixed Deposit Account";
            }else if(curr_acc.isSelected()){
                acctype="Current Account";
            }else if(rec_acc.isSelected()){
                acctype="Recurring Account";
            }

            Random random=new Random();
            String cardnumber=""+Math.abs((random.nextLong()%90000000L)+6899342800000000L);
            String password=""+Math.abs((random.nextLong()%9000L)+1000L);
            
            String facility="";
            if(c1.isSelected()){
                facility=facility+" ATM Card";
            }if(c2.isSelected()){
                facility=facility+" Internet Banking";
            }if(c3.isSelected()){
                facility=facility+" Mobile Banking";
            }if(c4.isSelected()){
                facility=facility+" Email & SMS Alert";
            }if(c5.isSelected()){
                facility=facility+" Checkbook";
            }if(c6.isSelected()){
                facility=facility+" E-Statement";
            }
            
            try{
                if(acctype.equals("")){
                    JOptionPane.showMessageDialog(null,"Account type is required");
                }else{
                Conn c=new Conn();
                String query1="insert into signupthree values('"+formno+"','"+acctype+"','"+cardnumber+"','"+password+"','"+facility+"')";
                String query2="insert into login values('"+formno+"','"+cardnumber+"','"+password+"')";
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                
                JOptionPane.showMessageDialog(null,"Card Number: "+cardnumber+"\n pin: "+password);
                
                setVisible(false);
                new Deposit(password).setVisible(true);
                }
            }catch(Exception e){
                System.out.println(e);
            }
        
        }else if(ae.getSource()==cancel){
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    
    public static void main(String args[])
    {
        new SignupThree("");
    }
}
