import java.util.*;
import java.io.*;

interface StudentOperations {
    void enroll(Student s);
    void assignGrade(int id, double grade);
    void searchStudent(int id);
    void generateReport();
}

abstract class Student {
    int id;
    String name;
    double grade;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void display();
}

class CollegeStudent extends Student {
    CollegeStudent(int id, String name) {
        super(id, name);
    }

    void display() {
        System.out.println(id + " " + name + " " + grade);
    }
}

public class StudentManagementSystem implements StudentOperations {

    ArrayList<Student> students = new ArrayList<>();

    public void enroll(Student s) {
        students.add(s);
        saveData();
        System.out.println("Student enrolled successfully");
    }

    public void assignGrade(int id, double grade) {
        for (Student s : students) {
            if (s.id == id) {
                s.grade = grade;
                saveData();
                System.out.println("Grade assigned");
                return;
            }
        }
        System.out.println("Student not found");
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found");
    }

    public void generateReport() {
        for (Student s : students)
            s.display();
    }

    void saveData() {
        try {
            PrintWriter pw = new PrintWriter("students.txt");
            for (Student s : students)
                pw.println(s.id + "," + s.name + "," + s.grade);
            pw.close();
        } catch (Exception e) {
            System.out.println("File error");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sm = new StudentManagementSystem();

        while (true) {
            System.out.println("\n1.Enroll 2.Grade 3.Search 4.Report 5.Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    sm.enroll(new CollegeStudent(id, name));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();

                    sm.assignGrade(sid, grade);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    sm.searchStudent(sc.nextInt());
                    break;

                case 4:
                    sm.generateReport();
                    break;

                case 5:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
