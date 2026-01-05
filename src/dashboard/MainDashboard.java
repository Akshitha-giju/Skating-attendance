package dashboard;

import javax.swing.*;
import java.awt.*;
import student.AddStudentForm;
import student.ViewStudentForm;
import attendance.MarkAttendanceForm;
import attendance.AttendanceReportForm;


public class MainDashboard extends JFrame {

    public MainDashboard() {

        // ---------- FRAME ----------
        setTitle("Skating Attendance System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // FULL WINDOW FRAME
        setLayout(new BorderLayout());

        // ---------- COLORS ----------
        Color headerColor = new Color(45, 62, 80);        // Dark Blue
        Color sidebarColor = new Color(236, 240, 241);   // Light Grey
        Color buttonColor = new Color(52, 152, 219);     // Blue
        Color logoutColor = new Color(231, 76, 60);      // Red
        Color contentBg = Color.WHITE;

        // ---------- HEADER ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(100, 70));
        header.setBackground(headerColor);

        JLabel title = new JLabel("Skating Attendance System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        header.add(title, BorderLayout.CENTER);

        // ---------- SIDEBAR ----------
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, 100));
        sidebar.setBackground(sidebarColor);
        sidebar.setLayout(new GridLayout(6, 1, 15, 15));
        sidebar.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        Font btnFont = new Font("Segoe UI", Font.BOLD, 15);

        JButton btnAddStudent = createButton("Add Student", buttonColor, btnFont);
        JButton btnViewStudent = createButton("View Students", buttonColor, btnFont);
        JButton btnMarkAttendance = createButton("Mark Attendance", buttonColor, btnFont);
        JButton btnAttendanceReport = createButton("Attendance Report", buttonColor, btnFont);
        JButton btnLogout = createButton("Logout", logoutColor, btnFont);

        sidebar.add(btnAddStudent);
        sidebar.add(btnViewStudent);
        sidebar.add(btnMarkAttendance);
        sidebar.add(btnAttendanceReport);
        sidebar.add(btnLogout);

        // ---------- CONTENT ----------
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(contentBg);

        JLabel welcome = new JLabel("Welcome to Skating Attendance System");
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        welcome.setForeground(new Color(80, 80, 80));

        content.add(welcome);

        // ---------- ADD TO FRAME ----------
        add(header, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        
     // ---------- BUTTON ACTIONS ----------
        btnAddStudent.addActionListener(e -> new AddStudentForm());
        btnViewStudent.addActionListener(e -> new ViewStudentForm());
        btnMarkAttendance.addActionListener(e -> new MarkAttendanceForm());
        btnAttendanceReport.addActionListener(e -> new AttendanceReportForm());

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });


        setVisible(true);
    }

    // ---------- BUTTON STYLE METHOD ----------
    private JButton createButton(String text, Color bg, Font font) {
        JButton btn = new JButton(text);
        btn.setFont(font);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        return btn;
    }

    public static void main(String[] args) {
        new MainDashboard();
    }
}

