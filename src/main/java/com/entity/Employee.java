package com.entity;

public class Employee {

    private int empId;
    private String empName;
    private String empEmail;
    private Student std;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpEmail() {
        return empEmail;
    }

    public void setEmpEmail(String empEmail) {
        this.empEmail = empEmail;
    }

    public Student getStd() {
        return std;
    }

    public void setStd(Student std) {
        this.std = std;
    }

    public Employee(int empId, String empName, String empEmail, Student std) {
        this.empId = empId;
        this.empName = empName;
        this.empEmail = empEmail;
        this.std = std;
    }

    public Employee() {
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName=" + empName +
                ", empEmail=" + empEmail +
                ", std=" + std +
                '}';
    }

}
