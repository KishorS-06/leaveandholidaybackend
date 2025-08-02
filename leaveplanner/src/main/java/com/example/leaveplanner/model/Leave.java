package com.example.leaveplanner.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "leave_request")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_date", nullable = false)
    private LocalDate start;

    @Column(name = "end_date", nullable = false)
    private LocalDate end;

    private String reason;
    private String status;
    private String type;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Getters and Setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public LocalDate getStart() { return start; }

    public void setStart(LocalDate start) { this.start = start; }

    public LocalDate getEnd() { return end; }

    public void setEnd(LocalDate end) { this.end = end; }

    public String getReason() { return reason; }

    public void setReason(String reason) { this.reason = reason; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public User getUser() { return user; }

    public void setUser(User user) { this.user = user; }
}
