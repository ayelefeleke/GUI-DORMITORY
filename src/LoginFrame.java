import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnStudentLookup;
    JButton btnLogin;

    public LoginFrame() {

        ImageIcon icon = new ImageIcon("logo.png");
        setIconImage(icon.getImage());

        setTitle("Dormitory Login System");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    
        ImageIcon logo = new ImageIcon("logo.png");
        Image img = logo.getImage();
        Image resized = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        logo = new ImageIcon(resized);


        JLabel logoLabel = new JLabel(logo);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        JLabel titleLabel = new JLabel("ASTU Smart Dormitory Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);


        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.add(logoLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10))); // spacing
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);


        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        txtUser = new JTextField();
        panel.add(txtUser);

        panel.add(new JLabel("Password:"));
        txtPass = new JPasswordField();
        panel.add(txtPass);

        btnStudentLookup = new JButton("Student Dorm Lookup");
        btnStudentLookup.setFont(new Font("Arial", Font.BOLD, 14));
        btnStudentLookup.setBackground(Color.blue);

        btnLogin = new JButton("Login");
        btnLogin.setBackground(Color.GREEN);

        panel.add(btnStudentLookup);
        panel.add(btnLogin);

        add(panel, BorderLayout.CENTER);


        btnStudentLookup.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new StudentLookupFrame();
            }
        });

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUser.getText();
                String password = new String(txtPass.getPassword());

                if (username.equals("admin") && password.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                    dispose();
                    new Dashboard();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginFrame();
    }
}
