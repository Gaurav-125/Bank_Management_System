
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;

public class SignupOne extends JFrame implements ActionListener{
    long random;
    JTextField nameText,fText,eText,addrText,cityText,stateText,pinText;
    JButton next;
    JRadioButton male,female,married,unmarried,marrOthr;
    JDateChooser datechoose;
    SignupOne(){
        setTitle("SignUp One");
        
        Random r=new Random(); // it will give a random no
//        System.out.println(Math.abs((r.nextLong()%9000L)+10000L));
          random =Math.abs((r.nextLong()%9000L)+10000L);
          
          JLabel form=new JLabel("Application Form no "+random);
          form.setFont(new Font("Areal",Font.BOLD,38));
          form.setBounds(140,20,500,40);
          add(form);
          
          JLabel page=new JLabel("Page1: Personal Deatails");
          page.setFont(new Font("Areal",Font.BOLD,28));
          page.setBounds(200,80,350,35);
          add(page);
           
          JLabel name = new JLabel("Name:");
          name.setFont(new Font("Raleway",Font.BOLD,22));
          name.setBounds(160,140,130,30);
          add(name);
          
          nameText=new JTextField();
          nameText.setFont(new Font("Raleway",Font.BOLD,20));
          nameText.setBounds(300,140,300,30);
          add(nameText);
          
          JLabel fname=new JLabel("Father's Name:");
          fname.setFont(new Font("Raleway",Font.BOLD,22));
          fname.setBounds(70,185,220,30);
          add(fname);
          
          fText=new JTextField();
          fText.setFont(new Font("Raleway",Font.BOLD,20));
          fText.setBounds(300,185,300,30);
          add(fText);
          
          JLabel dob=new JLabel("DOB:");
          dob.setFont(new Font("Raleway",Font.BOLD,22));
          dob.setBounds(170,230,120,30);
          add(dob);
          
          datechoose=new JDateChooser();
          datechoose.setBounds(300,230,300,30);
          add(datechoose);
          
          JLabel gender=new JLabel("Gender:");
          gender.setFont(new Font("Raleway",Font.BOLD,22));
          gender.setBounds(140,275,150,30);
          add(gender);
          
          male=new JRadioButton("male");
          male.setBackground(Color.WHITE);
          male.setBounds(300,275,60,30);
          add(male);
          
          female=new JRadioButton("female");
          female.setBackground(Color.white);
          female.setBounds(400,275,80,30);
          add(female);
          
          ButtonGroup gendergrp=new ButtonGroup();
          gendergrp.add(male);
          gendergrp.add(female);
          
          JLabel email=new JLabel("Email:");
          email.setFont(new Font("Raleway",Font.BOLD,22));
          email.setBounds(160,320,130,30);
          add(email);
          
          eText=new JTextField();
          eText.setFont(new Font("Raleway",Font.BOLD,20));
          eText.setBounds(300,320,300,30);
          add(eText);
          
          JLabel marital=new JLabel("Marital Status:");
          marital.setFont(new Font("Raleway",Font.BOLD,22));
          marital.setBounds(75,365,215,30);
//          marital.setBackground(Color.GREEN);
          add(marital);
          
          married=new JRadioButton("married");
          married.setBackground(Color.white);
          married.setBounds(300,365,90,30);
          add(married);
          
          unmarried=new JRadioButton("unmarried");
          unmarried.setBackground(Color.white);
          unmarried.setBounds(390,365,90,30);
          add(unmarried);
          
          marrOthr=new JRadioButton("other");
          marrOthr.setBackground(Color.white);
          marrOthr.setBounds(500,365,90,30);
          add(marrOthr);
          
          ButtonGroup marriedGrp=new ButtonGroup();
          marriedGrp.add(married);
          marriedGrp.add(unmarried);
          marriedGrp.add(marrOthr);
          
          JLabel addr=new JLabel("Address:");
          addr.setFont(new Font("Raleway",Font.BOLD,22));
          addr.setBounds(130,410,160,30);
          add(addr);
          
          addrText=new JTextField();
          addrText.setFont(new Font("Raleway",Font.BOLD,20));
          addrText.setBounds(300,410,300,30);
          add(addrText);
          
          JLabel city=new JLabel("City:");
          city.setFont(new Font("Raleway",Font.BOLD,22));
          city.setBounds(175,455,115,30);
          add(city);
          
          cityText=new JTextField();
          cityText.setFont(new Font("Raleway",Font.BOLD,20));
          cityText.setBounds(300,455,300,30);
          add(cityText);
          
          JLabel state=new JLabel("State:");
          state.setFont(new Font("Raleway",Font.BOLD,22));
          state.setBounds(170,500,120,30);
          add(state);
          
          stateText=new JTextField();
          stateText.setFont(new Font("Raleway",Font.BOLD,20));
          stateText.setBounds(300,500,300,30);
          add(stateText);
          
          JLabel pincode=new JLabel("Pin Code:");
          pincode.setFont(new Font("Raleway",Font.BOLD,22));
          pincode.setBounds(130,545,160,30);
          add(pincode);
          
          pinText=new JTextField();
          pinText.setFont(new Font("Raleway",Font.BOLD,20));
          pinText.setBounds(300,545,300,30);
          add(pinText);
          
          next=new JButton("Next");
          next.setBackground(Color.BLACK);
          next.setForeground(Color.white);
          next.setFont(new Font("Raleway",Font.BOLD,17));
          next.setBounds(520,600,80,30);
          next.addActionListener(this);
          add(next);
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null); // setBounds() will work, only when setlayout() is null
        setSize(750,750);
        setLocation(200,0);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String formno=""+random;
        String name=nameText.getText();
        String fname=fText.getText();
        String dob=((JTextField)datechoose.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected())
        {
            gender="male";
        }else if(female.isSelected()){
            gender="female";
        }
        
        String email=eText.getText();
        
        String marital=null;
        if(married.isSelected()){
            marital="married";
        }else if(unmarried.isSelected()){
            marital="Unmarried";
        }else if(marrOthr.isSelected()){
            marital="other";
        }
        
        String addr=addrText.getText();
        String city=cityText.getText();
        String state=stateText.getText();
        String pin=pinText.getText();
        
        
        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required");
            }else{
                Conn c=new Conn();
                String query="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+addr+"','"+city+"','"+state+"','"+pin+"')";
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignupTwo(formno).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
    public static void main(String args[])
    {
        new SignupOne();    
    }
}
