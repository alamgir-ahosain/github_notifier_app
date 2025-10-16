package com.alamgir.github_notifier_app.dto;

import java.time.LocalDateTime;

public class Repo {
    private String name;
    private String full_name;
    private String description;
    private String html_url;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    
    public String getName() {  return name;}
    public void setName(String name) {    this.name = name;   }
    public String getFull_name() {     return full_name; }
    public void setFull_name(String full_name) {     this.full_name = full_name; }
    public String getDescription() {     return description;}
    public void setDescription(String description) { this.description = description;  }
    public String getHtml_url() { return html_url; }
    public void setHtml_url(String html_url) {  this.html_url = html_url;  }
    public LocalDateTime getCreated_at() {      return created_at;  }
    public void setCreated_at(LocalDateTime created_at) {     this.created_at = created_at; }
    public LocalDateTime getUpdated_at() {      return updated_at;  }
    public void setUpdated_at(LocalDateTime updated_at) {    this.updated_at = updated_at;   }

}
