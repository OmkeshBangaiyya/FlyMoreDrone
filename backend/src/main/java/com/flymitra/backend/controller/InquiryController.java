package com.flymitra.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flymitra.backend.model.Inquiry;
import com.flymitra.backend.repository.InquiryRepository;

@RestController
@RequestMapping("/api/Inquiries")
@CrossOrigin

public class InquiryController {
	
	private final InquiryRepository repo;
	
	public InquiryController(InquiryRepository repo) {
		this.repo=repo;
	}
	
	@PostMapping
	public Inquiry saveInquiry(@RequestBody Inquiry inquiry) {
		return repo.save(inquiry);
	}

}
