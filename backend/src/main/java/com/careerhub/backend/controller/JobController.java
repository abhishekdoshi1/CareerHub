package com.careerhub.backend.controller;
import com.careerhub.backend.entity.Job;
import com.careerhub.backend.services.jobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Jobs")
public class JobController {
        private final jobService jservice;

        public JobController(jobService jservice){
            this.jservice = jservice;
        }

        //Get All
        @GetMapping
        public List<Job> getAll(){
            return jservice.getAlljobs();
        }

        //Get By ID
        @GetMapping("/{myid}")
        public Job getByID(@PathVariable String myid){
                return jservice.getJobById(myid);
        }

        //Create
        @PostMapping
        public Job createEntry(@RequestBody Job jobj){
                return jservice.createEntry(jobj);
        }

        //Delete
        @DeleteMapping("/{myid}")
        public String deleteJob(@PathVariable Long myid){
            return jservice.deleteJob(myid);
        }

        //Update
        @PutMapping("/{myid}")
        public Job updatedEntryById(@PathVariable int myid , @RequestBody Job jobj1){
                return jservice.updatedEntryById(myid , jobj1);
        }
}
