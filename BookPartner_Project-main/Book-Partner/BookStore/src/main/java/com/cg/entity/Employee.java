package com.cg.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

import java.time.LocalDateTime;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @Column(name = "emp_id", nullable = false, length = 10)
    private String empId;

    @Column(name = "fname", nullable = false, length = 20)
    private String fname;

    @Column(name = "minit", length = 1)
    private String minit;

    @Column(name = "lname", nullable = false, length = 30)
    private String lname;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @Column(name = "job_lvl")
    private Integer jobLvl;

    @Column(name = "pub_id", nullable = false, length = 4)
    private String pubId;

    @Column(name = "hire_date", nullable = false)
    private LocalDateTime hireDate;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(String empId, String fname, String minit,
                    String lname, Job job, Integer jobLvl,
                    String pubId, LocalDateTime hireDate) {

        this.empId = empId;
        this.fname = fname;
        this.minit = minit;
        this.lname = lname;
        this.job = job;
        this.jobLvl = jobLvl;
        this.pubId = pubId;
        this.hireDate = hireDate;
    }

    // Getters and Setters

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getMinit() {
        return minit;
    }

    public void setMinit(String minit) {
        this.minit = minit;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Integer getJobLvl() {
        return jobLvl;
    }

    public void setJobLvl(Integer jobLvl) {
        this.jobLvl = jobLvl;
    }

    public String getPubId() {
        return pubId;
    }

    public void setPubId(String pubId) {
        this.pubId = pubId;
    }

    public LocalDateTime getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDateTime hireDate) {
        this.hireDate = hireDate;
    }
}
