package com.example.demo.Controller;

import com.example.demo.services.DocumentService;

abstract class ServiceControllerAC implements  DocumentService {
	
	public void readData() {
		System.out.println(" read the data from db");
	}
	
}
