package cls;

import db.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class studentId {

    public static String generateStudentId() {

        String prefix = "STU";
        int nextNumber = 1;

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                        "SELECT student_id FROM student ORDER BY student_id DESC LIMIT 1"
                )
        ) {

            if (rs.next()) {

                String lastId = rs.getString("student_id");

                // Example: STU001 -> 001
                String numberPart = lastId.substring(3);

                nextNumber = Integer.parseInt(numberPart) + 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // STU001, STU002...
        return prefix + String.format("%03d", nextNumber);
    }
}