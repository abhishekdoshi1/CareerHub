package com.careerhub.backend.repository;

import com.careerhub.backend.entity.Employee;
import com.mongodb.client.MongoDatabase;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends MongoRepository <Employee , String> {
}
