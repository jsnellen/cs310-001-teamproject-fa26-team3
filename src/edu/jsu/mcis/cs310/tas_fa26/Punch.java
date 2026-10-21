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
public class Punch {
    private int id;
    private int terminalid;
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
        this.originaltimestamp = LocalDateTime.now().withNano(0);
        this.punchtype = punchtype;
        
        this.adjustedtimestamp = null;
        this.adjustmenttype = PunchAdjustmentType.NONE;
    }
    
    
    public int getid() {
        return id;
    }
    public int getTerminalid(){
        return terminalid;
    }
    public Badge getBadge(){
        return badge;
    }
    public LocalDateTime getOriginaltimestamp(){
        return originaltimestamp;
    }
    
    public LocalDateTime getAdjustedTimeStamp(){
        return adjustedtimestamp;
    }
    public EventType getPunchtype() {
        return punchtype;
    }
    public PunchAdjustmentType getAdjustedmentType(){
        return adjustmenttype;
    }
    
    public String printOriginal(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("EEE MM/dd/yyyy HH:mm:ss");
        
        
        return "#" + badge.getId() + " " + punchtype + ": "
                + originaltimestamp.format(format).toUpperCase();
    }
    
    
    //assertEquals("#D2C39273 CLOCK IN: WED 09/05/2018 07:00:07", p1.printOriginal());
    //assertEquals("#0FFA272B CLOCK OUT: MON 09/24/2018 17:30:04", p4.printOriginal());
    //assertEquals("#D2C39273 CLOCK IN: WED 09/05/2018 07:00:07", p1.printOriginal());
    @Override
    public String toString(){
        return printOriginal();
    }
    
    
    public String printAdjusted(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("EEE MM/dd/yyyy HH:mm:ss");
        
        
        return "#" + badge.getId()+ " " + punchtype + ": "
                + adjustedtimestamp.format(format).toUpperCase();
        
        
    }
    
}
