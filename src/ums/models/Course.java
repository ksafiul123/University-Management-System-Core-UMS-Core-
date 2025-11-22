package ums.models;

public class Course {


    private String courseCode;
    private String courseTitle;
    private int maxStudents;

    public Course(int maxStudents, String courseTitle, String courseCode) {
        this.maxStudents = maxStudents;
        this.courseTitle = courseTitle;
        this.courseCode = courseCode;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getMaxStudents() {
        return maxStudents;
    }
}
