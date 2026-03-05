package model;
import java.sql.*;
public class StudentsManager {
     String URL="jdbc:mysql://localhost:3306/fsad";
     String userName="root";
     String dbPwd="Ravi@0509";
//     INSERT OPERATION
     public String insertData(Students s) throws Exception
     {
//    	 Initialize the driver
    	 Class.forName("com.mysql.cj.jdbc.Driver");
//    	  Establish the connection
    	 Connection con= DriverManager.getConnection(URL,userName,dbPwd);
//    	 Insert operation
    	 String qry="INSERT INTO STUDENTS VALUES(?,?,?)";
    	 PreparedStatement ps=con.prepareStatement(qry);
    	 ps.setInt(1, s.getRollno());
    	 ps.setString(2, s.getName());
    	 ps.setString(3, s.getDept());
    	 ps.execute();
    	 return "Record has been inserted";
     }
}
