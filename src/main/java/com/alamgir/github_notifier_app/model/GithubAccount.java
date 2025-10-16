package com.alamgir.github_notifier_app.model;


import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "github_account")
public class GithubAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false,unique = true)
    private String username;

    
    @Column(name = "last_repo_created_at" )
    private LocalDateTime lastRepoCreatedAt;

    
    @Column(name="last_checked_at")
    private LocalDateTime lastCheckedAt;

    public int getId() {    return id;}
    public void setId(int id) {    this.id = id;}
    public String getUsername() {   return username; }
    public void setUsername(String username) {    this.username = username;}
    public LocalDateTime getLastRepoCreatedAt() {    return lastRepoCreatedAt;}
    public void setLastRepoCreatedAt(LocalDateTime lastRepoCreatedAt) {   this.lastRepoCreatedAt = lastRepoCreatedAt;   }
    public LocalDateTime getLastCheckedAt() {   return lastCheckedAt; }
    public void setLastCheckedAt(LocalDateTime lastCheckedAt) {    this.lastCheckedAt = lastCheckedAt; }

    
}


/*
 - CREATE TABLE github_accounts (
      id SERIAL PRIMARY KEY,  
      username VARCHAR(100) UNIQUE NOT NULL,  
      last_repo_created_at TIMESTAMP ,  
      last_checked_at TIMESTAMP  
  );
  
 */

