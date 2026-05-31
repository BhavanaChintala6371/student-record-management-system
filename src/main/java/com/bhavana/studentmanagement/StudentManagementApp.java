package com.bhavana.studentmanagement;

import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting application. Thank you!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("===== Student Record Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student By ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("===========================================");
    }

    private static void addStudent() {
        System.out.println();
        System.out.println("Add New Student");

        String name = readText("Enter student name: ");
        int age = readInt("Enter student age: ");
        String course = readText("Enter student course: ");
        String email = readText("Enter student email: ");

        Student student = new Student(name, age, course, email);

        boolean isAdded = studentDAO.addStudent(student);

        if (isAdded) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void viewAllStudents() {
        System.out.println();
        System.out.println("All Students");

        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void searchStudentById() {
        System.out.println();

        int id = readInt("Enter student ID to search: ");

        Student student = studentDAO.getStudentById(id);

        if (student != null) {
            System.out.println("Student found:");
            System.out.println(student);
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void updateStudent() {
        System.out.println();

        int id = readInt("Enter student ID to update: ");

        Student existingStudent = studentDAO.getStudentById(id);

        if (existingStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readText("Enter updated name: ");
        int age = readInt("Enter updated age: ");
        String course = readText("Enter updated course: ");
        String email = readText("Enter updated email: ");

        Student updatedStudent = new Student(id, name, age, course, email);

        boolean isUpdated = studentDAO.updateStudent(updatedStudent);

        if (isUpdated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void deleteStudent() {
        System.out.println();

        int id = readInt("Enter student ID to delete: ");

        boolean isDeleted = studentDAO.deleteStudent(id);

        if (isDeleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found or could not be deleted.");
        }
    }

    private static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(scanner.nextLine());
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }
}