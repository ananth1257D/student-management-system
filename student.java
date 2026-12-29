import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

class test {
    private int id;
    private String name;
    private int age;
    private String course;
    public test(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getCourse() {
        return course;
    }
    public void display() {
        System.out.println("ID: " + id +
                " | Name: " + name +
                " | Age: " + age +
                " | Course: " + course);
    }
    public String toFile() {
        return id + " " + name + " " + age + " " + course;
    }
}
public class student {
    static Scanner obj = new Scanner(System.in);
    static ArrayList<test> students = new ArrayList<>();
    static String fileName = "students.txt";
    public static void loadStudents() {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                return;
            }
            BufferedReader br = new BufferedReader(
                    new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(" ", -1);
                if (data.length == 4) {
                    test s = new test(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3]
                    );
                    students.add(s);
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
    public static void saveStudents() {
        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter(fileName));

            for (test s : students) {
                bw.write(s.toFile());
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    public static void addStudent() {
        System.out.println("Enter student id: ");
        int id = obj.nextInt();
        obj.nextLine();
        for (test s : students) {
            if (s.getId() == id) {
                System.out.println("Student id already exists");
                return;
            }
        }
        System.out.println("Enter student name: ");
        String name = obj.nextLine();
        System.out.println("Enter student age: ");
        int age = obj.nextInt();
        obj.nextLine();
        System.out.println("Enter course: ");
        String course = obj.nextLine();
        students.add(new test(id, name, age, course));
        saveStudents();
        System.out.println("Student added successfully");
    }
    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("no student records found");
            return;
        }
        System.out.println("--- STUDENT RECORDS ---");

        for (test s : students) {
            s.display();
        }
    }
    public static void updateStudent() {
        System.out.println("Enter student id to update: ");
        int id = obj.nextInt();
        obj.nextLine();
        for (test s : students) {
            if (s.getId() == id) {
                System.out.println("Enter new name: ");
                String name = obj.nextLine();
                System.out.println("Enter new age: ");
                int age = obj.nextInt();
                obj.nextLine();
                System.out.println("Enter new course: ");
                String course = obj.nextLine();
                students.set(
                    students.indexOf(s),
                    new test(id, name, age, course)
                );
                saveStudents();
                System.out.println("Student updated successfully");
                return;
            }
        }
        System.out.println("Student id not found");
    }
    public static void deleteStudent() {
        System.out.println("Enter student id to delete: ");
        int id = obj.nextInt();
        for (test s : students) {
            if (s.getId() == id) {
                students.remove(s);
                saveStudents();
                System.out.println("Student deleted successfully");
                return;
            }
        }
        System.out.println("Student id not found");
    }
    public static void main(String[] args) {
        loadStudents();
        int choice;
        do {
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");
            choice = obj.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Thank You application closed");
                    break;
                default:
                    System.out.println("invalid choice try again");
            }
        } while (choice != 5);
        obj.close();
    }
}
