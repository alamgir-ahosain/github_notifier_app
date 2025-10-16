package com.alamgir.github_notifier_app.controller;

import org.springframework.web.bind.annotation.RestController;
import com.alamgir.github_notifier_app.service.GithubAccountSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class GithubAccountController {

   

    @Autowired
    GithubAccountSevice githubAccountSevice;


    @GetMapping("check")
    public String checkRepo() {
        return githubAccountSevice.checkNewRepositories();
    }

}
