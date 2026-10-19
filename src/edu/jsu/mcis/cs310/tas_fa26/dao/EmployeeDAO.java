/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26.dao;

import edu.jsu.mcis.cs310.tas_fa26.Employee;
import edu.jsu.mcis.cs310.tas_fa26.Department;
import edu.jsu.mcis.cs310.tas_fa26.Badge;
import edu.jsu.mcis.cs310.tas_fa26.EmployeeType;
import edu.jsu.mcis.cs310.tas_fa26.Shift;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Thomas Jackson 
 */
public class EmployeeDAO {
    
    private final DAOFactory daoFactory;
    
    
    
    
    EmployeeDAO (DAOFactory daoFactory){
        this.daoFactory = daoFactory;
    }
    
    
    private static final String QUERY_FIND = "SELECT * FROM employee WHERE id = ?";
    
    private static final String QUERY_FIND_BY_BADGE = "SELECT id FROM employee WHERE badgeid = ?";
    
    
        public Employee find (Badge badge){
        Employee employee = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        

        try {
            Connection conn = daoFactory.getConnection();
            
            if (conn.isValid(0)) {
                ps = conn.prepareStatement(QUERY_FIND_BY_BADGE);
                ps.setString(1, badge.getId());
                
                boolean hasresults = ps.execute();
                
                if (hasresults) {
                    rs = ps.getResultSet();
                    
                    if (rs.next()) {
                        
                        int employeeId = rs.getInt("id");
                        
                        employee = find(employeeId);
                    }
                }
            }
        } catch (SQLException e) {
            throw new DAOException(e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e ) {
                    throw new DAOException(e.getMessage());
                }
            }
            
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e){
                    throw new DAOException(e.getMessage());
                }
            }
        }
        
        return employee;
    }

    
    public Employee find (int id){
        Employee employee = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
       
        
        
        
        try {
            Connection conn = daoFactory.getConnection();
            
            if (conn.isValid(0)) {
                ps = conn.prepareStatement(QUERY_FIND);
                ps.setInt(1, id);
                
                boolean hasresults = ps.execute();
                
                if (hasresults) {
                    rs = ps.getResultSet();
                    
                    while (rs.next()) {
                        
                        int employeeId = rs.getInt("id");
                        String firstname = rs.getString("firstname");
                        String lastname = rs.getString("lastname");
                        String middlename = rs.getString ("middlename");
                        String badge = rs.getString("badgeid");
                        
                        int departmentid = rs.getInt("departmentid");
                        int shift = rs.getInt("shiftid");
                        int employeeType = rs.getInt("employeetypeid");
                        
                  
                        
                        LocalDateTime active = rs. getTimestamp("active").toLocalDateTime();
                        
                        Badge badgeid = daoFactory.getBadgeDAO().find(badge);
                        
                        Department department = daoFactory.getDepartmentDAO().find(departmentid);
                        
                        Shift shiftid = daoFactory.getShiftDAO().find(shift);
                        
                        EmployeeType employeeTypeId = (employeeType == 0) ? EmployeeType.PART_TIME : EmployeeType.FULL_TIME;
                        
                        employee = new Employee (employeeId,firstname, lastname, middlename,
                        active, badgeid, department, shiftid, employeeTypeId);
                    }
                }
            }
        } catch (SQLException e) {
            throw new DAOException(e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e ) {
                    throw new DAOException(e.getMessage());
                }
            }
            
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e){
                    throw new DAOException(e.getMessage());
                }
            }
        }
        
        return employee;
    }
    
    
}
