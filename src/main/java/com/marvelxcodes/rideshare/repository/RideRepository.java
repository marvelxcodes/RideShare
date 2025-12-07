
package com.marvelxcodes.rideshare.repository;

import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.marvelxcodes.rideshare.model.RideModel;

public interface RideRepository extends MongoRepository<RideModel, UUID> {

}
