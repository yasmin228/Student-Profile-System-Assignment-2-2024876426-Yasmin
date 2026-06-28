/**
NAME: YASMIN SYAMINI BINTI YAHYA
MATRIC NO: 2024876426
ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2
COURSE: CSC584 - ENTERPRISE PROGRAMMING
*/
package com.profile.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    // Method to establish database connection
    public static Connection getConnection(){
        Connection conn = null;
        try{
            // Load Derby JDBC Driver
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            // Connect to StudentProfilesDB
            conn=DriverManager.getConnection("jdbc:derby://localhost:1527/StudentProfilesDB","app","app");
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}