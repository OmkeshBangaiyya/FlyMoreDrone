package com.flymitra.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="inquiries")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Inquiry {
	
	@Id
	private String id;
	
	private String name;
	private String email;
	private String message;

}
