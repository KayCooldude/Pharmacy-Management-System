/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author ME
 */
public class Tables {

    public static void main(String[] args) {
        try {
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            //st.executeUpdate(
            //  "CREATE TABLE appuser (" +
            // "appuser_pk INT AUTO_INCREMENT PRIMARY KEY, " +
            //"userRole VARCHAR(50), " +
            //"name VARCHAR(100), " +
            // "dob DATE, " +
            //"email VARCHAR(100) UNIQUE, " +
            //"username VARCHAR(50) UNIQUE, " +
            //"password VARCHAR(255), " +
            //"address TEXT" +
            //")");
            //st.executeUpdate("insert into appuser (userRole,name,dob,email,username,password,address) values('Admin','Admin','2006-06-16','admin@email.com','India','Admin123','6362 Soweto')");
            
            //st.executeUpdate("create table medicine(medicine_pk int AUTO_INCREMENT primary key,uniqueId varchar(200),name varchar(200),companyName varchar(200),quantity bigint,price bigint)");
            st.executeUpdate("create table bill(bill_pk int AUTO_INCREMENT primary key,billId varchar(200),billDate varchar(50),totalPaid bigint,generatedBy varchar(50))");
            JOptionPane.showMessageDialog(null, "Table Created Successfully");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        
    }
}
