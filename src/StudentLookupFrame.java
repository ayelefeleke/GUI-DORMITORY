import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentLookupFrame extends JFrame {

    JTextField txtID;
    JLabel lblName;
    JLabel lblBlock;
    JLabel lblRoom;
    JLabel lblBed;
    JButton btnSearch;
    JButton btnBack;

    public StudentLookupFrame() {
    
        try {
            ImageIcon icon = new ImageIcon("logo.png");
            setIconImage(icon.getImage());
        } catch (Exception e) {
            System.out.println("Logo not found");
        }

        setTitle("Student Dorm Lookup");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

    
        JLabel title = new JLabel("Student Dormitory Lookup", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtID = new JTextField(20);
        btnSearch = new JButton("Search");
        btnSearch.setBackground(Color.GREEN);
        btnBack = new JButton("Back");
        btnBack.setBackground(Color.RED);

        lblName = new JLabel("Name: ");
        lblBlock = new JLabel("Block: ");
        lblRoom = new JLabel("Room: ");
        lblBed = new JLabel("Bed: ");

        Font infoFont = new Font("Arial", Font.BOLD, 16);
        lblName.setFont(infoFont);
        lblBlock.setFont(infoFont);
        lblRoom.setFont(infoFont);
        lblBed.setFont(infoFont);

        gbc.gridx = 0; gbc.gridy = 0;
        centerPanel.add(new JLabel("Enter Student ID:"), gbc);

        gbc.gridx = 1;
        centerPanel.add(txtID, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(btnSearch, gbc);

        gbc.gridx = 1;
        centerPanel.add(btnBack, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        centerPanel.add(lblName, gbc);

        gbc.gridx = 1;
        centerPanel.add(lblBlock, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        centerPanel.add(lblRoom, gbc);

        gbc.gridx = 1;
        centerPanel.add(lblBed, gbc);

        add(centerPanel, BorderLayout.CENTER);


        btnSearch.addActionListener(e -> {
            String searchID = txtID.getText().trim();
            ArrayList<Student> students = FileManager.loadStudents();
            boolean found = false;

            for (Student s : students) {
                if (s.getId().equalsIgnoreCase(searchID)) {
                    lblName.setText("Name: " + s.getName());
                    lblBlock.setText("Block: " + s.getBlock());
                    lblRoom.setText("Room: " + s.getRoom());
                    lblBed.setText("Bed: " + s.getBed());
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(null, "Student Not Found");
            }
        });

        btnBack.addActionListener(e -> dispose());

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentLookupFrame());
    }
}