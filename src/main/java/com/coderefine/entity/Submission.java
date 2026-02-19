package com.coderefine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sub_seq")
    @SequenceGenerator(name = "sub_seq", sequenceName = "sub_seq", allocationSize = 1)
    private Long id;

    private String language;

    @Lob
    private String originalCode;

    @Lob
    private String optimizedCode;

    private LocalDateTime createdAt;

    // 🔥 ADD THESE GETTERS

    public Long getId() {
        return id;
    }

    public String getLanguage() {
        return language;
    }

    public String getOriginalCode() {
        return originalCode;
    }

    public String getOptimizedCode() {
        return optimizedCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setOriginalCode(String originalCode) {
        this.originalCode = originalCode;
    }

    public void setOptimizedCode(String optimizedCode) {
        this.optimizedCode = optimizedCode;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}


