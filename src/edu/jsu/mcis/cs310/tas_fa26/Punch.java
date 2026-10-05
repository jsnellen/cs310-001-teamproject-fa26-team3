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
public class Punch {
    private int id, terminalid;
    private Badge badge;
    private LocalDateTime originaltimestamp;
    private LocalDateTime adjustedtimestamp;
    private EventType punchtype;
    private PunchAdjustmentType adjustmenttype;
    
    
    public Punch(int id, int terminalid, Badge badge, LocalDateTime originaltimestamp,
            EventType punchtype){
        
        this.id = id;
        this.terminalid = terminalid;
        this.badge = badge;
        this.originaltimestamp = originaltimestamp;
        this.punchtype = punchtype;
        
        this.adjustedtimestamp = null;
        this.adjustmenttype = PunchAdjustmentType.NONE;
        
    }
    
    public Punch (int terminalid, Badge badge, EventType punchtype){
        this.id = 0;
        this.terminalid = terminalid;
        this.badge = badge;
        this.originaltimestamp = LocalDateTime.now();
        this.punchtype = punchtype;
        
        this.adjustedtimestamp = null;
        this.adjustmenttype = PunchAdjustmentType.NONE;
        
    }
    
    
    public int getid() {
        return id;
    }
    public int getTerminalId(){
        return terminalid;
    }
    public Badge getBadge(){
        return badge;
    }
    public LocalDateTime getOriginalTimeStamp(){
        return originaltimestamp;
    }
    
    public LocalDateTime getAdjustedTimeStamp(){
        return adjustedtimestamp;
    }
    public EventType getPunchType() {
        return punchtype;
    }
    public PunchAdjustmentType getAdjustedmentType(){
        return adjustmenttype;
    }
    
    @Override
    public String toString(){
        StringBuilder str = new StringBuilder();
        
        return str.toString();
        
    }
    
    
    
}
