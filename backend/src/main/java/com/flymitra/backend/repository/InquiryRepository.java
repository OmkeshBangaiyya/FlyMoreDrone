package com.flymitra.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.flymitra.backend.model.Inquiry;

public interface InquiryRepository extends MongoRepository<Inquiry, String> {

}
