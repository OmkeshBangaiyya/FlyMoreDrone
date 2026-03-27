package com.flymitra.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flymitra.backend.model.TourPackage;
import com.flymitra.backend.repository.TourPackageRepository;

@RestController
@RequestMapping("/api/packages")
@CrossOrigin

public class PackageController {
	private final TourPackageRepository repo;
	
	public  PackageController(TourPackageRepository repo) {
		this.repo=repo;
	}
	
	@GetMapping
	public List<TourPackage> getPackages(){
		return repo.findAll();
	}
	
}
