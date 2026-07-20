package com.careerhub.backend.services;
import com.careerhub.backend.entity.Job;
import com.careerhub.backend.repository.JobRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class jobService {
    private final JobRepository jobRepository;

    public jobService(JobRepository jobRepository){
            this.jobRepository = jobRepository;
    }
    
    //Gel All
    public List<Job> getAlljobs()
    {
            return jobRepository.findAll();

    }
    //Get By Id
    public Job getJobById(String id){
        return  jobRepository.findById(id).orElse(null);
    }

    //Create
    public Job createEntry(Job myjob){
            return  jobRepository.save(myjob);

    }
    //Delete
    public String deleteJob(Long myid){
            jobRepository.deleteById(String.valueOf(myid));
            return "Job Deleted Successfully";
    }
    //update
    public Job updatedEntryById(int myid , Job jobj){
        jobj.setId(myid);
        return  jobRepository.save(jobj);

    }

}
