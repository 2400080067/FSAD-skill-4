package com.training.di.annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Student {

    // ── Fields ──────────────────────────────────────────────────────────────
    private int    studentId;
    private String name;
    private String course;
    private int    year;

    // ── No-Arg Constructor ───────────────────────────────────────────────────
    public Student() {
        System.out.println("[Annotation] Student bean created via No-Arg Constructor");
    }

    
    public Student(int studentId, String name, String course, int year) {
        System.out.println("[Annotation] Student bean created via Parameterised Constructor");
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    
    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getCourse()    { return course; }
    public int    getYear()      { return year; }

   
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name)         { this.name = name; }

   
    @Value("B.Sc Data Science")
    public void setCourse(String course) {
        System.out.println("[Annotation] setCourse() called via @Value → " + course);
        this.course = course;
    }

    
    @Value("3")
    public void setYear(int year) {
        System.out.println("[Annotation] setYear() called via @Value → " + year);
        this.year = year;
    }

    
    public String toString() {
        return "Student {" +
               " studentId=" + studentId +
               ", name='"    + name    + '\'' +
               ", course='"  + course  + '\'' +
               ", year="     + year    +
               " }";
    }
}
