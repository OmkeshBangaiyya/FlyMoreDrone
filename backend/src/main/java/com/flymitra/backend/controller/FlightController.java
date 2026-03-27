package com.flymitra.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flymitra.backend.model.Flight;
import com.flymitra.backend.repository.FlightRepository;


//rest controller
@RestController

//base endpoint of website
@RequestMapping("/api/flights")


@CrossOrigin

public class FlightController {
	
	//object of flight repository
	private final FlightRepository repo;
	
	//constructor injection
	public FlightController(FlightRepository repo) {
		this.repo=repo;
	}
	
	//get api- retrive data from database 
	@GetMapping("/search")
	public List<Flight>searchFlights(
			@RequestParam String origin,
			@RequestParam String destination,
			@RequestParam String date
			){
				return repo.findByOriginAndDestinationAndDate(origin,destination,date);
	}
	
}
