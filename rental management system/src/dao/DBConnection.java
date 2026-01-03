package dao;

import java.sql.DriverManager;
import java.sql.Connection;

public class DBConnection {
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rentaldb",
                "root",
                "1234"
            );
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
}