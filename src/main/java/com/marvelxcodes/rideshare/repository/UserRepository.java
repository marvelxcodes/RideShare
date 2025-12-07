package com.marvelxcodes.rideshare.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.marvelxcodes.rideshare.model.UserModel;

public interface UserRepository extends MongoRepository<UserModel, UUID> {
    Optional<UserModel> findUserByUsername(String username);
}
