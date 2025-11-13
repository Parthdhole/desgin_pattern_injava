package com.example.demo.Controller;

import java.lang.invoke.ClassSpecializer.Factory;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.SpringFactory;
import com.example.demo.services.DocumentService;

@RestController
public class SpringController {
	
	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String Type){
		DocumentService db =SpringFactory.getObject(Type);
		db.readData();
		db.processData();
		db.printData();
	}
	

}
