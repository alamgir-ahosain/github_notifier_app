package com.alamgir.github_notifier_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alamgir.github_notifier_app.model.GithubAccount;

public interface GithubAccountRepository extends JpaRepository<GithubAccount, Integer> {}
