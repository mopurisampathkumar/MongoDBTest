package com.sampath.tutorials;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodeFileRepository extends MongoRepository<CodeFile, String> {

}
