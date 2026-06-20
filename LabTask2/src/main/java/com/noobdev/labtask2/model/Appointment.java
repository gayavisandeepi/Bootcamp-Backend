package com.noobdev.labtask2.model;

public class Appointment {
    private int id;
    private String patientName;
    private String doctorName;
    private Status status;

    public Appointment(int id, String patientName, String doctorName) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.status = Status.NEW;
    }

    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }


}
