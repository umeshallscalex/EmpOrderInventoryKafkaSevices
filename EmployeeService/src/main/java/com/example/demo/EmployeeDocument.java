package com.example.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employees")
public class
EmployeeDocument {

    @Id
    private Integer empId;
    private String empName;
    private int departmentID;
    private Double salary;

    public EmployeeDocument() {
    }

    private EmployeeDocument(Integer empId, String empName, int departmentID, Double salary) {
        this.empId = empId;
        this.empName = empName;
        this.departmentID = departmentID;
        this.salary = salary;
    }

    public static EmployeeDocument from(Employee employee) {
        return new EmployeeDocument(
                employee.getEmpId(),
                employee.getEmpName(),
                employee.getDepartmentID(),
                employee.getSalary());
    }

    public Integer getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public Double getSalary() {
        return salary;
    }
}
