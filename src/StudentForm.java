import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentForm extends JFrame {
    JTextField txtName, txtID, txtDept;
    JTextField txtBlock, txtRoom, txtBed;
    JComboBox<String> comboGender, comboYear;
    JButton btnSave;
    JButton btnBack;

    public StudentForm() {
        setTitle("Student Registration");
        setSize(500, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 2, 10, 10));

        panel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Student ID:"));
        txtID = new JTextField();
        panel.add(txtID);

        panel.add(new JLabel("Department:"));
        txtDept = new JTextField();
        panel.add(txtDept);

        panel.add(new JLabel("Gender:"));
        comboGender = new JComboBox<>(new String[]{"Male", "Female"});
        panel.add(comboGender);

        panel.add(new JLabel("Year:"));
        comboYear = new JComboBox<>(new String[]{"1", "2", "3", "4", "5"});
        panel.add(comboYear);

        panel.add(new JLabel("Dorm Block:"));
        txtBlock = new JTextField();
        panel.add(txtBlock);

        panel.add(new JLabel("Room Number:"));
        txtRoom = new JTextField();
        panel.add(txtRoom);

        panel.add(new JLabel("Bed Number:"));
        txtBed = new JTextField();
        panel.add(txtBed);

        btnSave = new JButton("Register Student");
        btnBack = new JButton("Back");

        panel.add(btnSave);
        panel.add(btnBack);

        add(panel);

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = txtName.getText();
                    String id = txtID.getText();

                    if (!id.startsWith("UGR")) {
                        throw new Exception("Student ID must start with UGR");
                    }

                    String dept = txtDept.getText();
                    String gender = comboGender.getSelectedItem().toString();
                    String year = comboYear.getSelectedItem().toString();
                    String block = txtBlock.getText();
                    String room = txtRoom.getText();
                    String bed = txtBed.getText();

                    if (name.isEmpty() || id.isEmpty() || dept.isEmpty()
                            || block.isEmpty() || room.isEmpty() || bed.isEmpty()) {
                        throw new Exception("Please Fill All Fields");
                    }

                    ArrayList<Student> students = FileManager.loadStudents();
                    for (Student s : students) {
                        int count = 0;
                        for (Student st : students) {
                            if (st.getBlock().equalsIgnoreCase(block)
                                    && st.getRoom().equals(room)) {
                                count++;
                            }
                        }
                        if (count >= 4) {
                            throw new Exception("Room is Full!");
                        }
                        if (s.getId().equals(id)) {
                            throw new Exception("Student ID Already Exists!");
                        }
                        if (s.getBlock().equalsIgnoreCase(block)
                                && s.getRoom().equals(room)
                                && s.getBed().equals(bed)) {
                            throw new Exception("Bed Already Occupied!");
                        }
                    }

                    Student student = new Student(
                            name, id, dept, gender, year, block, room, bed
                    );
                    FileManager.saveStudent(student);
                    JOptionPane.showMessageDialog(null,
                            "Student Registered Successfully");
                    clearFields();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void clearFields() {
        txtName.setText("");
        txtID.setText("");
        txtDept.setText("");
        txtBlock.setText("");
        txtRoom.setText("");
        txtBed.setText("");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentForm());
    }
}