package com.flymitra.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.flymitra.backend.model.TourPackage;

public interface TourPackageRepository extends MongoRepository<TourPackage, String> {

}
