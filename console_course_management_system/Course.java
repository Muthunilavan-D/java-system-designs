package oops;

public class Course {
    private int courseId;
    private String courseName;
    private int maxSeats;
    private int enrolledCount;

    public Course(int courseId, String courseName, int maxSeats) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.maxSeats = maxSeats;
        this.enrolledCount = 0;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public boolean hasSeat() {
        return enrolledCount < maxSeats;
    }

    public void enroll() {
        enrolledCount++;
    }

    public void drop() {
        enrolledCount--;
    }

    public int getEnrolledCount() {
        return enrolledCount;
    }

    public int getMaxSeats() {
        return maxSeats;
    }
}
