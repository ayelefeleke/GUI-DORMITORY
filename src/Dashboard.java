import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {
    JButton btnAddStudent;
    JButton btnViewStudents;
    JButton btnStudentLookup;
    JButton btnLogout;

    public Dashboard() {
        setTitle("ASTU Dormitory Dashboard");
        setSize(500, 400);

        ImageIcon icon = new ImageIcon("logo.png");
        setIconImage(icon.getImage());

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        JLabel lblTotalStudents = new JLabel("Total Students: 0");
        lblTotalStudents.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel lblWelcome = new JLabel("Welcome, Dormitory Proctor");
        lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel northPanel = new JPanel(new GridLayout(2, 1));
        northPanel.add(lblWelcome);
        northPanel.add(lblTotalStudents);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 20, 20));

        btnAddStudent = new JButton("Register Student");
        btnViewStudents = new JButton("View Students");
        btnStudentLookup = new JButton("Student Dorm Lookup");
        btnLogout = new JButton("Logout");

        Font buttonFont = new Font("Arial", Font.BOLD, 18);

        btnAddStudent.setFont(buttonFont);
        btnViewStudents.setFont(buttonFont);
        btnStudentLookup.setFont(buttonFont);
        btnLogout.setFont(buttonFont);

        btnAddStudent.setBackground(Color.BLUE);
        btnViewStudents.setBackground(Color.GREEN);
        btnStudentLookup.setBackground(Color.ORANGE);
        btnLogout.setBackground(Color.RED);

        btnAddStudent.setForeground(Color.WHITE);
        btnViewStudents.setForeground(Color.WHITE);
        btnStudentLookup.setForeground(Color.WHITE);
        btnLogout.setForeground(Color.WHITE);

        panel.add(btnAddStudent);
        panel.add(btnViewStudents);
        panel.add(btnStudentLookup);
        panel.add(btnLogout);

    
        add(northPanel, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

    
        btnAddStudent.addActionListener(e -> new StudentForm());
        btnViewStudents.addActionListener(e -> new StudentTableFrame());
        btnStudentLookup.addActionListener(e -> new StudentLookupFrame());
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Dashboard::new);
    }
}