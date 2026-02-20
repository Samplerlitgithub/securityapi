package com.ip404;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "login_audit")
public class LoginAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String username;

    private String ipAddress;

    private String status;

    private LocalDateTime loginTime = LocalDateTime.now();

    // getters and setters
    public int getId() { return id; }

    public String getUsername() { return username; }

    public String getIpAddress() { return ipAddress; }

    public String getStatus() { return status; }

    public LocalDateTime getLoginTime() { return loginTime; }

    public void setUsername(String username) { this.username = username; }

    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public void setStatus(String status) { this.status = status; }

    public void setLoginTime(LocalDateTime loginTime) { this.loginTime = loginTime; }
}