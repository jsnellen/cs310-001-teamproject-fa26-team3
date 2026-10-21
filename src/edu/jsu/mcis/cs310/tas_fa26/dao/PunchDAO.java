/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26.dao;

import edu.jsu.mcis.cs310.tas_fa26.Badge;
import edu.jsu.mcis.cs310.tas_fa26.Punch;
import edu.jsu.mcis.cs310.tas_fa26.EventType;

import java.sql.Statement;
import edu.jsu.mcis.cs310.tas_fa26.Employee;
import edu.jsu.mcis.cs310.tas_fa26.Department;
import java.sql.*;
import java.time.LocalDateTime;


/**
 *
 * @author Thomas Jackson
 */
public class PunchDAO {
    
    private final DAOFactory daoFactory;
    
    private static final String QUERY_FIND = "SELECT * FROM event WHERE id = ?";
    
    private static final String QUERY_CREATE = "INSERT INTO event (terminalid, badgeid, timestamp, eventtypeid) VALUES (?, ?, ?, ?)";
    
    
    PunchDAO(DAOFactory daoFactory){
        this.daoFactory = daoFactory;
    }
    
    public int create(Punch punch){
        
        int terminalId = punch.getTerminalid();
        boolean passed = false;
        
        
        
        if (terminalId == 0) {
            passed = true;
        } else {
            Employee employee = daoFactory.getEmployeeDAO().find(punch.getBadge());
            
            if (employee != null && employee.getDepartment() != null 
                && employee.getDepartment().getTerminalId() == terminalId){
                    passed = true;
                
            }
        }
   
        if (!passed) {
            return 0;
        }
        
        
        PreparedStatement ps = null; 
        ResultSet keys = null;
        
        
        
        try {
            
            Connection conn = daoFactory.getConnection();
            
            if (conn.isValid(0)) {
                
                ps = conn.prepareStatement(QUERY_CREATE, Statement.RETURN_GENERATED_KEYS);
                
                   
                    int eventTypeId;
                    
                    if(punch.getPunchtype() == EventType.CLOCK_OUT) {
                        eventTypeId = 0;
                    } else if (punch.getPunchtype() == EventType.CLOCK_IN) {
                        eventTypeId = 1;
                    } else {
                        eventTypeId = 2;
                    }
                    
                    ps.setInt(1, punch.getTerminalid());
                    ps.setString(2, punch.getBadge().getId());
                    ps.setTimestamp(3, Timestamp.valueOf(punch.getOriginaltimestamp()));
                    ps.setInt(4, eventTypeId );
                   
                    int createPunch = ps.executeUpdate();
                    
                    
                    if(createPunch == 1){
                       keys = ps.getGeneratedKeys();
                        
                        if(keys.next()){
                            int punchId = keys.getInt(1);
                            return punchId;
                        }
                        return 0;
                    }  
                    return 0; 
            }
        } catch (SQLException e) { // I work on adjust 
           
            return 0;
        } finally {
            if (keys != null) {
                try{
                    keys.close();
                }catch (SQLException e) {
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
        return 0;
    }
    
    public Punch find(int id){
        Punch punch = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            Connection conn = daoFactory.getConnection();
            
            if (conn.isValid(0)){
                ps = conn.prepareStatement(QUERY_FIND);
                ps.setInt(1, id);
                
                
                boolean hasresults = ps.execute();
                
                if (hasresults) {
                    rs= ps.getResultSet();
                    
                    while (rs.next()){            
                        int eventtypeid = rs.getInt("eventtypeid");
                        int terminalid = rs.getInt("terminalid");
                        String badgeid = rs.getString("badgeid");
                        Timestamp timestamp = rs.getTimestamp("timestamp");
                        
                        
                        
                        
                        EventType punchtype = null;
                        
                        if (eventtypeid == 0) {
                            punchtype = EventType.CLOCK_OUT;
                        } else if (eventtypeid == 1){
                            punchtype = EventType.CLOCK_IN;
                        
                        }else if (eventtypeid == 2){
                            punchtype = EventType.TIME_OUT;
                        }
                        
                        Badge badge = daoFactory.getBadgeDAO().find(badgeid);
                        
                        punch = new Punch(id, terminalid, badge, timestamp.toLocalDateTime(), punchtype);
                        
                    }
                }
            }    
        } catch (SQLException e){
              throw new DAOException(e.getMessage());
        } finally {
            if (rs != null) {
                try{
                    rs.close();
                } catch (SQLException e){
                    throw new DAOException(e.getMessage()); 
                }
            }
            
            if (ps != null) {
                try {
                    ps.close();
                } catch(SQLException e){
                    throw new DAOException(e.getMessage());
                    
                }
            }
        }
        return punch;
    }
    
}
