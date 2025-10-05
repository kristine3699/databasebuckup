/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.connectmsaccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author CL3~PC04
 */
public class ConnectMsAccess {
    
    public static Connection conn(){
        
        try{
            
            String url;
            url = "jdbc:ucanaccess://C://Users//AileenJoyLangMalakas//Documents//Database1.accb";
            Connection conn = DriverManager.getConnection(url);
            return conn;
        }catch(SQLException e){
           JOptionPane.showMessageDialog(null,e);
        }
        return null;
     
    }
    

    public static void main(String[] args) {
       
    }
}
