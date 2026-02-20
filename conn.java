package Hotel.Management.System;
import java.sql.*;

public class conn {
    Connection connect;
    Statement stm;
    public conn(){
        try {
            connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelms", "root", "M@nik1234");
            stm = connect.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
   