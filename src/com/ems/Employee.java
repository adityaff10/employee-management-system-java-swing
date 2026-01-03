package com.ems;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;
    private String position;

    // Constructors
    public Employee() {}

    public Employee(String name, double salary, String department, String position) {
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.position = position;
    }

    public Employee(int id, String name, double salary, String department, String position) {
        this(name, salary, department, position);
        this.id = id;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(String department) { this.department = department; }
    public void setPosition(String position) { this.position = position; }
}
