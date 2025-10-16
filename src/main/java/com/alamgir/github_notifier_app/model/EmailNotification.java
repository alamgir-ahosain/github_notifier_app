package com.alamgir.github_notifier_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "email_notification")
public class EmailNotification{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    public int getId() {   return id; }
    public void setId(int id) {   this.id = id;  }
    public String getEmail() {      return email;  }
    public void setEmail(String email) {     this.email = email; }

}
