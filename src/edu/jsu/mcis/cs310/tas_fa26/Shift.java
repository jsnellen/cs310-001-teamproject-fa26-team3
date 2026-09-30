/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.jsu.mcis.cs310.tas_fa26;
import java.time.LocalTime;
import java.util.Map;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;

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
    
    
    // Map Constuctor
    public Shift(Map<String, String> data){
        
        this.id = Integer.parseInt(data.get("id"));
        
        this.roundinterval = Integer.parseInt(data.get("roundinterval"));
        this.graceperiod = Integer.parseInt(data.get("graceperiod"));
        this.dockpenalty = Integer.parseInt(data.get("dockpenalty"));
        this.lunchthreshold = Integer.parseInt(data.get("lunchthreshold"));
        
        this.description = data.get("description");
        
        this.shiftstart = LocalTime.parse(data.get("shiftstart"));
        this.shiftstop = LocalTime.parse(data.get("shiftstop"));
        this.lunchstart = LocalTime.parse(data.get("shiftstop)"));
        this.lunchstop = LocalTime.parse(data.get("lunchstop"));
        
        this.shiftduration = (int) ChronoUnit.MINUTES.between(shiftstart, shiftstop);
        this.lunchduration = (int) ChronoUnit.MINUTES.between(lunchstart, lunchstop);
    }
    
    //Getters 
    
    public int getId(){
        return id;
    }
    
    public String getDescription(){
        return description;
    }
    public int getRoundInterval(){
        return roundinterval;
    }
    public int getGracePeriod(){
        return graceperiod;
    }
    public int getDockPenalty(){
        return dockpenalty;
    }
    public LocalTime getLunchStart(){
        return lunchstart;
    }
    public LocalTime getLunchStop(){
        return lunchstop;
    }
    public LocalTime getShiftStart(){
        return shiftstart;
    }
    public LocalTime getShiftStop(){
        return shiftstop;
    }
    public int getLunchThreshold(){
        return lunchthreshold;
    }
    public int getLunchDuration(){
        return lunchduration;
    }
    public int getShiftDuration(){
        return shiftduration;
    }
    
    @Override
    public String toString(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm");
        String start = shiftstart.format(format);
        String stop = shiftstop.format(format);
        String lunchStart = lunchstart.format(format);
        String lunchStop = lunchstop.format(format);

       return description + ": " + start + " - " + stop
               + " (" + shiftduration + " minutes); Lunch: "
               + lunchStart + " - " + lunchStop + " (" + lunchduration + " minutes)";
    }
    
        
    
    
}
