package com.careerhub.backend.services;

import com.careerhub.backend.entity.Job;
import com.careerhub.backend.entity.Recruiter;
import com.careerhub.backend.repository.RecruiterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecruiterService {
    private final RecruiterRepository recruiterRepository;

    public RecruiterService(RecruiterRepository recruiterRepository){
            this.recruiterRepository = recruiterRepository;
    }


    //Gel All
    public List<Recruiter> getAlljobs(){
        return recruiterRepository.findAll();
    }
    //Get By Id
    public Recruiter getJobById(String id){
        return  recruiterRepository.findById(id).orElse(null);
    }

    //Create
    public String createEntry(Recruiter recruiter){
        recruiterRepository.save(recruiter);
        return  "Data Inserted Successfullu";
    }
    //Delete
    public String deleteJob(Long myid){
        recruiterRepository.deleteById(String.valueOf(myid));
        return "Job Deleted Successfully";
    }
    //update
    public Integer updatedEntryById(int myid , Recruiter recruiter){
        recruiter.setId(myid);
        recruiterRepository.save(recruiter);
        return  "Data Updated Successfully";
    }
}
