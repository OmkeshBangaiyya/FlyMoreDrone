package com.flymitra.backend.repository;


import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.flymitra.backend.model.Flight;

public interface FlightRepository extends MongoRepository<Flight, String> {
	List<Flight>findByOriginAndDestinationAndDate(String origin,String destination,String date);
}
