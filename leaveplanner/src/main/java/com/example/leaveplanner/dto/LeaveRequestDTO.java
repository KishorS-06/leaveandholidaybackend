package com.example.leaveplanner.dto;

public class LeaveRequestDTO {
    private String name;
    private String type;
    private String start;
    private String end;
    private String reason;

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStart() { return start; }
    public void setStart(String start) { this.start = start; }

    public String getEnd() { return end; }
    public void setEnd(String end) { this.end = end; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
