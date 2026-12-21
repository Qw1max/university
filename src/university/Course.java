package university;
public class Course {
    private String courseCode;
    private String title;
    private int credits;
    private int availableSeats;
    private double fee;
    public Course() {
        this("N/A", "Untitled Course", 1, 0, 0.0);
    }
    public Course(String courseCode, String title, int credits,
                  int availableSeats, double fee) {
        this.courseCode = courseCode;
        this.title = title;
        setCredits(credits);
        setAvailableSeats(availableSeats);
        setFee(fee);
    }
    public String getCourseCode() {
        return courseCode;
    }
    public String getTitle() {
        return title;
    }
    public int getCredits() {
        return credits;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    public double getFee() {
        return fee;
    }
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setCredits(int credits) {
        if (credits >= 1 && credits <= 6) {
            this.credits = credits;
        } else {
            System.out.println("Invalid credits. Enter a value from 1 to 6.");
        }
    }
    public void setAvailableSeats(int availableSeats) {
        if (availableSeats >= 0) {
            this.availableSeats = availableSeats;
        } else {
            System.out.println("Available seats cannot be negative.");
        }
    }
    public void setFee(double fee) {
        if (fee >= 0) {
            this.fee = fee;
        } else {
            System.out.println("Course fee cannot be negative.");
        }
    }
    public boolean hasAvailableSeats() {
        return availableSeats > 0;
    }
    public void reserveSeat() {
        if (hasAvailableSeats()) {
            this.availableSeats--;
            System.out.println("One seat has been reserved for " + title + ".");
        } else {
            System.out.println("No seats are available for " + title + ".");
        }
    }
    public void displayInfo() {
        System.out.println("Course: " + title
                + ", Code: " + courseCode
                + ", Credits: " + credits
                + ", Available seats: " + availableSeats
                + ", Fee: " + fee);
    }
}
