public class Student {
    private String name;
    private String id;
    private String department;
    private String gender;
    private String year;
    private String block;
    private String room;
    private String bed;                              

    public Student(String name, String id, String department,
                   String gender, String year,
                   String block, String room, String bed) {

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

    public String toCSV() {
        return String.join(",", name, id, department, gender, year, block, room, bed);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', id='" + id + "', department='" + department +
                "', gender='" + gender + "', year='" + year + "', block='" + block +
                "', room='" + room + "', bed='" + bed + "'}";
    }


    public static void main(String[] args) {
        Student s = new Student("Alice", "S001", "Computer Science", "Female", "2nd Year", "Block A", "Room 12", "Bed 3");
        System.out.println(s);
    }
}