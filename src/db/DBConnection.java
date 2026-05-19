package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class    DBConnection {
        private static final String url = "jdbc:mysql://127.0.0.1:3306/gms";
        private static final String user = "root";
        private static final String password = "";
        public static Connection getConnection(){
            Connection con = null;
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(url,user,password);
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
            return con;
        }
}
