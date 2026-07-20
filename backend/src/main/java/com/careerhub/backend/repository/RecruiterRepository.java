package com.careerhub.backend.repository;

import com.careerhub.backend.entity.Recruiter;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecruiterRepository extends MongoRepository <Recruiter ,String>{
}
