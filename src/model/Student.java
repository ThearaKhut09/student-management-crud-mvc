package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String major;
    private double gpa;

    public Student() {
    }

    public Student(int id, String name, String email, String major, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.major = major;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-20s | Email: %-25s | Major: %-15s | GPA: %.2f",
                            id, name, email, major, gpa);
    }
}


