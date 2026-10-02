/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26.dao;

import edu.jsu.mcis.cs310.tas_fa26.Badge;
import edu.jsu.mcis.cs310.tas_fa26.Shift;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Thomas Jackson
 */
public class ShiftDAO {
    private static final String QUERY_FIND   = 
            "SELECT * FROM shift WHERE id = ?";
    
    private final DAOFactory daoFactory;
    
    ShiftDAO(DAOFactory daoFactory) {
        this.daoFactory = daoFactory;
    }
    
    
    public Shift find (int id) {
        Shift shift = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try{
            Connection conn = daoFactory.getConnection();
            
            if (conn.isValid(0)) {
                
                ps = conn.prepareStatement(QUERY_FIND);
                ps.setInt(1, id);
            }
        } catch (SQLException e) {
              throw new DAOException(e.getMessage());
        }
        
        return shift;
    }
    
    
}
    

