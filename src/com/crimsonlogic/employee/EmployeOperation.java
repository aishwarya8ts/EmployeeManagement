package com.crimsonlogic.employee;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeOperation {
    ArrayList<EmployeDetails> employeDetails = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    public void AddEmployee(){
        System.out.println("Enter the how many employee your going to add");
        EmployeDetails emp = null;
        int noOfEmployee = sc.nextInt();
        for (int i = 0; i < noOfEmployee; i++) {

            emp = new EmployeDetails();

            System.out.println("Enter Employee ID");
            emp.setEmpID(sc.nextInt());

            System.out.println("Enter Employee Name");
            emp.setEmpName(sc.next());

            System.out.println("Enter Employee Salary");
            emp.setSalary(sc.nextDouble());

            System.out.println("Enter Employee Experience");
            emp.setExperience(sc.nextDouble());

            System.out.println("Enter Employee Email");
            emp.setEmail(sc.next());

            employeDetails.add(emp);

            System.out.println(employeDetails);
        }

        System.out.println("Employees Added Successfully");
    }
    public void displayEmployees() {

        if (employeDetails.isEmpty()) {
            System.out.println("No Employees Found");
            return;
        }

        for (EmployeDetails emp : employeDetails) {
            System.out.println(emp);
        }
    }
    public void searchEmployee() {

        System.out.println("Enter Employee ID");
        int id = sc.nextInt();

        for (EmployeDetails emp : employeDetails) {

            if (emp.getEmpID() == id) {

                System.out.println(emp);
                return;
            }
        }

        System.out.println("Employee Not Found");
    }
    public void updateSalary() {

        System.out.println("Enter Employee ID");
        int id = sc.nextInt();

        for (EmployeDetails emp : employeDetails) {

            if (emp.getEmpID() == id) {

                System.out.println("Enter New Salary");
                emp.setSalary(sc.nextDouble());

                System.out.println("Salary Updated");
                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    public void deleteEmployee() {

        System.out.println("Enter Employee ID");
        int id = sc.nextInt();

        for (EmployeDetails emp : employeDetails) {

            if (emp.getEmpID() == id) {

                employeDetails.remove(emp);

                System.out.println("Employee Deleted");

                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    public void highestSalary() {

        if (employeDetails.isEmpty()) {
            System.out.println("No Employees");
            return;
        }

        EmployeDetails highest = employeDetails.get(0);

        for (EmployeDetails emp : employeDetails) {

            if (emp.getSalary() > highest.getSalary()) {
                highest = emp;
            }
        }

        System.out.println(highest);
    }

    public void experiencedEmployees() {

        for (EmployeDetails emp : employeDetails) {

            if (emp.getExperience() > 5) {

                System.out.println(emp);
            }
        }
    }
    public void sortBySalary() {

        employeDetails.sort((e1, e2) ->
                Double.compare(e1.getSalary(), e2.getSalary()));

        displayEmployees();
    }

    public void sortByName() {

        employeDetails.sort((e1, e2) ->
                e1.getEmpName().compareToIgnoreCase(e2.getEmpName()));

        displayEmployees();
    }

    public void averageSalary() {

        if (employeDetails.isEmpty()) {

            System.out.println("No Employees");

            return;
        }

        double sum = 0;

        for (EmployeDetails emp : employeDetails) {

            sum += emp.getSalary();
        }

        System.out.println("Average Salary : " + sum / employeDetails.size());
    }
    public EmployeDetails searchEmployeeById(int id) {

        for (EmployeDetails emp : employeDetails) {

            if (emp.getEmpID() == id) {
                return emp;
            }
        }

        return null;
    }

    public void countEmployees() {

        System.out.println("Total Employees : " + employeDetails.size());

    }
    public void employeeExists() {

        System.out.println("Enter Employee Name");
        String name = sc.next();

        boolean found = false;

        for (EmployeDetails emp : employeDetails) {

            if (emp.getEmpName().equalsIgnoreCase(name)) {

                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Employee Exists");
        } else {
            System.out.println("Employee Not Found");
        }
    }

    public void salaryGreaterThan80000() {

        boolean found = false;

        for (EmployeDetails emp : employeDetails) {

            if (emp.getSalary() > 80000) {

                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {

            System.out.println("No Employee Found");
        }
    }

    public void increaseSalary() {

        System.out.println("Enter Employee ID");
        int id = sc.nextInt();

        EmployeDetails emp = searchEmployeeById(id);

        if (emp != null) {

            double newSalary = emp.getSalary() + (emp.getSalary() * 0.10);

            emp.setSalary(newSalary);

            System.out.println("Salary Increased Successfully");

            System.out.println(emp);

        } else {

            System.out.println("Employee Not Found");
        }
    }

    public void lowestSalary() {

        if (employeDetails.isEmpty()) {

            System.out.println("No Employees");

            return;
        }

        EmployeDetails lowest = employeDetails.get(0);

        for (EmployeDetails emp : employeDetails) {

            if (emp.getSalary() < lowest.getSalary()) {

                lowest = emp;
            }
        }

        System.out.println(lowest);
    }

    public void aboveAverageSalary() {

        if (employeDetails.isEmpty()) {

            System.out.println("No Employees");

            return;
        }

        double sum = 0;

        for (EmployeDetails emp : employeDetails) {

            sum += emp.getSalary();
        }

        double average = sum / employeDetails.size();

        System.out.println("Average Salary : " + average);

        for (EmployeDetails emp : employeDetails) {

            if (emp.getSalary() > average) {

                System.out.println(emp);
            }
        }
    }

    public void sortSalaryDescending() {

        employeDetails.sort((e1, e2) ->
                Double.compare(e2.getSalary(), e1.getSalary()));

        displayEmployees();
    }
    public void topThreeSalary() {

        if (employeDetails.size() < 3) {

            System.out.println("Less than 3 Employees");

            return;
        }

        sortSalaryDescending();

        System.out.println("Top 3 Employees");

        for (int i = 0; i < 3; i++) {

            System.out.println(employeDetails.get(i));
        }
    }

    public void sortByExperience() {

        employeDetails.sort((e1, e2) ->
                Double.compare(e1.getExperience(), e2.getExperience()));

        displayEmployees();
    }

    public void salaryReport() {

        highestSalary();

        lowestSalary();

        averageSalary();
    }




}
