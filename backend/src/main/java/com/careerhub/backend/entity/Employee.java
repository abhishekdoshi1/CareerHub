package com.careerhub.backend.entity;
import org.springframework.data.annotation.Id;
import java.time.LocalDateTime;
import java.util.List;

public class Employee {

    @Id
    private int id;
    private String eid;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String location;
    private Integer experience;
    private List<String> skills;
    private String currentCompany;
    private Double expectedSalary;
    private String highestQualification;
    private String resumeUrl;
    private Boolean profileCompleted;
    private LocalDateTime createdAt;

    public  Employee(){}

    public void Employee(
            int id,
            String firstName,
            String lastName,
            String email,
            String password,
            String phone,
            String location,
            Integer experience,
            List<String> skills,
            String currentCompany,
            Double expectedSalary,
            String highestQualification,
            String resumeUrl,
            Boolean profileCompleted,
            LocalDateTime createdAt)
    {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.location = location;
        this.experience = experience;
        this.skills = skills;
        this.currentCompany = currentCompany;
        this.expectedSalary = expectedSalary;
        this.highestQualification = highestQualification;
        this.resumeUrl = resumeUrl;
        this.profileCompleted = profileCompleted;
        this.createdAt = createdAt;
    }
//    Getters Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEid() {return eid;}

    public void setEid(String eid) {this.eid = eid;}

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCurrentCompany() {
        return currentCompany;
    }

    public void setCurrentCompany(String currentCompany) {
        this.currentCompany = currentCompany;
    }

    public Double getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(Double expectedSalary) {
        this.expectedSalary = expectedSalary;
    }

    public String getHighestQualification() {
        return highestQualification;
    }

    public void setHighestQualification(String highestQualification) {
        this.highestQualification = highestQualification;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public Boolean getProfileCompleted() {
        return profileCompleted;
    }

    public void setProfileCompleted(Boolean profileCompleted) {
        this.profileCompleted = profileCompleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
