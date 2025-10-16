package com.alamgir.github_notifier_app.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.alamgir.github_notifier_app.dto.Account;
import com.alamgir.github_notifier_app.dto.Repo;
import com.alamgir.github_notifier_app.model.EmailNotification;
import com.alamgir.github_notifier_app.model.GithubAccount;
import com.alamgir.github_notifier_app.repository.EmailRepository;
import com.alamgir.github_notifier_app.repository.GithubAccountRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class GithubAccountSevice {

    @Autowired
    GithubAccountRepository repository;

    @Autowired
    EmailRepository emailRepository;

    @Autowired
    JavaMailSender javaMailSender;

    @Scheduled(fixedRate = 3600000) // runs every hour
    public void scheduledRepoCheck() {
        checkNewRepositories();
    }

    public String checkNewRepositories() {

        List<GithubAccount> accounts = repository.findAll();
        for (GithubAccount account : accounts) {
            
            RestTemplate restTemplate = new RestTemplate();
          
            String url = "https://api.github.com/users/" + account.getUsername()+ "/repos?per_page=5&sort=created&direction=desc";
            Repo[] repoObject = restTemplate.getForObject(url, Repo[].class);
            List<Repo> repo = Arrays.asList(repoObject);

            for (Repo r : repo) {
                LocalDateTime lastRepoCreatedAt = account.getLastRepoCreatedAt();
                LocalDateTime createdAt = r.getCreated_at();

                // Check if createdAt >= lastRepoCreatedAt
                if (lastRepoCreatedAt == null || lastRepoCreatedAt.isBefore(createdAt)   || lastRepoCreatedAt.isEqual(createdAt)) {

                    account.setLastCheckedAt(LocalDateTime.now());
                    account.setLastRepoCreatedAt(createdAt);
                    repository.save(account);
                  
                    try {  sentEmailNotification(r, account.getUsername()); } 
                    catch (MessagingException e) {     e.printStackTrace(); }
                }
            }
        }
        return "Sent Email Notification Successfully ";
    }

    public void sentEmailNotification(Repo repo, String username) throws MessagingException {

        String name = repo.getName();
        String url = repo.getHtml_url();
        String description = repo.getDescription();

        String body = "<html><body>"
                + "<h3>A new GitHub repository has been created:</h3>"
                + "<p><strong>Repository Name:</strong> " + name + "<br>"
                + "<strong>Description:</strong> " + (description != null ? description : "No description") + "<br>"
                + "<strong>URL:</strong> <a href='" + url + "'>" + url + "</a></p>"
                + "<p>Check it on GitHub for more details.</p>"
                + "</body></html>";

        RestTemplate restTemplate = new RestTemplate();
        String accUrl = "https://api.github.com/users/" + username;
        Account account = restTemplate.getForObject(accUrl, Account.class);

        String githubName = account.getName();
        if (githubName == null || githubName.isBlank()) { githubName = username; }
        String subject = "[GitHub Notifier] New Repository Created by " + githubName;

        List<EmailNotification> emails = emailRepository.findAll();
        for (EmailNotification email : emails) {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true); // true = multipart
            helper.setTo(email.getEmail());
            helper.setSubject(subject);
            helper.setText(body, true); // true = HTML content
            javaMailSender.send(message);
        }
    }

}