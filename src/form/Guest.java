package form;

import cls.guest;
import cls.guestId;
import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Guest extends JFrame {

    private JPanel MainPanel;
    private JLabel Title;
    private JTextField txtID;
    private JTextField txtStuID;
    private JTextField txtName;
    private JButton btnSubmit;
    private JLabel lblID;
    private JLabel lblStudentID;
    private JLabel lblGuestName;
    private JComboBox<guest> cboPosition;
    private JPanel btnPanel;
    private JPanel InfoPanel;

    // ROLE VARIABLE
    private String role;

    // RELATIONSHIP TYPES
    private guest[] guests = {

            new guest(0, ""),
            new guest(1, "Family"),
            new guest(2, "Friend"),
            new guest(3, "Other")
    };

    // ================= CONSTRUCTOR =================
    public Guest(String role) {

        this.role = role;

        setTitle("Guest Form");

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setMinimumSize(new Dimension(600, 400));

        setLocationRelativeTo(null);

        setContentPane(MainPanel);

        initializedComboBox();

        // AUTO GENERATE GUEST ID
        txtID.setText(guestId.generateGuestId());

        // SUBMIT BUTTON
        btnSubmit.addActionListener(e -> {

            int result = insertGuest();

            // SUCCESS
            if (result > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Guest inserted successfully!"
                );

                // OPEN TABLE
                Table table = new Table(2, role);

                table.setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to insert guest."
                );
            }
        });
    }

    // ================= COMBO BOX =================
    private void initializedComboBox() {

        for (guest kw : guests) {

            cboPosition.addItem(kw);
        }
    }

    // ================= GET RELATIONSHIP ID =================
    private int getKeyFromSelectedItem(
            JComboBox<guest> comboBox
    ) {

        guest selectedItem =
                (guest) comboBox.getSelectedItem();

        return selectedItem != null
                ? selectedItem.getKey()
                : 0;
    }

    // ================= INSERT GUEST =================
    private int insertGuest() {

        String guestID =
                txtID.getText().trim();

        String studentID =
                txtStuID.getText().trim();

        String guestName =
                txtName.getText().trim();

        int relationshipID =
                getKeyFromSelectedItem(cboPosition);

        // VALIDATION
        if (studentID.isEmpty()
                || guestName.isEmpty()
                || relationshipID == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please complete all fields."
            );

            return 0;
        }

        String insertSQL =
                "INSERT INTO gms.guest " +
                        "(GuestID, student_id, GuestName, RelationshipID) " +
                        "VALUES (?, ?, ?, ?)";

        try (

                Connection con =
                        DBConnection.getConnection();

                PreparedStatement pstmt =
                        con.prepareStatement(insertSQL)

        ) {

            pstmt.setString(1, guestID);

            pstmt.setString(2, studentID);

            pstmt.setString(3, guestName);

            pstmt.setInt(4, relationshipID);

            int rowsAffected =
                    pstmt.executeUpdate();

            if (rowsAffected > 0) {

                return 1;
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + e.getMessage()
            );
        }

        return 0;
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Guest guestForm =
                    new Guest("student");

            guestForm.setVisible(true);
        });
    }
}