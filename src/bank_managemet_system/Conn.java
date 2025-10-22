
package bank_managemet_system;

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    Conn(){
        try{
//            class.forName(com.mysql.cj.jdbc.Driver); // step.1 Register the Driver // no need to write this line bec we have imported mysql connector library
            c=DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","Gaurav3125"); // Step.2 Create Connection
            s=c.createStatement(); // Step.3 Create statement
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
