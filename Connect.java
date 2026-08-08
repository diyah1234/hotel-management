package hotel_management;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Diya
 */
public class Connect {
    Connection con=null;
   
        public static Connection ConnectDB(){
            String dbURL="jdbc:mysql://localhost:3306/hmproject";
        String username="root";
        String Password ="Diya$1202";
        try{
           
           Connection con = DriverManager.getConnection(dbURL,username,Password);
           return con;
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
            return null;
        }      
    }
    
}
