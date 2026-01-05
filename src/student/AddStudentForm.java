package student;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import db.DBConnection;

public class AddStudentForm extends JFrame {

    JTextField txtName, txtAge, txtBatch, txtPhone;
    JRadioButton rbMale, rbFemale;
    JButton btnSave, btnClear;

    public AddStudentForm() {

        // ---------- FRAME ----------
        setTitle("Add Student");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // FULL WINDOW FRAME
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- COLORS ----------
        Color headerColor = new Color(45, 62, 80);
        Color panelColor = new Color(236, 240, 241);
        Color btnColor = new Color(52, 152, 219);

        // ---------- HEADER ----------
        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(100, 70));
        header.setBackground(headerColor);

        JLabel title = new JLabel("Add New Student");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        header.add(title);

        // ---------- FORM PANEL ----------
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(panelColor);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        // ---------- FORM FIELDS ----------
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createLabel("Student Name", labelFont), gbc);

        gbc.gridx = 1;
        txtName = new JTextField(20);
        txtName.setFont(fieldFont);
        formPanel.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(createLabel("Age", labelFont), gbc);

        gbc.gridx = 1;
        txtAge = new JTextField();
        txtAge.setFont(fieldFont);
        formPanel.add(txtAge, gbc);

        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(createLabel("Gender", labelFont), gbc);

        gbc.gridx = 1;
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);

        JPanel genderPanel = new JPanel();
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);

        formPanel.add(genderPanel, gbc);

        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(createLabel("Batch", labelFont), gbc);

        gbc.gridx = 1;
        txtBatch = new JTextField();
        txtBatch.setFont(fieldFont);
        formPanel.add(txtBatch, gbc);

        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(createLabel("Phone", labelFont), gbc);

        gbc.gridx = 1;
        txtPhone = new JTextField();
        txtPhone.setFont(fieldFont);
        formPanel.add(txtPhone, gbc);

        // ---------- BUTTONS ----------
        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;

        JPanel btnPanel = new JPanel();
        btnSave = new JButton("Save Student");
        btnClear = new JButton("Clear");

        styleButton(btnSave, btnColor);
        styleButton(btnClear, new Color(149, 165, 166));

        btnPanel.add(btnSave);
        btnPanel.add(btnClear);

        formPanel.add(btnPanel, gbc);

        // ---------- ACTIONS ----------
        btnSave.addActionListener(e -> saveStudent());
        btnClear.addActionListener(e -> clearForm());

        // ---------- ADD TO FRAME ----------
        add(header, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ---------- SAVE STUDENT ----------
    void saveStudent() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO student (name, age, gender, batch, phone) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, txtName.getText());
            ps.setInt(2, Integer.parseInt(txtAge.getText()));
            ps.setString(3, rbMale.isSelected() ? "Male" : "Female");
            ps.setString(4, txtBatch.getText());
            ps.setString(5, txtPhone.getText());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Added Successfully 🎉");
            clearForm();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding student");
        }
    }

    // ---------- CLEAR FORM ----------
    void clearForm() {
        txtName.setText("");
        txtAge.setText("");
        txtBatch.setText("");
        txtPhone.setText("");
        rbMale.setSelected(false);
        rbFemale.setSelected(false);
    }

    // ---------- HELPERS ----------
    JLabel createLabel(String text, Font font) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        return lbl;
    }

    void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}

