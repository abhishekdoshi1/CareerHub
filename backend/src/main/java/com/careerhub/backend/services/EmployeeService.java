package com.careerhub.backend.services;
import com.careerhub.backend.entity.Employee;
import com.careerhub.backend.entity.Job;
import com.careerhub.backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository)

    {
        this.employeeRepository = employeeRepository;
    }

    //Gel All
    public List<Employee> getAlljobs()
    {
        return employeeRepository.findAll();

    }
    //Get By Id
    public Employee getJobById(String id){
        return  employeeRepository.findById(id).orElse(null);
    }

    //Create
    public String createEntry(Employee eobj){
        employeeRepository.save(eobj);
        return  "Data Inserted Successfullu";
    }
    //Delete
    public String deleteJob(Long myid){
        employeeRepository.deleteById(String.valueOf(myid));
        return "Job Deleted Successfully";
    }
    //update
    public Integer updatedEntryById(int myid , Employee eobj){
        eobj.setId(myid);
        employeeRepository.save(eobj);
        return  "Data Updated Successfully";
    }
}
