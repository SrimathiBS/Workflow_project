package com.workflow.model;

/** Simple record of an employee who can submit requests. */
public class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final String managerName;

    public Employee(int id, String name, String department, String managerName) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.managerName = managerName;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getManagerName() { return managerName; }

    @Override
    public String toString() {
        return String.format("Employee#%d [%s, %s, manager=%s]", id, name, department, managerName);
    }
}
