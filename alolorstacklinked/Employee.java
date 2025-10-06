/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alolorstacklinked;

/**
 *
 * @author User
 */
public class Employee {
    String ID;
    String name;
    String Salary;

    public Employee(String ID, String name, String Salary) {
        this.ID = ID;
        this.name = name;
        this.Salary = Salary;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSalary() {
        return Salary;
    }

    public void setSalary(String Salary) {
        this.Salary = Salary;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee{");
        sb.append("ID=").append(ID);
        sb.append(", name=").append(name);
        sb.append(", Salary=").append(Salary);
        sb.append('}');
        return sb.toString();
    }

    
    }

    
    
    
    

