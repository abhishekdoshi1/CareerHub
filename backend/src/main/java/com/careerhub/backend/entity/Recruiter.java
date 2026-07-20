package com.careerhub.backend.entity;

import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

public class Recruiter {

    @Id
    private int id;
    private String rid;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String companyName;
    private String designation;
    private String phone;
    private String companyWebsite;
    private String companyLocation;
    private Boolean verified;
    private LocalDateTime createdAt;

    public Recruiter(){

    }

    public Recruiter(
            int id,
            String firstName,
            String lastName,
            String email,
            String password,
            String companyName,
            String designation,
            String phone,
            String companyWebsite,
            String companyLocation,
            Boolean verified,
            LocalDateTime createdAt
    ){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.companyName = companyName;
        this.designation = designation;
        this.phone = phone;
        this.companyWebsite = companyWebsite;
        this.companyLocation = companyLocation;
        this.verified = verified;
        this.createdAt = createdAt;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRid() {return rid;}

    public void setRid(String rid){this.rid = rid;}

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }

    public String getCompanyLocation() {
        return companyLocation;
    }

    public void setCompanyLocation(String companyLocation) {
        this.companyLocation = companyLocation;
    }

    public Boolean getVerified() {
        return verified;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
