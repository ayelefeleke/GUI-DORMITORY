import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

// ✅ Student class
class Student implements Serializable {
    private String name, id, department, gender, year, block, room, bed;

    public Student(String name, String id, String department, String gender,
                   String year, String block, String room, String bed) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.gender = gender;
        this.year = year;
        this.block = block;
        this.room = room;
        this.bed = bed;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getDepartment() { return department; }
    public String getGender() { return gender; }
    public String getYear() { return year; }
    public String getBlock() { return block; }
    public String getRoom() { return room; }
    public String getBed() { return bed; }
}

// ✅ FileManager class
class FileManager {
    private static final String FILE_NAME = "students.dat";

    @SuppressWarnings("unchecked")
    public static ArrayList<Student> loadStudents() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Student>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void overwriteStudents(ArrayList<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// ✅ StudentTableFrame class
public class StudentTableFrame extends JFrame {
    JTable table;
    DefaultTableModel model;
    JButton btnDelete;
    JButton btnRefresh;
    JButton btnSearch;
    JButton btnBack;

    public StudentTableFrame() {
        setTitle("All Registered Students");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Name", "ID", "Department", "Gender", "Year", "Block", "Room", "Bed"
        });

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scrollPane = new JScrollPane(table);
        loadData();

        JPanel bottomPanel = new JPanel();
        btnDelete = new JButton("Delete Student");
        btnRefresh = new JButton("Refresh");
        btnSearch = new JButton("Search Student");
        btnBack = new JButton("Back");

        bottomPanel.add(btnDelete);
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnSearch);
        bottomPanel.add(btnBack);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Refresh button
        btnRefresh.addActionListener(e -> loadData());

        // Delete button
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String idToDelete = model.getValueAt(row, 1).toString();
                ArrayList<Student> students = FileManager.loadStudents();
                students.removeIf(s -> s.getId().equals(idToDelete));
                FileManager.overwriteStudents(students);
                loadData();
                JOptionPane.showMessageDialog(null, "Student Deleted Successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Select Student First");
            }
        });

        // Search button
        btnSearch.addActionListener(e -> {
            String searchID = JOptionPane.showInputDialog("Enter Student ID:");
            boolean found = false;
            for (int i = 0; i < model.getRowCount(); i++) {
                String id = model.getValueAt(i, 1).toString();
                if (id.equals(searchID)) {
                    table.setRowSelectionInterval(i, i);
                    found = true;
                    break;
                }
            }
            if (!found) {
                JOptionPane.showMessageDialog(null, "Student Not Found");
            }
        });

        // Back button
        btnBack.addActionListener(e -> dispose());

        setVisible(true);
    }

    public void loadData() {
        model.setRowCount(0);
        ArrayList<Student> students = FileManager.loadStudents();
        for (Student s : students) {
            model.addRow(new Object[]{
                    s.getName(), s.getId(), s.getDepartment(), s.getGender(),
                    s.getYear(), s.getBlock(), s.getRoom(), s.getBed()
            });
        }
    }

    // ✅ Run directly
    public static void main(String[] args) {
        // Add some sample students if file is empty
        ArrayList<Student> students = FileManager.loadStudents();
        if (students.isEmpty()) {
            students.add(new Student("Alice", "S001", "CS", "Female", "2", "A", "101", "1"));
            students.add(new Student("Bob", "S002", "Math", "Male", "3", "B", "202", "2"));
            FileManager.overwriteStudents(students);
        }
        SwingUtilities.invokeLater(StudentTableFrame::new);
    }
}