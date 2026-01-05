package student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class ViewStudentForm extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnEdit, btnDelete;

    public ViewStudentForm() {

        // ---------- FRAME ----------
        setTitle("View Students");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // FULL WINDOW FRAME
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- COLORS ----------
        Color headerColor = new Color(45, 62, 80);
        Color btnColor = new Color(52, 152, 219);
        Color deleteColor = new Color(231, 76, 60);

        // ---------- HEADER ----------
        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(100, 70));
        header.setBackground(headerColor);

        JLabel title = new JLabel("View Students");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);

        // ---------- TABLE ----------
        model = new DefaultTableModel();
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Gender");
        model.addColumn("Batch");
        model.addColumn("Phone");

        loadStudents();

        JScrollPane scrollPane = new JScrollPane(table);

        // ---------- BUTTON PANEL ----------
        JPanel btnPanel = new JPanel();
        btnEdit = new JButton("Edit");
        btnDelete = new JButton("Delete");

        styleButton(btnEdit, btnColor);
        styleButton(btnDelete, deleteColor);

        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);

        // ---------- ACTIONS ----------
        btnEdit.addActionListener(e -> editStudent());
        btnDelete.addActionListener(e -> deleteStudent());

        // ---------- ADD TO FRAME ----------
        add(header, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ---------- LOAD STUDENTS ----------
    void loadStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            model.setRowCount(0); // clear table

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("batch"),
                        rs.getString("phone")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading students");
        }
    }

    // ---------- EDIT STUDENT ----------
    void editStudent() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to edit");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        String name = JOptionPane.showInputDialog(this, "Name", model.getValueAt(row, 1));
        String age = JOptionPane.showInputDialog(this, "Age", model.getValueAt(row, 2));
        String gender = JOptionPane.showInputDialog(this, "Gender", model.getValueAt(row, 3));
        String batch = JOptionPane.showInputDialog(this, "Batch", model.getValueAt(row, 4));
        String phone = JOptionPane.showInputDialog(this, "Phone", model.getValueAt(row, 5));

        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE student SET name=?, age=?, gender=?, batch=?, phone=? WHERE student_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(age));
            ps.setString(3, gender);
            ps.setString(4, batch);
            ps.setString(5, phone);
            ps.setInt(6, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Updated Successfully");
            loadStudents();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- DELETE STUDENT ----------
    void deleteStudent() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to delete");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                Connection con = DBConnection.getConnection();
                String sql = "DELETE FROM student WHERE student_id=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Student Deleted");
                loadStudents();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ---------- BUTTON STYLE ----------
    void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}

