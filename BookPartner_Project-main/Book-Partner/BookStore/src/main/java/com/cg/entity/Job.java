package com.cg.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Short jobId;

    @Column(name = "job_desc", nullable = false, length = 50)
    private String jobDesc;

    @Column(name = "min_lvl", nullable = false)
    private Integer minLvl;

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

    // Getter and Setter for jobId
    public Short getJobId() {
        return jobId;
    }

    public void setJobId(Short jobId) {
        this.jobId = jobId;
    }

    // Getter and Setter for jobDesc
    public String getJobDesc() {
        return jobDesc;
    }

    public void setJobDesc(String jobDesc) {
        this.jobDesc = jobDesc;
    }

    // Getter and Setter for minLvl
    public Integer getMinLvl() {
        return minLvl;
    }

    public void setMinLvl(Integer minLvl) {
        this.minLvl = minLvl;
    }

    // Getter and Setter for maxLvl
    public Integer getMaxLvl() {
        return maxLvl;
    }

    public void setMaxLvl(Integer maxLvl) {
        this.maxLvl = maxLvl;
    }
}