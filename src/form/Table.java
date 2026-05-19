package form;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Table extends JFrame {

    private JPanel MainPanel;
    private JTable tblData;
    private JLabel lblThank;
    private JButton btnChange;
    private JLabel lblTitle;

    private DefaultTableModel scheduleModel;
    private DefaultTableModel studentModel;

    private boolean isStudentView = false;

    // ROLE
    private String role;

    // USER ID
    private int userId;

    // ================= CONSTRUCTOR =================
    public Table(int userId, String role) {

        this.userId = userId;

        this.role = role;

        setContentPane(MainPanel);

        setTitle("Data Table");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initModels();

        // DEFAULT VIEW
        tblData.setModel(scheduleModel);

        loadSchedule();

        lblTitle.setText("Schedule View");

        if (role.equalsIgnoreCase("student")) {
            lblThank.setText("Congratulations on your graduation!");
            lblThank.setVisible(true);
        } else {
            lblThank.setText("Welcome to schedule view >_<");
            lblThank.setVisible(true);
        }

        // ================= ROLE CONTROL =================
        if (!role.equalsIgnoreCase("admin")) {

            btnChange.setVisible(false);

        } else {

            btnChange.setVisible(true);
        }

        // ================= CHANGE BUTTON =================
        btnChange.addActionListener(e -> toggleView());
    }

    // ================= TABLE MODELS =================
    private void initModels() {

        // ===== SCHEDULE MODEL =====
        scheduleModel = new DefaultTableModel();

        scheduleModel.addColumn("Schedule ID");
        scheduleModel.addColumn("Time");
        scheduleModel.addColumn("Location");
        scheduleModel.addColumn("Event Date");
        scheduleModel.addColumn("Department");
        scheduleModel.addColumn("University");
        scheduleModel.addRow(new Object[]{
                "Schedule ID",
                "Time",
                "Location",
                "Event Date",
                "Department Name",
                "University Name"
        });

        // ===== STUDENT MODEL =====
        studentModel = new DefaultTableModel();

        studentModel.addColumn("Student ID");
        studentModel.addColumn("Guest Name");
        studentModel.addColumn("Relationship");
    }

    // ================= TOGGLE VIEW =================
    private void toggleView() {

        // ONLY ADMIN CAN SWITCH
        if (!role.equalsIgnoreCase("admin")) {
            return;
        }
        isStudentView = !isStudentView;
        if (isStudentView) {
            tblData.setModel(studentModel);
            loadStudents();
            lblTitle.setText("Student View");

        } else {
            tblData.setModel(scheduleModel);
            loadSchedule();
            lblTitle.setText("Schedule View");
        }
    }

    // ================= LOAD SCHEDULE =================
    private void loadSchedule() {

        scheduleModel.setRowCount(1);

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                        "SELECT " +
                                "s.ScheduleID AS ScheduleID, " +
                                "t.timeslot AS Time, " +
                                "l.Location AS Location, " +
                                "s.EventDate AS EventDate, " +
                                "d.DepartmentName AS DepartmentName, " +
                                "id.UniversityName AS UniversityName " +
                                "FROM schedule s " +
                                "JOIN time t ON s.TimeSlotID = t.timeID " +
                                "JOIN location l ON s.LocationID = l.LocationID " +
                                "JOIN department d ON s.DepartmentID = d.DepartmentID " +
                                "JOIN university id ON s.UniversityID = id.UniversityID"
                )
        ) {

            while (rs.next()) {
                scheduleModel.addRow(new Object[]{
                        rs.getInt("ScheduleID"),
                        rs.getString("Time"),
                        rs.getString("Location"),
                        rs.getDate("EventDate"),
                        rs.getString("DepartmentName"),
                        rs.getString("UniversityName")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    // ================= LOAD STUDENTS =================
    private void loadStudents() {

        studentModel.setRowCount(0);

        try (

                Connection con = DBConnection.getConnection();

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT g.student_id, g.GuestName, g.RelationshipID FROM guest g")

        ) {

            while (rs.next()) {

                studentModel.addRow(new Object[]{

                        rs.getString("student_id"),
                        rs.getString("GuestName"),
                        rs.getInt("RelationshipID")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        // ADMIN TEST
        new Table(1, "admin").setVisible(true);

        // STUDENT TEST
        // new Table(2, "student").setVisible(true);
    }
}