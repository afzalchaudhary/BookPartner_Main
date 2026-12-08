package com.cg.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @Column(name = "emp_id", length = 10)
    private String empId;

    @NotBlank
    @Size(max = 20)
    @Column(name = "fname", nullable = false, length = 20)
    private String fname;

    @Column(name = "minit", length = 1)
    private String minit;

    @NotBlank
    @Size(max = 30)
    @Column(name = "lname", nullable = false, length = 30)
    private String lname;

    @NotNull
    @Column(name = "job_id", nullable = false)
    private Short jobId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "job_id",
            insertable = false,
            updatable = false
    )
    private Job job;

    @Min(10)
    @Max(250)
    @Column(name = "job_lvl")
    private Integer jobLvl;

    @Column(name = "pub_id", nullable = false, length = 4)
    private String pubId;

    @Column(name = "hire_date", nullable = false)
    private LocalDateTime hireDate;

    public Employee() {
    }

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

    public Short getJobId() {
        return jobId;
    }

    public void setJobId(Short jobId) {
        this.jobId = jobId;
    }

    public Job getJob() {
        return job;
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