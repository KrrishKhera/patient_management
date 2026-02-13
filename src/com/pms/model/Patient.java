package com.pms.model;

public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String diagnosis;
    private String contactNo;

    // 🔹 Constructor used when INSERTING a new patient
    public Patient(String name, int age, String gender, String diagnosis, String contactNo) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.contactNo = contactNo;
    }

    // 🔹 Constructor used when FETCHING from database
    public Patient(int patientId, String name, int age, String gender, String diagnosis, String contactNo) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.contactNo = contactNo;
    }

    // 🔹 Getters
    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getDiagnosis() { return diagnosis; }
    public String getContactNo() { return contactNo; }
}
