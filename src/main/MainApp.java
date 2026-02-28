package main;

import dao.*;
import model.Student;
import exception.InvalidStudentDataException;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    // VALIDATION METHOD 
    public static void validate(Student s) throws InvalidStudentDataException {

        if (s.getName() == null || s.getName().trim().isEmpty() || s.getName().matches("\\d+")) {
            throw new InvalidStudentDataException("Name must not be empty or numeric.");
        }

        if (!s.getEmail().contains("@")) {
            throw new InvalidStudentDataException("Email must contain @ symbol.");
        }

        if (s.getAge() <= 0) {
            throw new InvalidStudentDataException("Age must be positive.");
        }

        if (!s.getMobile().matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile must contain exactly 10 digits.");
        }
    }

    // MENU 
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAOImpl();  // Runtime Polymorphism

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            try {

                switch (choice) {

                    case 1:
                        addStudent(dao);
                        break;

                    case 2:
                        viewStudents(dao);
                        break;

                    case 3:
                        updateStudent(dao);
                        break;

                    case 4:
                        deleteStudent(dao);
                        break;

                    case 5:
                        System.out.println("Exiting Program...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (InvalidStudentDataException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
    }

    // ADD
    private static void addStudent(StudentDAO dao) throws InvalidStudentDataException {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Mobile: ");
        String mobile = sc.nextLine();

        Student s = new Student(id, name, email, age, mobile);

        validate(s);
        dao.addStudent(s);
    }

    // VIEW
    private static void viewStudents(StudentDAO dao) {

        List<Student> students = dao.viewAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n---- STUDENT LIST ----");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // UPDATE 
    private static void updateStudent(StudentDAO dao) 
            throws InvalidStudentDataException {

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        if (!mobile.matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile must contain exactly 10 digits.");
        }

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        if (!email.contains("@")) {
            throw new InvalidStudentDataException("Invalid Email!");
        }

        dao.updateStudent(mobile, email);
    }
    // DELETE
    private static void deleteStudent(StudentDAO dao) {

        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        dao.deleteStudent(id);
    }
}