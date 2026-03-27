package com.flymitra.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="flights") 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
	
	@Id
	private String id;
	
	private String origin;
	private String destination;
	private String date;
	private double price;
	
}
