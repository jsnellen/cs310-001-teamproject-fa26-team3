/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26;
import java.time.LocalDateTime;

/**
 *
 * @author Thomas Jackson 
 */
public class Employee {
    private int id;
    private String firstname, middlename, lastname;
    private LocalDateTime active; // for the start date
    private Badge badgeid;
    private Department departmentid;
    private Shift shiftid;
    private EmployeeType employeetype;
    
    
    public Employee (int id, String firstname, String lastname, String middlename,
                    LocalDateTime active, Badge badgeid, Department departmentid,
                    Shift shiftid, EmployeeType employeetype){
        
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.middlename = middlename;
        this.active = active;
        this.badgeid = badgeid;
        this.departmentid = departmentid;
        this.shiftid = shiftid; 
        this.employeetype = employeetype;
    }
    
    public int getid(){
        return id;
    }
    public String getFirtsname(){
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
    public Badge getBadgeID(){
        return badgeid;
    }
    public Department getDepartmentID(){
        return departmentid;
    }
    public Shift getShiftID(){
        return shiftid;
    }
    public EmployeeType getEmployeeType(){
        return employeetype;
    }
    
       
    
    
}
