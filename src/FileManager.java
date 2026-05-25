import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String FILE_NAME = "students.txt";

    
    public static void saveStudent(Student s) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(s.toCSV());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    
    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 8) {
                    Student s = new Student(
                            data[0].trim(),
                            data[1].trim(),
                            data[2].trim(),
                            data[3].trim(),
                            data[4].trim(),
                            data[5].trim(),
                            data[6].trim(),
                            data[7].trim()
                    );
                    list.add(s);
                } else {
                    System.out.println("Invalid student record: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No file found yet.");
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }
        return list;
    }

    
    public static void overwriteStudents(ArrayList<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Overwrite Error: " + e.getMessage());
        }
    }
    public static void deleteStudentById(String id) {
        ArrayList<Student> students = loadStudents();
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (removed) {
            overwriteStudents(students);
            System.out.println("Deleted student with ID: " + id);
        } else {
            System.out.println("No student found with ID: " + id);
        }
    }

    
    public static void addSampleStudents() {
        saveStudent(new Student("Alice", "S001", "Computer Science", "Female", "2nd Year", "Block A", "Room 12", "Bed 3"));
        saveStudent(new Student("Bob", "S002", "Mathematics", "Male", "3rd Year", "Block B", "Room 22", "Bed 1"));
        saveStudent(new Student("Charlie", "S003", "Physics", "Male", "1st Year", "Block C", "Room 5", "Bed 2"));
    }

    public static void main(String[] args) {
        // Add sample students if file is empty
        ArrayList<Student> students = loadStudents();
        if (students.isEmpty()) {
            addSampleStudents();
        }

        System.out.println("Loaded Students:");
        for (Student st : loadStudents()) {
            System.out.println(st);
        }

        
        deleteStudentById("S002");

        System.out.println("\nAfter Deletion:");
        for (Student st : loadStudents()) {
            System.out.println(st);
        }
    }
}