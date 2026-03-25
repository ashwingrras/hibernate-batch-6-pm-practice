package org.example.modal_without_annotations.inheritance.single_table;

public class Employee extends Person {
    private String department;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
