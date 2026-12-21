package university;

public class Enrollment {
    private String enrollmentId;
    private Student student;
    private Course course;
    private double grade;
    private boolean completed;
    public Enrollment() {
        this("Not assigned", null, null, 0.0, false);
    }
    public Enrollment(String enrollmentId, Student student, Course course,
                      double grade, boolean completed) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        setGrade(grade);
        this.completed = completed;
    }
    public String getEnrollmentId() {
        return enrollmentId;
    }
    public Student getStudent() {
        return student;
    }
    public Course getCourse() {
        return course;
    }
    public double getGrade() {
        return grade;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
    public void setGrade(double grade) {
        if (grade >= 0.0 && grade <= 100.0) {
            this.grade = grade;
        } else {
            System.out.println("Invalid grade. Grade must be between 0 and 100.");
        }
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    public String getGradeStatus() {
        if (grade >= 90) {
            return "Excellent";
        } else if (grade >= 75) {
            return "Good";
        } else if (grade >= 50) {
            return "Passed";
        } else {
            return "Failed";
        }
    }
    public void completeEnrollment() {
        if (grade >= 50) {
            this.completed = true;
            System.out.println("Enrollment " + enrollmentId + " has been completed.");
        } else {
            System.out.println("Enrollment cannot be completed because the grade is below 50.");
        }
    }
    public void displayInfo() {
        String studentName = (student == null) ? "Not assigned" : student.getName();
        String courseName = (course == null) ? "Not assigned" : course.getTitle();
        System.out.println("Enrollment ID: " + enrollmentId
                + ", Student: " + studentName
                + ", Course: " + courseName
                + ", Grade: " + grade
                + ", Status: " + getGradeStatus()
                + ", Completed: " + completed);
    }
}
