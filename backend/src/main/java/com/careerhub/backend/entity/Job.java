package com.careerhub.backend.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "jobs")
public class Job {

    @Id
    private Integer id;
    private String jobid;
    private  String title;
    private String company;
    private String location;
    private Integer experiance;

    public  Job(){}

    public Job(Integer id , String title , String company , String location , Integer experiance){
            this.id = id;
            this.title = title;
            this.company = company;
            this.location = location;
            this.experiance = experiance;
    }

    public int getId(){ return  id;}

    public void setId(int id){
        this.id = id;
    }

    public String getJobid() {
        return jobid;
    }
    public void setJobid(String jobid) {
        this.jobid = jobid;
    }
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {return company;}

    public void setCompany(String company) {
        this.company = company;
    }

    public Integer getExperiance() {
        return experiance;
    }

    public void setExperiance(Integer experiance) {
        this.experiance = experiance;
    }
}
