
package com.alamgir.github_notifier_app.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alamgir.github_notifier_app.dto.Repo;

@Service
public class TestingFunction {

    @Autowired
    JavaMailSender javaMailSender;

    public void sendEmail(Repo repo) {

        // https://github.com/alamgir-ahosain/python-flask-rest-api
        // https://api.github.com/repos/alamgir-ahosain/alamgir-archive
        String name = repo.getName();
        String description = repo.getDescription();
        String url = repo.getHtml_url();
        String subject = "New Github Repository Created" + name;
        String to = "ce21012@mbstu.ac.bd";
        String body = description + url;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        javaMailSender.send(message);

    }

    public List<Repo> helloService() {

        RestTemplate restTemplate = new RestTemplate();
        String url = "https://api.github.com/users/alamgir-ahosain/repos";
        // String url = "https://api.github.com/users/piyush1146115/repos";
        Repo[] repos = restTemplate.getForObject(url, Repo[].class);
        List<Repo> re = Arrays.asList(repos);

        for (Repo repo : re) {
            String name = repo.getName();

            LocalDateTime lastRepoCreatedAt = LocalDateTime.parse("2025-09-23T11:21:35");
            LocalDateTime createdAt = repo.getCreated_at();

            boolean isAfter = createdAt.isAfter(lastRepoCreatedAt);
            if (isAfter) {
                System.out.println("Name:" + name + " ,create:" + createdAt + "............");
                // New repository detected — send email
                sendEmail(repo);
                break;

                // Update last_repo_created_at
                // githubAccount.setLastRepoCreatedAt(createdAt);
            }

            // githubAccount.setLastCheckedAt(LocalDateTime.now());
            // githubAccountRepository.save(githubAccount);

        }
        return Arrays.asList(repos);
    }

}


/* 


 
 */