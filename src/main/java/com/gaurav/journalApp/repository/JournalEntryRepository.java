package com.gaurav.journalApp.repository;

//import org.springframework.data.mongodb.repository.MongoRepository;

import com.gaurav.journalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
    // Custom methods
}



