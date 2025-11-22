package ums.models;

public class Student extends Person{

    private String major;
    private int creditsCompleted;

    public Student(String name, String email, String major, int creditsCompleted) {
        super(name, email);
        this.major = major;
        this.creditsCompleted = creditsCompleted;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getCreditsCompleted() {
        return creditsCompleted;
    }

    public void setCreditsCompleted(int creditsCompleted) {
        this.creditsCompleted = creditsCompleted;
    }

    @Override
    public String toString() {
        return "Student Information: " +
                "\nID: " + getID() +
                "\nName: " + getName() +
                "\nEmail: " + getEmail() +
                "\nMajor: " + major +
                "\nCredits Completed: " + creditsCompleted
                ;
    }
}
