package com.student;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentDAO dao = new studentDAO();
        int choice;

        do {
            System.out.println("\n--- Student Database Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Class: ");
                    String cls = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Marks: ");
                    int marks = sc.nextInt();
                    dao.addStudent(new Student(roll, name, cls, age, marks));
                    break;

                case 2:
                    List<Student> students = dao.getAllStudents();
                    System.out.println("\n--- All Students ---");
                    for (Student s : students) {
                        System.out.println(s.getRollNo() + " | " + s.getName() + " | " + s.getStudentClass() + " | " + s.getAge() + " | " + s.getMarks());
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();
                    Student s = dao.getStudent(searchRoll);
                    if (s != null) {
                        System.out.println(s.getRollNo() + " | " + s.getName() + " | " + s.getStudentClass() + " | " + s.getAge() + " | " + s.getMarks());
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll No to update: ");
                    int updateRoll = sc.nextInt();
                    sc.nextLine();
                    Student studentToUpdate = dao.getStudent(updateRoll);
                    if (studentToUpdate != null) {
                        System.out.print("New Name: ");
                        studentToUpdate.setName(sc.nextLine());
                        System.out.print("New Class: ");
                        studentToUpdate.setStudentClass(sc.nextLine());
                        System.out.print("New Age: ");
                        studentToUpdate.setAge(sc.nextInt());
                        System.out.print("New Marks: ");
                        studentToUpdate.setMarks(sc.nextInt());
                        dao.updateStudent(studentToUpdate);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll No to delete: ");
                    int deleteRoll = sc.nextInt();
                    dao.deleteStudent(deleteRoll);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
