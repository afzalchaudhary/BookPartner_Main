package com.cg.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Short jobId;

    @NotBlank(message = "Job description is required")
    @Size(max = 50, message = "Job description cannot exceed 50 characters")
    @Column(name = "job_desc", nullable = false, length = 50)
    private String jobDesc;

    @NotNull(message = "Minimum level is required")
    @Min(value = 10, message = "Minimum level must be at least 10")
    @Column(name = "min_lvl", nullable = false)
    private Integer minLvl;

    @NotNull(message = "Maximum level is required")
    @Max(value = 250, message = "Maximum level cannot exceed 250")
    @Column(name = "max_lvl", nullable = false)
    private Integer maxLvl;

    // Default constructor
    public Job() {
    }

    // Parameterized constructor
    public Job(String jobDesc, Integer minLvl, Integer maxLvl) {
        this.jobDesc = jobDesc;
        this.minLvl = minLvl;
        this.maxLvl = maxLvl;
    }

    // Getters and Setters

    public Short getJobId() {
        return jobId;
    }

    public void setJobId(Short jobId) {
        this.jobId = jobId;
    }

    public String getJobDesc() {
        return jobDesc;
    }

    public void setJobDesc(String jobDesc) {
        this.jobDesc = jobDesc;
    }

    public Integer getMinLvl() {
        return minLvl;
    }

    public void setMinLvl(Integer minLvl) {
        this.minLvl = minLvl;
    }

    public Integer getMaxLvl() {
        return maxLvl;
    }

    public void setMaxLvl(Integer maxLvl) {
        this.maxLvl = maxLvl;
    }
}