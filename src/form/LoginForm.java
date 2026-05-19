package form;

import cls.studentId;
import db.DBConnection;
import cls.compare;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LoginForm extends JFrame {

    private JPanel MainPanel;
    private JPanel LeftPanel;
    private JPanel ButtonPanel;
    private JButton btnLogin;
    private JLabel lblIcon;
    private JLabel lblLogin;
    private JLabel lblID;
    private JTextField txtID;
    private JTextField txtFirstName;
    private JLabel lblFirstName;
    private JTextField txtLastName;
    private JLabel lblLastName;
    private JTextField txtPhoneNumber;
    private JLabel lblPhone;
    private JTextField txtEmail;
    private JLabel lblEmail;
    private JTextField txtGraduationYear;
    private JLabel lblGY;

    public LoginForm() {
        setTitle("Login Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(700, 500));
        setLocationRelativeTo(null);
        setContentPane(MainPanel);

        initComponents();
    }

    private void initComponents() {
        btnLogin.addActionListener(e -> handleLogin());
    }

    // =========================
    // LOGIN LOGIC
    // =========================
    private void handleLogin() {

        compare cmp = new compare(txtID, txtFirstName, txtLastName);

        if (!cmp.getCompare()) {
            showMessage("Comparison failed!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        insertData();

        dispose();

        // FIX: make sure Guest class exists in form package
        Guest guest = new Guest("student");
        guest.setVisible(true);
    }

    // =========================
    // INSERT DATA
    // =========================
    private void insertData() {

        String stuId = studentId.generateStudentId();

        String id = txtID.getText().trim();
        String numberOnly = id.replaceAll("[^0-9]", "");

        String email = txtEmail.getText().trim();
        String phoneNumber = txtPhoneNumber.getText().trim();
        String graduationYear = txtGraduationYear.getText().trim();

        if (numberOnly.isEmpty()) {
            showMessage("ID must contain numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO gms.student (student_id, data_id, Email, PhoneNumber, GraduationYear) VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement pstmt = con.prepareStatement(sql)) {

                pstmt.setString(1, stuId);
                pstmt.setInt(2, Integer.parseInt(numberOnly));
                pstmt.setString(3, email);
                pstmt.setString(4, phoneNumber);
                pstmt.setString(5, graduationYear);

                int rows = pstmt.executeUpdate();

                if (rows > 0) {
                    showMessage(
                            "Data inserted successfully!\nYour Student ID is: " + stuId,
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    showMessage("Insertion failed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (SQLException ex) {
            showMessage("Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            showMessage("Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================
    // MESSAGE
    // =========================
    private void showMessage(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginForm::new);
    }
}