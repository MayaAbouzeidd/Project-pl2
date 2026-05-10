package model;

public class Employee extends Person {

    private String department;
    private String role;
    private double salary;

    public Employee() {
    }

    public Employee(int id, String name, int age,
                    String department, String role, double salary) {
        super(id, name, age);
        this.department = department;
        this.role = role;
        this.salary = salary;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { if (salary > 0) this.salary = salary; }

    @Override
    public String displayInfo() {
        return super.displayInfo()
                + ", Department: " + department
                + ", Role: " + role
                + ", Salary: " + salary;
    }
}