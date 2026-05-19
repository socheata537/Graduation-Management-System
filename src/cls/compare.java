package cls;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import db.DBConnection;

public class compare {

    private JTextField txtID;
    private JTextField txtFirstName;
    private JTextField txtLastName;

    private boolean result = false;

    public compare(JTextField txtID, JTextField txtFirstName, JTextField txtLastName) {
        this.txtID = txtID;
        this.txtFirstName = txtFirstName;
        this.txtLastName = txtLastName;

        validate();
    }



    private void validate() {

        String id = txtID.getText().trim();
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "SELECT d.first_name, d.last_name " +
                            "FROM datas d " +
                            "JOIN student s ON s.data_id = d.id " +
                            "WHERE s.student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String dbFirst = rs.getString("first_name");
                String dbLast = rs.getString("last_name");

                if (dbFirst.equalsIgnoreCase(firstName)
                        && dbLast.equalsIgnoreCase(lastName)) {

                    result = true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean getCompare() {
        return result;
    }
}