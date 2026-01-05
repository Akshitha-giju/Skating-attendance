package attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import db.DBConnection;

public class MarkAttendanceForm extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnSave;

    public MarkAttendanceForm() {

        // ---------- FRAME ----------
        setTitle("Mark Attendance");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JPanel header = new JPanel();
        header.setBackground(new Color(45, 62, 80));
        header.setPreferredSize(new Dimension(100, 70));

        JLabel title = new JLabel("📝 Mark Attendance (Today)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);

        // ---------- TABLE MODEL WITH CHECKBOX ----------
        model = new DefaultTableModel() {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 2) {
                    return Boolean.class; // CHECKBOX COLUMN
                }
                return String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2; // only checkbox editable
            }
        };

        model.addColumn("Student ID");
        model.addColumn("Name");
        model.addColumn("Present"); // checkbox

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        loadStudents();

        JScrollPane scroll = new JScrollPane(table);

        // ---------- SAVE BUTTON ----------
        btnSave = new JButton("Save Attendance");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSave.setBackground(new Color(52, 152, 219));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);

        btnSave.addActionListener(e -> saveAttendance());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnSave);

        // ---------- ADD ----------
        add(header, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ---------- LOAD STUDENTS ----------
    void loadStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT student_id, name FROM student";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        true // default = Present (checkbox checked)
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- SAVE ATTENDANCE ----------
    void saveAttendance() {
        try {
            Connection con = DBConnection.getConnection();
            LocalDate today = LocalDate.now();

            String sql = "INSERT INTO attendance (student_id, attendance_date, status) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            for (int i = 0; i < model.getRowCount(); i++) {

                int studentId = Integer.parseInt(model.getValueAt(i, 0).toString());
                boolean present = (boolean) model.getValueAt(i, 2);

                ps.setInt(1, studentId);
                ps.setDate(2, Date.valueOf(today));
                ps.setString(3, present ? "Present" : "Absent");

                ps.addBatch();
            }

            ps.executeBatch();
            JOptionPane.showMessageDialog(this, "Attendance saved successfully");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Attendance already marked for today!");
        }
    }
}

