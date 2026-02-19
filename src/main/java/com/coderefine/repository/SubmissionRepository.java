package com.coderefine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coderefine.entity.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
}

