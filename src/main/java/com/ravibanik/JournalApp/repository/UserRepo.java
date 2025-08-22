package com.ravibanik.JournalApp.repository;

import com.mongodb.client.MongoDatabase;
import com.ravibanik.JournalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User, ObjectId> {

    public User findByUserName(String userName);

    void deleteByUserName(String userName);
}
