package university;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== UNIVERSITY MANAGEMENT SYSTEM ===");
        Student student1 = new Student();
        System.out.println("\nEnter information for a student:");
        System.out.print("Student ID: ");
        student1.setStudentId(scanner.nextLine());
        System.out.print("Student name: ");
        student1.setName(scanner.nextLine());
        System.out.print("Student age: ");
        student1.setAge(Integer.parseInt(scanner.nextLine()));
        System.out.print("Student GPA (0.0 - 4.0): ");
        student1.setGpa(Double.parseDouble(scanner.nextLine()));
        student1.setActive(true);
        Student student2 = new Student("S102", "Daniel Brown", 20, 3.7, true);
        Student student3 = new Student("S103", "Amina Lee", 19, 3.2, true);
        System.out.println("\n--- Students ---");
        student1.displayInfo();
        student2.displayInfo();
        student3.displayInfo();
        System.out.println("\n--- Modifying student information ---");
        System.out.println("Name before modification: " + student2.getName());
        student2.setName("Daniel Smith");
        System.out.println("Name after modification: " + student2.getName());
        System.out.println("\n--- Student methods ---");
        System.out.println(student2.getName() + " eligible for scholarship: "
                + student2.isEligibleForScholarship());
        student3.deactivateAccount();
        System.out.println(student3.getName() + " active after deactivation: "
                + student3.isActive());
        Course course1 = new Course();
        course1.setCourseCode("CS101");
        course1.setTitle("Introduction to Programming");
        course1.setCredits(5);
        course1.setAvailableSeats(2);
        course1.setFee(75000.0);
        Course course2 = new Course("MATH201", "Linear Algebra", 4, 3, 65000.0);
        System.out.println("\n--- Courses ---");
        course1.displayInfo();
        course2.displayInfo();
        System.out.println("\n--- Course methods ---");
        System.out.println("Seats available for " + course1.getTitle()
                + ": " + course1.hasAvailableSeats());
        System.out.println("Available seats before reservation: "
                + course1.getAvailableSeats());
        course1.reserveSeat();
        System.out.println("Available seats after reservation: "
                + course1.getAvailableSeats());
        Enrollment emptyEnrollment = new Enrollment();
        Enrollment enrollment1 = new Enrollment(
                "E001", student2, course1, 92.0, false);
        System.out.println("\n--- Enrollments ---");
        emptyEnrollment.displayInfo();
        enrollment1.displayInfo();
        System.out.println("\n--- Enrollment methods ---");
        System.out.println("Grade status: " + enrollment1.getGradeStatus());
        System.out.println("Completed before method call: "
                + enrollment1.isCompleted());
        enrollment1.completeEnrollment();
        System.out.println("Completed after method call: "
                + enrollment1.isCompleted());
        System.out.println("\n--- Processing student array ---");
        Student[] students = {student1, student2, student3};
        for (int i = 0; i < students.length; i++) {
            System.out.println("Student " + (i + 1) + ":");
            students[i].displayInfo();
        }
        System.out.println("\nTotal Student objects created: "
                + Student.getTotalStudents());
        System.out.println("\n=== PROGRAM FINISHED ===");
        scanner.close();
    }
}
