package com.crimsonlogic.employee;

public class EmployeDetails {
    private String EmpName;
    private int EmpID;
    private double Salary;
    private double Experience;
    private String Email;
    private String Department;

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    public String getEmpName() {
        return EmpName;
    }

    public void setEmpName(String empName) {
        EmpName = empName;
    }

    public int getEmpID() {
        return EmpID;
    }

    public void setEmpID(int empID) {
        EmpID = empID;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }

    public double getExperience() {
        return Experience;
    }

    public void setExperience(double experience) {
        Experience = experience;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    @Override
    public String toString() {
        return "EmployeDetails{" +
                "EmpName='" + EmpName + '\'' +
                ", EmpID=" + EmpID +
                ", Salary=" + Salary +
                ", Experience=" + Experience +
                ", Department=" + Department +
                ", Email='" + Email + '\'' +
                '}';
    }
}
