/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26;
import java.time.LocalTime;
import java.util.Map;

/**
 *
 * @author Thomas Jackson
 */
public class Shift {
    
    private String description;
    
    private int id, roundinterval, graceperiod, 
                dockpenalty, lunchthreshold;
   
    private LocalTime shiftstart, shiftstop, 
                        lunchstart, lunchstop;
    
    private int lunchduration, shiftduration;
    
    public Shift(Map<String, String> data){
        this.id = Integer.parseInt(data.get("id"));
        this.description = data.get("description");
    }
    
    
    
}
