
package bank_managemet_system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class SignupTwo extends JFrame implements ActionListener{
    JTextField panText,aadharText;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox dropReligion,category,income,edu,occupation; 
    String formno;
    
    SignupTwo(String form){
        setTitle("New Acc Application");
                  this.formno=form;
          
          JLabel page=new JLabel("Page2: Additional Details");
          page.setFont(new Font("Areal",Font.BOLD,28));
          page.setBounds(200,80,350,35);
          add(page);
           
          JLabel religion = new JLabel("Religion:");
          religion.setFont(new Font("Raleway",Font.BOLD,22));
          religion.setBounds(160,140,130,30);
          add(religion);
          
          String arrReligion[]={"Hindu","Muslim","Sikh","Christian","Jain","Budh","Other"};
          dropReligion=new JComboBox(arrReligion);
          dropReligion.setBounds(300,140,300,30);
          dropReligion.setBackground(Color.white);
          add(dropReligion);
          
          
          
          JLabel catag=new JLabel("Category:");
          catag.setFont(new Font("Raleway",Font.BOLD,22));
          catag.setBounds(150,185,220,30);
          add(catag);
          
          String arrCategory[]={"General","OBC","SC/ST"};
          category=new JComboBox(arrCategory);
          category.setBounds(300,185,300,30);
          category.setBackground(Color.WHITE);
          add(category);
          
          
          
          JLabel Inc=new JLabel("Income:");
          Inc.setFont(new Font("Raleway",Font.BOLD,22));
          Inc.setBounds(170,230,120,30);
          add(Inc);
          
          String arrInc[]={"< 1,50,000","<2,50,000","< 5,00,000","Upto 10,00,000","More"};
          income=new JComboBox(arrInc);
          income.setBounds(300,230,300,30);
          income.setBackground(Color.WHITE);
          add(income);
          
          JLabel educ=new JLabel("Educational");
          educ.setFont(new Font("Raleway",Font.BOLD,22));
          educ.setBounds(140,275,150,30);
          add(educ);
          
          
          JLabel education=new JLabel("Qualification:");
          education.setFont(new Font("Raleway",Font.BOLD,22));
          education.setBounds(130,310,150,30);
          add(education);
          
          String arrEdu[]={"High School","12th","Non-Graduate","Graduate","Masters","Doctorate","Other"};
          edu=new JComboBox(arrEdu);
          edu.setFont(new Font("Raleway",Font.BOLD,15));
          edu.setBounds(300,310,300,30);
          edu.setBackground(Color.white);
          add(edu);
          
          JLabel Occup=new JLabel("Occupation:");
          Occup.setFont(new Font("Raleway",Font.BOLD,22));
          Occup.setBounds(135,365,215,30);
//          marital.setBackground(Color.GREEN);
          add(Occup);
          
          String arrOcc[]={"Salaried","Self-Employed","Business","Retired","Homemaker","other"};
          occupation=new JComboBox(arrOcc);
          occupation.setBackground(Color.WHITE);
          occupation.setBounds(300,365,300,30);
          add(occupation);
          
          
          JLabel pan=new JLabel("PAN Number:");
          pan.setFont(new Font("Raleway",Font.BOLD,22));
          pan.setBounds(130,410,160,30);
          add(pan);
          
          panText=new JTextField();
          panText.setFont(new Font("Raleway",Font.BOLD,20));
          panText.setBounds(300,410,300,30);
          add(panText);
          
          JLabel aadhar=new JLabel("Aadhar Number:");
          aadhar.setFont(new Font("Raleway",Font.BOLD,22));
          aadhar.setBounds(100,455,195,30);
          add(aadhar);
          
          aadharText=new JTextField();
          aadharText.setFont(new Font("Raleway",Font.BOLD,20));
          aadharText.setBounds(300,455,300,30);
          add(aadharText);
          
          JLabel senior=new JLabel("Senior Citzen:");
          senior.setFont(new Font("Raleway",Font.BOLD,22));
          senior.setBounds(125,500,150,30);
          add(senior);
          
          syes=new JRadioButton("Yes");
          syes.setBackground(Color.white);
          syes.setBounds(300,500,90,30);
          add(syes);
          
          sno=new JRadioButton("No");
          sno.setBackground(Color.white);
          sno.setBounds(430,500,90,30);
          add(sno);
          
          ButtonGroup SenGrp=new ButtonGroup();
          SenGrp.add(syes);
          SenGrp.add(sno);
          
          
          
          
          JLabel acc=new JLabel("Exitsting Account:");
          acc.setFont(new Font("Raleway",Font.BOLD,22));
          acc.setBounds(80,545,200,30);
          add(acc);
          
          eyes=new JRadioButton("Yes");
          eyes.setBackground(Color.white);
          eyes.setBounds(300,545,90,30);
          add(eyes);
          
          eno=new JRadioButton("No");
          eno.setBackground(Color.white);
          eno.setBounds(430,545,90,30);
          add(eno);
          
          ButtonGroup ext=new ButtonGroup();
          ext.add(eyes);
          ext.add(eno);
          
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
        String rel=(String)dropReligion.getSelectedItem();
        String categ=(String)category.getSelectedItem();
        String in=(String)income.getSelectedItem();
        String educn=(String)edu.getSelectedItem();
        String occupn=(String)occupation.getSelectedItem();
        
        String panNo=panText.getText();
        String aadharNo=aadharText.getText();
        
        String senior_citizen=null;
        if(syes.isSelected())
        {
            senior_citizen="Yes";
        }else if(sno.isSelected()){
            senior_citizen="No";
        }
        
        String ext_acc=null;
        if(eyes.isSelected()){
            ext_acc="Yes";
        }else if(eno.isSelected()){
            ext_acc="No";
        }
        
        try{
            
                Conn c=new Conn();
                String query="insert into signuptwo values('"+formno+"','"+rel+"','"+categ+"','"+in+"','"+educn+"','"+occupn+"','"+panNo+"','"+aadharNo+"','"+senior_citizen+"','"+ext_acc+"')";
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignupThree(formno).setVisible(true);
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
    public static void main(String args[])
    {
        new SignupTwo("");
    }
}
