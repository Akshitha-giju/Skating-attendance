package attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import db.DBConnection;

public class AttendanceReportForm extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnLoad;
    JSpinner dateSpinner;

    public AttendanceReportForm() {

        // ---------- FRAME ----------
        setTitle("Attendance Report");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JPanel header = new JPanel();
        header.setBackground(new Color(45, 62, 80));
        header.setPreferredSize(new Dimension(100, 70));

        JLabel title = new JLabel("Attendance Report (Date Wise)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);

        // ---------- TOP PANEL ----------
        JPanel topPanel = new JPanel();

        JLabel lblDate = new JLabel("Select Date:");
        lblDate.setFont(new Font("Segoe UI", Font.BOLD, 14));

        dateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(editor);
        dateSpinner.setValue(Date.valueOf(LocalDate.now()));

        btnLoad = new JButton("Load Report");
        btnLoad.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLoad.setBackground(new Color(52, 152, 219));
        btnLoad.setForeground(Color.WHITE);
        btnLoad.setFocusPainted(false);

        topPanel.add(lblDate);
        topPanel.add(dateSpinner);
        topPanel.add(btnLoad);

        // ---------- TABLE ----------
        model = new DefaultTableModel();
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        model.addColumn("Student Name");
        model.addColumn("Batch");
        model.addColumn("Date");
        model.addColumn("Status");

        JScrollPane scrollPane = new JScrollPane(table);

        // ---------- ACTION ----------
        btnLoad.addActionListener(e -> loadReport());

        // ---------- ADD ----------
        add(header, BorderLayout.NORTH);
        add(topPanel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // ---------- LOAD REPORT ----------
    void loadReport() {
        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            String sql =
                    "SELECT s.name, s.batch, a.attendance_date, a.status " +
                    "FROM student s " +
                    "JOIN attendance a ON s.student_id = a.student_id " +
                    "WHERE a.attendance_date = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            java.util.Date selected = (java.util.Date) dateSpinner.getValue();
            ps.setDate(1, new java.sql.Date(selected.getTime()));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("name"),
                        rs.getString("batch"),
                        rs.getDate("attendance_date"),
                        rs.getString("status")
                });
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No records found for selected date");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading report");
        }
    }
}
