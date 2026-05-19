import form.Welcome;
import db.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args)throws SQLException {
            Connection con = DBConnection.getConnection();
            if (con!=null){
                System.out.println("Connection is established successfully.");
            }
            else{
                System.out.println("Can't connect to database");
            }
            Welcome welcome = new Welcome();
            welcome.setVisible(true);

    }
}