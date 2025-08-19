package com.gaurav.journalApp.repository;

import com.gaurav.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    // Custom methods
    User findByUsername(String username);
    void deleteByUsername(String username);
}



