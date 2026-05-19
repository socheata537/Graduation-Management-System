package cls;

import db.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class guestId {

    public static String generateGuestId() {

        String prefix = "G";
        int nextNumber = 1;

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                        "SELECT GuestID FROM guest ORDER BY GuestID DESC LIMIT 1"
                )
        ) {

            if (rs.next()) {

                String lastId = rs.getString("GuestID");

                // Example: G001 -> 001
                String numberPart = lastId.substring(1);

                nextNumber = Integer.parseInt(numberPart) + 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // G001, G002, G003...
        return prefix + String.format("%03d", nextNumber);
    }
}