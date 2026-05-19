package form;

import cls.*;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.Date; // Ensure this is java.sql.Date
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class CreateEvent extends JFrame {
    private JPanel MainPanel;
    private JLabel Title;
    private JLabel lblID;
    private JTextField txtID;
    private JLabel lblTime;
    private JComboBox<KeyValue> cboTime;
    private JComboBox<KeyValue> cboLocation;
    private JComboBox<KeyValue> cboDepartment;
    private JLabel lblDepartment;
    private JLabel lblUniversity;
    private JLabel lblLocation;
    private JPanel PanelButton;
    private JComboBox<KeyValue> cboUniversity;
    private JButton btnCreate;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnView;
    private JPanel PanelDate;
    private JLabel lblED;
    private DatePicker dobPicker;

    private time[] timeItems = {
            new time(0, ""),
            new time(1, "7:30-10:30"),
            new time(2, "8:00-11:00")
    };

    private location[] locationItems = {
            new location(0, ""),
            new location(1, "CKCC"),
            new location(2, "Khos Pich")
    };

    private department[] departmentItems = {
            new department(0, ""),
            new department(1, "Computer Science"),
            new department(2, "Engineering")
    };

    private university[] universityItems = {
            new university(0, ""),
            new university(1, "Royal University of Phnom Penh"),
            new university(2, "National University of Management")
    };
    private void clearFields() {

        txtID.setText("");

        cboTime.setSelectedIndex(0);

        cboLocation.setSelectedIndex(0);

        cboDepartment.setSelectedIndex(0);

        cboUniversity.setSelectedIndex(0);

        dobPicker.clear();
    }
    public CreateEvent() {
        initializeDatePicker();
        initializedComboBox();
        setTitle("Create Event Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(700, 400));
        setLocationRelativeTo(null);
        setContentPane(MainPanel);
        PanelDate = new JPanel();

        // Button actions
        btnCreate.addActionListener(e -> insertEventData());
        btnUpdate.addActionListener(e -> updateEventData());
        btnDelete.addActionListener(e -> deleteEventData());
        btnView.addActionListener(e -> {

            this.setVisible(false);

            Table table = new Table(1, "admin");

            table.addWindowListener(new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {

                    CreateEvent.this.setVisible(true);
                }
            });

            table.setVisible(true);
        });
    }

    private void initializeDatePicker() {
        DatePickerSettings dateSettings = new DatePickerSettings();
        dateSettings.setFormatForDatesCommonEra("dd-MMM-yyyy");
        dobPicker = new DatePicker(dateSettings);
        PanelDate.add(dobPicker);
    }

    private void initializedComboBox() {
        for (time tm : timeItems) {
            cboTime.addItem(tm);
        }
        for (location loc : locationItems) {
            cboLocation.addItem(loc);
        }
        for (department dept : departmentItems) {
            cboDepartment.addItem(dept);
        }
        for (university uni : universityItems) {
            cboUniversity.addItem(uni);
        }
    }

    private int getKeyFromSelectedItem(JComboBox<? extends KeyValue> comboBox) {
        KeyValue selectedItem = (KeyValue) comboBox.getSelectedItem();
        return (selectedItem != null) ? selectedItem.getKey() : 0;
    }

    private void insertEventData() {

        if (!validateInput()) return;

        int selectedTimeKey = getKeyFromSelectedItem(cboTime);
        int selectedLocationKey = getKeyFromSelectedItem(cboLocation);

        LocalDate localDate = dobPicker.getDate();

        if (localDate == null) {
            showError("Please select a valid event date.");
            return;
        }

        Date eventDate = Date.valueOf(localDate);

        int selectedDepartmentKey = getKeyFromSelectedItem(cboDepartment);
        int selectedUniversityKey = getKeyFromSelectedItem(cboUniversity);

        int selecteddata_id = Integer.parseInt(txtID.getText());

        try (Connection con = DBConnection.getConnection()) {

            String insertQuery =
                    "INSERT INTO gms.schedule(TimeSlotID, LocationID, EventDate, DepartmentID, UniversityID, data_id) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pstmt = con.prepareStatement(insertQuery);

            pstmt.setInt(1, selectedTimeKey);
            pstmt.setInt(2, selectedLocationKey);
            pstmt.setDate(3, eventDate);
            pstmt.setInt(4, selectedDepartmentKey);
            pstmt.setInt(5, selectedUniversityKey);
            pstmt.setInt(6, selecteddata_id);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {

                JOptionPane.showMessageDialog(this,
                        "Event created successfully!");
                clearFields();
            } else {

                showError("Failed to create event!");
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            showError("Database error: " + ex.getMessage());
        }
    }
    private void updateEventData() {

        if (!validateInput()) return;

        int selectedScheduleID = Integer.parseInt(txtID.getText());

        int selectedTimeKey = getKeyFromSelectedItem(cboTime);
        int selectedLocationKey = getKeyFromSelectedItem(cboLocation);
        int selectedDepartmentKey = getKeyFromSelectedItem(cboDepartment);
        int selectedUniversityKey = getKeyFromSelectedItem(cboUniversity);

        try (Connection con = DBConnection.getConnection()) {

            String updateQuery =
                    "UPDATE gms.schedule " +
                            "SET TimeSlotID = ?, LocationID = ?, DepartmentID = ?, UniversityID = ? " +
                            "WHERE ScheduleID = ?";

            PreparedStatement pstmt = con.prepareStatement(updateQuery);

            pstmt.setInt(1, selectedTimeKey);
            pstmt.setInt(2, selectedLocationKey);
            pstmt.setInt(3, selectedDepartmentKey);
            pstmt.setInt(4, selectedUniversityKey);
            pstmt.setInt(5, selectedScheduleID);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {

                JOptionPane.showMessageDialog(this,
                        "Event updated successfully!");
                clearFields();
            } else {

                showError("Failed to update event.");
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            showError("Database error: " + ex.getMessage());
        }
    }

    private void deleteEventData() {

        if (!validateInput()) return;

        int eventId = Integer.parseInt(txtID.getText());

        try (Connection con = DBConnection.getConnection()) {

            String deleteQuery =
                    "DELETE FROM gms.schedule WHERE ScheduleID = ?";

            PreparedStatement pstmt = con.prepareStatement(deleteQuery);

            pstmt.setInt(1, eventId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {

                JOptionPane.showMessageDialog(this,
                        "Event deleted successfully!");
                clearFields();
            } else {

                showError("Failed to delete event.");
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            showError("Database error: " + ex.getMessage());
        }
    }

    private boolean validateInput() {
        try {
            Integer.parseInt(txtID.getText());
            return true;
        } catch (NumberFormatException e) {
            showError("Please enter a valid numeric ID.");
            return false;
        }
    }

    private void showMessage(boolean success, String successMsg, String errorMsg) {
        JOptionPane.showMessageDialog(this, success ? successMsg : errorMsg, success ? "Success" : "Error", success ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CreateEvent::new);
    }
}