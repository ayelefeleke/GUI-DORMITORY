import java.io.*;
import java.util.ArrayList;

// Student class
class Student {
    private String id;
    private String name;
    private String age;
    private String dorm;
    private String room;
    private String phone;
    private String email;
    private String gender;

    public Student(String id, String name, String age, String dorm,
                   String room, String phone, String email, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dorm = dorm;
        this.room = room;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
    }

    // For saving to file
    public String toCSV() {
        return String.join(",", id, name, age, dorm, room, phone, email, gender);
    }

    // For displaying in console
    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "', age='" + age +
                "', dorm='" + dorm + "', room='" + room + "', phone='" + phone +
                "', email='" + email + "', gender='" + gender + "'}";
    }
}

// FileManager class
class FileManager {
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
}

// Test class with main method
public class FileManagerTest {
    public static void main(String[] args) {
        // Create a sample student
        Student s = new Student("1", "John Doe", "20", "Dorm A", "101",
                "123456789", "john@example.com", "Male");

        // Save student
        FileManager.saveStudent(s);

        // Load students
        ArrayList<Student> students = FileManager.loadStudents();
        for (Student st : students) {
            System.out.println(st);
        }
    }
}