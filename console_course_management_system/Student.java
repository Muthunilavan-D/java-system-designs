package oops;

import java.util.ArrayList;

public class Student {
    private int studentId;
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public boolean enrollCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public boolean dropCourse(Course course) {
        return courses.remove(course);
    }
}
