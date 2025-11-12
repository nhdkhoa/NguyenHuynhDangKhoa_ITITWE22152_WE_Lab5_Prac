package com.student.model;

import java.sql.Timestamp;

public class Student {
    private int id;
    private String studentCode;
    private String fullName;
    private String email;
    private String major;
    private Timestamp createdAt;

    public Student() {}
    public Student(String studentCode, String fullName, String email, String major) {
        this.studentCode = studentCode; this.fullName = fullName;
        this.email = email; this.major = major;
    }
    public Student(int id, String studentCode, String fullName, String email,
                   String major, Timestamp createdAt) {
        this.id = id; this.studentCode = studentCode; this.fullName = fullName;
        this.email = email; this.major = major; this.createdAt = createdAt;
    }

    // Getters & setters
    public int getId() { return id; }                     public void setId(int id){ this.id=id; }
    public String getStudentCode(){ return studentCode; } public void setStudentCode(String v){ this.studentCode=v; }
    public String getFullName(){ return fullName; }       public void setFullName(String v){ this.fullName=v; }
    public String getEmail(){ return email; }             public void setEmail(String v){ this.email=v; }
    public String getMajor(){ return major; }             public void setMajor(String v){ this.major=v; }
    public Timestamp getCreatedAt(){ return createdAt; }  public void setCreatedAt(Timestamp v){ this.createdAt=v; }
}
