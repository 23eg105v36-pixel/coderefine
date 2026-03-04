package com.coderefine.service;

import org.springframework.stereotype.Service;
import com.coderefine.entity.Submission;
import com.coderefine.repository.SubmissionRepository;
import java.time.LocalDateTime;

@Service
public class SubmissionService {

    private final SubmissionRepository repository;
    private final AIService aiService;

    // 🔥 Manual constructor (instead of Lombok)
    public SubmissionService(SubmissionRepository repository, AIService aiService) {
        this.repository = repository;
        this.aiService = aiService;
    }

    public Submission analyze(String language, String code) {

        String aiResponse = aiService.analyzeCode(language, code);

        Submission submission = new Submission();
        submission.setLanguage(language);
        submission.setOriginalCode(code);
        submission.setOptimizedCode(aiResponse);
        submission.setCreatedAt(LocalDateTime.now());

        return repository.save(submission);
    }
}

