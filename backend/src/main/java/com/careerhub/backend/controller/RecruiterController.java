package com.careerhub.backend.controller;

import com.careerhub.backend.entity.Employee;
import com.careerhub.backend.entity.Recruiter;
import com.careerhub.backend.services.RecruiterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Recruiter")
public class RecruiterController {

    private final RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService){
        this.recruiterService = recruiterService;
    }

    //Get All
    @GetMapping
    public List<Recruiter> getAll(){
        return recruiterService.getAlljobs();
    }

    //Get By ID
    @GetMapping("/{myid}")
    public Recruiter getByID(@PathVariable String myid){
        return recruiterService.getJobById(myid);
    }

    //Create
    @PostMapping
    public String createEntry(@RequestBody Recruiter recruiter){
        return recruiterService.createEntry(recruiter);
    }

    //Delete
    @DeleteMapping("/{myid}")
    public String deleteJob(@PathVariable Long myid){
        return recruiterService.deleteJob(myid);
    }

    //Update
    @PutMapping("/{myid}")
    public Integer updatedEntryById(@PathVariable int myid , @RequestBody Recruiter employee){
        return recruiterService.updatedEntryById(myid , employee);
    }
}
