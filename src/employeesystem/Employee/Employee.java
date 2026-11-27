/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesystem.Employee;
import employeesystem.Enums.Department;
import employeesystem.Enums.Position;
/**
 *
 * @author LOQ
 */
public abstract class Employee {

    public Employee(int ID, String fullname, int age, Department department, Position position) {
        this.id = ID;
        this.fullName = fullname;
        this.age = age;
        this.department = department;
        this.position = position;
    }
    
    private int id;
    private String fullName;
    private int age;
    private Department department;
    private Position position;
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
    public abstract double calculateMonthlySalary();
    
    
    
}
