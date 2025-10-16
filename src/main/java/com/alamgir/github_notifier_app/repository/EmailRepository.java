package com.alamgir.github_notifier_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alamgir.github_notifier_app.model.EmailNotification;

public interface EmailRepository extends JpaRepository<EmailNotification, Integer> {}