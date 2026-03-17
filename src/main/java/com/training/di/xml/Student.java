package com.training.di.xml;


public class Student {

    // ── Fields ──────────────────────────────────────────────────────────────
    private int    studentId;
    private String name;
    private String course;
    private int    year;

    public Student() {
        System.out.println("[XML] Student bean created via No-Arg Constructor (Setter Injection path)");
    }

    public Student(int studentId, String name, String course, int year) {
        System.out.println("[XML] Student bean created via Parameterised Constructor (Constructor Injection path)");
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getCourse()    { return course; }
    public int    getYear()      { return year; }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        System.out.println("[XML] setCourse() called → " + course);
        this.course = course;
    }

    public void setYear(int year) {
        System.out.println("[XML] setYear() called → " + year);
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student {" +
               " studentId=" + studentId +
               ", name='"    + name    + '\'' +
               ", course='"  + course  + '\'' +
               ", year="     + year    +
               " }";
    }
}
