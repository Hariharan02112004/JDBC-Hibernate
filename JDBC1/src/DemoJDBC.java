import java.sql.*;
public class DemoJDBC {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "harikodi";
        String SQL_query="Select * from Couples";
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,user,password);//Build a connection/session
        System.out.println("Connected to database successfully");
        Statement stmt = con.createStatement();//This is a statement object for sending SQL to the server
        ResultSet rs = stmt.executeQuery(SQL_query);//Send the query and execute it
//        rs.next();//For getting the pointer/cursor to where we want
//        String stuname = rs.getString("stuname");//This will get the value which we want for the desired column name
//        System.out.println("Student name: "+stuname);
        while(rs.next()){
            System.out.print(rs.getInt(1)+" "+rs.getString(2));
            System.out.println(rs.getString(3));
        }
        stmt.close();
        con.close();
        System.out.println("Connection closed successfully");
    }
}
