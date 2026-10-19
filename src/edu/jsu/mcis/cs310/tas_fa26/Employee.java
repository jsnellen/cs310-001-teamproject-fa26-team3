/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Thomas Jackson 
 */
public class Employee {
    private int id;
    private String firstname, middlename, lastname;
    private LocalDateTime active; // for the start date
    private Badge badge;
    private Department department;
    private Shift shift;
    private EmployeeType employeetype;
    
    
    public Employee (int id, String firstname, String lastname, String middlename,
                    LocalDateTime active, Badge badgeid, Department departmentid,
                    Shift shiftid, EmployeeType employeetype){
        
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.middlename = middlename;
        this.active = active;
        this.badge = badgeid;
        this.department = departmentid;
        this.shift = shiftid; 
        this.employeetype = employeetype;
    }
    
    public int getid(){
        return id;
    }
    public String getFirstname(){
        return firstname;
    }
    public String getMiddlename(){
        return middlename;
    }
    public String getLastname(){
        return lastname;
    }
    public LocalDateTime getActive(){
        return active;
    }
    public Badge getBadge(){
        return badge;
    }
    public Department getDepartment(){
        return department;
    }
    public Shift getShift(){
        return shift;
    }
    public EmployeeType getEmployeeType(){
        return employeetype;
    }
    
    
    // Resembles this 
    // assertEquals("ID #14: Donaldson, Kathleen C (#229324A4), 
    //Type: Full-Time, Department: Press, Active: 02/02/2017", e1.toString());
    @Override 
    public String toString(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        
        String activeDate = active.format(format);
    
            
        
        return  "ID #" + id + ": " + badge.getDescription()
                + " (#" + badge.getId() + "), Type: " + employeetype + ", Department: "
                + department.getDescription() + ", Active: " + activeDate;
    }
       
    
    
}
