package com.crimsonlogic.employee.utility;

import com.crimsonlogic.employee.EmployeOperation;

import java.util.Scanner;

public class EmployeeMainHandler {
    Scanner sc = new Scanner(System.in);

    EmployeOperation eo = new EmployeOperation();
    public void EmployeeCURDOperation()

    {
        int choice;

        do {

            System.out.println("\n========== Employee Management ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Highest Salary Employee");
            System.out.println("7. Employees with Experience > 5 Years");
            System.out.println("8. Sort Salary (Ascending)");
            System.out.println("9. Sort By Name");
            System.out.println("10. Average Salary");
            System.out.println("11. Count Employees");
            System.out.println("12. Check Employee Exists");
            System.out.println("13. Employees Salary > 80000");
            System.out.println("14. Increase Salary by 10%");
            System.out.println("15. Lowest Salary Employee");
            System.out.println("16. Above Average Salary Employees");
            System.out.println("17. Sort Salary (Descending)");
            System.out.println("18. Sort By Experience");
            System.out.println("19. Top 3 Highest Paid Employees");
            System.out.println("20. Salary Report");
            System.out.println("21. Exit");
            System.out.println("Enter Choice");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    eo.AddEmployee();
                    break;

                case 2:
                    eo.displayEmployees();
                    break;

                case 3:
                    eo.searchEmployee();
                    break;

                case 4:
                    eo.updateSalary();
                    break;

                case 5:
                    eo.deleteEmployee();
                    break;

                case 6:
                    eo.highestSalary();
                    break;

                case 7:
                    eo.experiencedEmployees();
                    break;

                case 8:
                    eo.sortBySalary();
                    break;

                case 9:
                    eo.sortByName();
                    break;

                case 10:
                    eo.averageSalary();
                    break;

                case 11:
                    eo.countEmployees();
                    break;

                case 12:
                    eo.employeeExists();
                    break;

                case 13:
                    eo.salaryGreaterThan80000();
                    break;

                case 14:
                    eo.increaseSalary();
                    break;

                case 15:
                    eo.lowestSalary();
                    break;

                case 16:
                    eo.aboveAverageSalary();
                    break;

                case 17:
                    eo.sortSalaryDescending();
                    break;

                case 18:
                    eo.sortByExperience();
                    break;

                case 19:
                    eo.topThreeSalary();
                    break;

                case 20:
                    eo.salaryReport();
                    break;

                case 21:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 11);
    }
}

