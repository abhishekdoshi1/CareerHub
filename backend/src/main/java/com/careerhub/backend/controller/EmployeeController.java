package com.careerhub.backend.controller;

import com.careerhub.backend.entity.Employee;
import com.careerhub.backend.entity.Job;
import com.careerhub.backend.services.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    //Get All
    @GetMapping
    public List<Employee> getAll(){
        return employeeService.getAlljobs();
    }

    //Get By ID
    @GetMapping("/{myid}")
    public Employee getByID(@PathVariable String myid){
        return employeeService.getJobById(myid);
    }

    //Create
    @PostMapping
    public String createEntry(@RequestBody Employee employee){
        return employeeService.createEntry(employee);
    }

    //Delete
    @DeleteMapping("/{myid}")
    public String deleteJob(@PathVariable Long myid){
        return employeeService.deleteJob(myid);
    }

    //Update
    @PutMapping("/{myid}")
    public Integer updatedEntryById(@PathVariable int myid , @RequestBody Employee employee){
        return employeeService.updatedEntryById(myid , employee);
    }
}
