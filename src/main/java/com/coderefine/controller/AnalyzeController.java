package com.coderefine.controller;

import org.springframework.web.bind.annotation.*;
import com.coderefine.dto.AnalyzeRequest;
import com.coderefine.entity.Submission;
import com.coderefine.service.SubmissionService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AnalyzeController {

    private final SubmissionService service;

    public AnalyzeController(SubmissionService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public Submission analyze(@RequestBody AnalyzeRequest request) {
        return service.analyze(request.getLanguage(), request.getCode());
    }
}

