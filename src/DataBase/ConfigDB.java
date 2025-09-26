package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConfigDB {
    public static Connection objConnection = null;

    public static Connection openConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/Coders_Managment";
            String user = "root";
            String password = "root";

            objConnection = (Connection) DriverManager.getConnection(url, user, password);
            System.out.println("Succesfully connection");

        }catch(ClassNotFoundException error){
            System.out.println("Driver not installed");
        }catch(SQLException error){
            System.out.println("Error to connect to the database");
        }
        return objConnection;
    }

    public static void closeConnection(){
        try{
            if(objConnection != null){
                objConnection.close();
                System.out.println("Close succesfully");
            }

        }catch(SQLException error){
            System.out.println("Error closing the connection");
        }
    }
}
