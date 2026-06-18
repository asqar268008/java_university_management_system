import Models.Administrator;
import Models.HeadOfDepartment;
import Models.Professor;
import Models.Student;
import java.util.*;

public class MainClass {
    public static void main(String[] args) {
        System.out.println("University Management System");
        System.out.println("----------------------------");
        
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add Student \n2. Add Professor \n3. Head of Department \n4. Add Administrator \n5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> {
                    // Add Student
                    System.out.print("Enter a number of students to add: ");
                    int numStudents = scanner.nextInt();
                    ArrayList<Student> students = new ArrayList<>();
                    for (int i = 0; i < numStudents; i++) {
                        System.out.print("Enter Student Name: ");
                        String studentName = scanner.next();
                        System.out.print("Enter Student ID: ");
                        int studentId = scanner.nextInt();
                        students.add(new Student(studentName, studentId));
                    }
                    for (Student student : students) {
                        student.displayInfo();
                        student.evaluatePerformance();
                        student.trackAttendance();
                    }
                }

                case 2 -> {
                    // Add Professor
                    System.out.print("Enter a number of professors to add: ");
                    int numProfessors = scanner.nextInt();
                    ArrayList<Professor> professors = new ArrayList<>();
                    for (int i = 0; i < numProfessors; i++) {
                        System.out.print("Enter Professor Name: ");
                        String professorName = scanner.next();
                        System.out.print("Enter Professor ID: ");
                        int professorId = scanner.nextInt();
                        professors.add(new Professor(professorName, professorId));
                    }
                    for (Professor professor : professors) {
                        professor.displayInfo();
                        professor.calculateSalary();
                        professor.conductResearch();
                        professor.evaluatePerformance();
                        professor.trackAttendance();
                    }
                }

                case 3 -> {
                    // Head of Department
                    System.out.print("Enter Head of Department Name: ");
                    String headName = scanner.next();
                    System.out.print("Enter Head of Department ID: ");
                    int headId = scanner.nextInt();
                    HeadOfDepartment headOfDepartment = new HeadOfDepartment(headName, headId);
                    headOfDepartment.displayInfo();
                    headOfDepartment.calculateSalary();
                    headOfDepartment.trackAttendance();
                    headOfDepartment.conductMeeting();
                }

                case 4 -> {
                    // Add Administrator
                    System.out.print("Enter Administrator Name: ");
                    String adminName = scanner.next();
                    System.out.print("Enter Administrator ID: ");
                    int adminId = scanner.nextInt();
                    Administrator administrator = new Administrator(adminName, adminId);
                    administrator.displayInfo();
                    administrator.calculateSalary();
                    administrator.trackAttendance();
                    administrator.conductMeeting();
                }

                case 5 -> {
                    // Exit
                    System.out.println("Exiting the program.");
                    scanner.close();
                    return;
                }

                default -> {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
}