package university;
public class Student {
    private String studentId;
    private String name;
    private int age;
    private double gpa;
    private boolean active;
    private static int totalStudents = 0;
    public Student() {
        this("Not assigned", "Unknown", 18, 0.0, true);
    }
    public Student(String studentId, String name, int age, double gpa, boolean active) {
        this.studentId = studentId;
        this.name = name;
        setAge(age);
        setGpa(gpa);
        this.active = active;
        totalStudents++;
    }
    public String getStudentId() {
        return studentId;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public double getGpa() {
        return gpa;
    }
    public boolean isActive() {
        return active;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age. Age must be between 16 and 100.");
        }
    }
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA. GPA must be between 0.0 and 4.0.");
        }
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public boolean isEligibleForScholarship() {
        return gpa >= 3.5 && active;
    }
    public void deactivateAccount() {
        this.active = false;
    }
    public static int getTotalStudents() {
        return totalStudents;
    }
    public void displayInfo() {
        System.out.println("Student ID: " + studentId
                + ", Name: " + name
                + ", Age: " + age
                + ", GPA: " + gpa
                + ", Active: " + active);
    }
}
